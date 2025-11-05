package com.restaurant.saborgourmet.aspect;

import com.restaurant.saborgourmet.model.Bitacora;
import com.restaurant.saborgourmet.model.Usuario;
import com.restaurant.saborgourmet.repository.BitacoraRepository;
import com.restaurant.saborgourmet.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
@RequiredArgsConstructor
@Slf4j
public class AuditoriaAspect {

    private final BitacoraRepository bitacoraRepository;
    private final UsuarioRepository usuarioRepository;

    /**
     * Pointcut para métodos save - EXCLUYE BitacoraRepository
     */
    @Pointcut("execution(* com.restaurant.saborgourmet.service.*Service.save*(..)) " +
            "&& !execution(* com.restaurant.saborgourmet.service.*Service.*Bitacora(..))")
    public void crearOperacion() {}

    /**
     * Pointcut para métodos update - EXCLUYE BitacoraRepository
     */
    @Pointcut("execution(* com.restaurant.saborgourmet.service.*Service.update*(..)) " +
            "&& !execution(* com.restaurant.saborgourmet.service.*Service.*Bitacora(..))")
    public void actualizarOperacion() {}

    /**
     * Pointcut para métodos delete - EXCLUYE BitacoraRepository
     */
    @Pointcut("execution(* com.restaurant.saborgourmet.service.*Service.delete*(..)) " +
            "&& !execution(* com.restaurant.saborgourmet.service.*Service.*Bitacora(..))")
    public void eliminarOperacion() {}

    /**
     * After returning para operaciones de creación
     */
    @AfterReturning(pointcut = "crearOperacion()", returning = "result")
    public void auditarCreacion(JoinPoint joinPoint, Object result) {
        registrarAuditoria(joinPoint, "CREAR", result);
    }

    /**
     * After returning para operaciones de actualización
     */
    @AfterReturning(pointcut = "actualizarOperacion()", returning = "result")
    public void auditarActualizacion(JoinPoint joinPoint, Object result) {
        registrarAuditoria(joinPoint, "ACTUALIZAR", result);
    }

    /**
     * After returning para operaciones de eliminación
     */
    @AfterReturning(pointcut = "eliminarOperacion()")
    public void auditarEliminacion(JoinPoint joinPoint) {
        registrarAuditoria(joinPoint, "ELIMINAR", null);
    }

    /**
     * Método auxiliar para registrar en la bitácora
     */
    private void registrarAuditoria(JoinPoint joinPoint, String operacion, Object resultado) {
        try {
            // Evitar recursión: no auditar operaciones de bitácora
            String nombreClase = joinPoint.getTarget().getClass().getSimpleName();
            if (nombreClase.contains("Bitacora")) {
                return;
            }

            // Obtener usuario autenticado
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String nombreUsuario = authentication != null ? authentication.getName() : "SISTEMA";

            // Buscar usuario en BD
            Usuario usuario = usuarioRepository.findByNombreUsuario(nombreUsuario).orElse(null);

            // Obtener información del método
            String nombreMetodo = joinPoint.getSignature().getName();
            String tabla = extraerNombreTabla(nombreClase);

            // Construir descripción de la acción
            String accion = String.format("%s - Método: %s.%s",
                    operacion, nombreClase, nombreMetodo);

            // Obtener detalles de los argumentos
            String detalles = Arrays.toString(joinPoint.getArgs());
            if (resultado != null) {
                detalles += " | Resultado: " + resultado.toString();
            }

            // Crear registro de bitácora
            Bitacora bitacora = new Bitacora();
            bitacora.setUsuario(usuario);
            bitacora.setAccion(accion);
            bitacora.setFechaHora(LocalDateTime.now());
            bitacora.setTabla(tabla);
            bitacora.setOperacion(operacion);

            // Guardar en base de datos SIN invocar el aspecto
            bitacoraRepository.save(bitacora);

            log.info("Auditoría registrada: {} en tabla {}", operacion, tabla);

        } catch (Exception e) {
            log.error("Error al registrar auditoría: {}", e.getMessage(), e);
        }
    }

    /**
     * Extrae el nombre de la tabla del nombre del servicio
     */
    private String extraerNombreTabla(String nombreClase) {
        if (nombreClase.endsWith("Service")) {
            return nombreClase.replace("Service", "").toUpperCase();
        }
        return nombreClase.toUpperCase();
    }

    /**
     * Logging de excepciones - EXCLUYE operaciones de Bitacora
     */
    @AfterThrowing(pointcut = "execution(* com.restaurant.saborgourmet.service.*.*(..)) " +
            "&& !execution(* com.restaurant.saborgourmet.service.*.*Bitacora(..))",
            throwing = "exception")
    public void logearExcepcion(JoinPoint joinPoint, Exception exception) {
        log.error("Excepción en {}.{}: {}",
                joinPoint.getTarget().getClass().getSimpleName(),
                joinPoint.getSignature().getName(),
                exception.getMessage());
    }
}