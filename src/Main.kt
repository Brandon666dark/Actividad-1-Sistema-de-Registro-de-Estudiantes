import java.util.Locale

// Definición de la clase Estudiante usando tipos anulables para los datos que pueden faltar
data class Estudiante(
    val nombre: String,
    val calificacionFinal: Double?, // Puede estar incompleto
    val correo: String?,            // Puede estar incompleto
    val asesor: String?,            // Puede estar incompleto
    val telefono: String?,          // Puede estar incompleto
    val estadoInscripcion: String
)

fun main() {
    // 1. Registrar al menos 10 estudiantes con datos variados
    val estudiantes = listOf(
        Estudiante("Ana Gómez", 9.5, "ana@mail.com", "Dra. Tona", "555-1234", "Activo"),
        Estudiante("Carlos Pérez", 8.2, null, "Dr. Ríos", "555-5678", "Activo"),
        Estudiante("Beatriz López", null, "beatriz@mail.com", null, null, "Pendiente"),
        Estudiante("David Flores", 6.5, "david@mail.com", "Dra. Tona", "555-4321", "Activo"),
        Estudiante("Elena Ruiz", 7.8, null, null, "555-8765", "Activo"),
        Estudiante("Fernando Vite", null, "fernando@mail.com", "Dr. Ríos", null, "Baja"),
        Estudiante("Gabriela Sanz", 9.0, "gaby@mail.com", "Dra. Tona", "555-0000", "Activo"),
        Estudiante("Hugo Torres", 5.0, null, "Dr. Ríos", null, "Activo"),
        Estudiante("Irene Ortiz", 8.8, "irene@mail.com", null, "555-1111", "Activo"),
        Estudiante("Juan Méndez", null, null, null, null, "Pendiente")
    )

    // 2. Mostrar la información completa de cada estudiante
    println("=== INFORMACIÓN DE LOS ESTUDIANTES ===")
    estudiantes.forEach { est ->
        // Uso del operador Elvis (?:) para manejar la nulidad según los requisitos
        val correoTxt = est.correo ?: "Correo electrónico no registrado"
        val asesorTxt = est.asesor ?: "Sin asesor asignado"
        val telefonoTxt = est.telefono ?: "Teléfono no registrado"
        val califTxt = est.calificacionFinal?.toString() ?: "Calificación pendiente"

        // 7. Clasificar a los estudiantes utilizando la calificación
        // Nota: "Menor a 70" se interpreta en escala 0-10 como menor a 7.0
        val clasificacion = est.calificacionFinal?.let { calif ->
            when {
                calif in 9.0..10.0 -> "Excelente"
                calif in 8.0..8.99 -> "Bueno"
                calif in 7.0..7.99 -> "Regular"
                calif < 7.0 -> "En Riesgo"
                else -> "Evaluación Pendiente"
            }
        } ?: "Evaluación Pendiente"

        println("""
            Nombre: ${est.nombre}
            - Estado: ${est.estadoInscripcion}
            - Correo: $correoTxt
            - Asesor: $asesorTxt
            - Teléfono: $telefonoTxt
            - Calificación: $califTxt ($clasificacion)
        """.trimIndent())
        println("-".repeat(40))
    }

    // 8. Calcular el promedio solo de los estudiantes que sí tienen calificación
    val calificacionesValidas = estudiantes.mapNotNull { it.calificacionFinal }
    val promedioGeneral = if (calificacionesValidas.isNotEmpty()) calificacionesValidas.average() else 0.0

    // 9. Mostrar una lista de estudiantes con información incompleta
    println("\n=== ESTUDIANTES CON INFORMACIÓN INCOMPLETA ===")
    val incompletos = estudiantes.filter { est ->
        est.calificacionFinal == null || est.correo == null || est.asesor == null || est.telefono == null
    }
    incompletos.forEach { println("• ${it.nombre}") }

    // 10. Resumen final
    println("\n=== RESUMEN FINAL ===")
    println("• Total de estudiantes: ${estudiantes.size}")
    println("• Estudiantes con calificación: ${calificacionesValidas.size}")
    println("• Estudiantes sin calificación: ${estudiantes.filter { it.calificacionFinal == null }.size}")
    println("• Estudiantes sin correo: ${estudiantes.filter { it.correo == null }.size}")
    println("• Estudiantes sin asesor: ${estudiantes.filter { it.asesor == null }.size}")
    println("• Promedio general: ${String.format(Locale.US, "%.2f", promedioGeneral)}")
}