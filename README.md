# Sistema de Intranet UFRO - POO

Este proyecto es una aplicación de consola en Java desarrollada para gestionar la inscripción de alumnos en cursos. Fue construido aplicando los principios de la Programación Orientada a Objetos (POO) y buenas prácticas de ingeniería de software.

## Características Principales

* **Arquitectura MVC:** Separación clara entre el Modelo (datos), la Vista (interfaz de consola) y el Controlador (lógica de coordinación).
* **Gestión de Alumnos:** Permite inscribir y dar de baja a estudiantes de un curso específico.
* **Validaciones de Seguridad:** Evita la inscripción de alumnos duplicados verificando la matrícula (RUT/ID).
* **Pruebas Unitarias:** Incluye testing automatizado de la lógica de negocio para asegurar su correcto funcionamiento.

## Tecnologías Utilizadas

* **Lenguaje:** Java 
* **Gestor de Dependencias:** Maven
* **Testing:** JUnit 5

## Cómo ejecutar el proyecto

1. Clona este repositorio en tu máquina local.
2. Abre la carpeta del proyecto en IntelliJ IDEA (asegúrate de cargar el proyecto como Maven).
3. Para ver el programa en funcionamiento, ejecuta la clase `Main.java` ubicada en `src/main/java/`.
4. Para correr las pruebas unitarias, ejecuta la clase `CursoTest.java` ubicada en `src/test/java/`.
