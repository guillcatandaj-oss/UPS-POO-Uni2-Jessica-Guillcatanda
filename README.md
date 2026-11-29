# Sistema de Contenido Audiovisual
Proyecto desarrollado en Java para la gestión de contenido audiovisual mediante Programación Orientada a Objetos (POO). El sistema permite administrar películas, series de televisión, documentales, podcasts y videos de TikTok aplicando herencia, composición, agregación y asociación.

### Durante esta versión del proyecto se incorporaron principios de Código Limpio, arquitectura MVC, persistencia mediante archivos CSV y pruebas unitarias con JUnit.

## Integrante
Jessica Guillcatanda

## Objetivos del Proyecto
1. Gestionar diferentes tipos de contenido audiovisual.
2. Aplicar conceptos de Programación Orientada a Objetos.
3. Implementar arquitectura MVC (Modelo Vista Controlador).
4. Aplicar principios SOLID.
5. Incorporar persistencia mediante archivos CSV.
6. Desarrollar pruebas unitarias utilizando JUnit.
7. Funcionalidades
8. Gestión de películas.
9. Gestión de series de televisión.
10. Gestión de documentales.
11. Gestión de podcasts.
12. Gestión de videos de TikTok.
13. Administración de actores.
14. Administración de investigadores.
15. Administración de temporadas.
16. Lectura de datos desde archivos CSV.
17. Escritura de datos en archivos CSV.
18. Pruebas unitarias con JUnit.
    
## Estructura del Proyecto

### Modelo
Contiene las clases de negocio:

1. ContenidoAudiovisual
2. Pelicula
3. SerieDeTV
4. Documental
5. Podcast
6. TikTokVideo
7. Actor
8. Investigador
9. Temporada
10. CatalogoAudiovisual
    
### Vista
Responsable de la interacción con el usuario:

- ConsolaVista
   
### Controlador
Coordina la lógica del sistema:

- ContenidoController

### Persistencia
Gestiona el almacenamiento y recuperación de información:

- GestorArchivos

### Principal
Punto de entrada de la aplicación:

- PruebaAudioVisual
  
## Persistencia de Datos
Se implementó la lectura y escritura de archivos CSV mediante la clase:

- GestorArchivos
  
### Operaciones disponibles
- guardarDatos()
- cargarDatos()
El sistema genera y lee el archivo:

contenidos.csv
--------------------------------------------------------------------------------------------------------
## Pruebas Unitarias
Se implementaron pruebas unitarias utilizando JUnit 5 para validar el comportamiento de las clases principales del sistema.

Pruebas desarrolladas:

- PeliculaTest
- InvestigadorTest
- TemporadaTest
- CatalogoAudiovisualTest
  
## Principios SOLID Aplicados
### SRP (Single Responsibility Principle)
Cada clase posee una única responsabilidad:

* ConsolaVista muestra información.
* ContenidoController coordina el sistema.
* GestorArchivos administra archivos.
* CatalogoAudiovisual administra contenidos audiovisuales.

### OCP (Open/Closed Principle)
El sistema permite incorporar nuevos tipos de contenido audiovisual extendiendo la clase ContenidoAudiovisual sin modificar las clases existentes.

### LSP (Liskov Substitution Principle)
Las clases hijas pueden utilizarse mediante referencias de tipo ContenidoAudiovisual sin alterar el funcionamiento del sistema.

### ISP (Interface Segregation Principle)
La estructura modular del sistema permite separar responsabilidades y evitar dependencias innecesarias.

### DIP (Dependency Inversion Principle)
La comunicación entre capas se realiza mediante la arquitectura MVC, reduciendo el acoplamiento entre componentes.

## Refactorización y Código Limpio
Se realizaron mejoras para aumentar la mantenibilidad y legibilidad del sistema:

* Reorganización del proyecto mediante MVC.
* Separación de responsabilidades.
* Reducción de lógica dentro de la clase principal.
* Centralización de la gestión de contenidos audiovisuales.
* Implementación de persistencia independiente.
* Uso de nombres descriptivos para clases y métodos.
  
## Tecnologías Utilizadas
* Java
* Eclipse IDE
* Git
* GitHub
* JUnit 5
## Ejecución

Clonar el repositorio:
git clone URL_DEL_REPOSITORIO
Abrir el proyecto en Eclipse.

Ejecutar:

PruebaAudioVisual.java

## Resultados Obtenidos
El sistema permite:

1. Crear y administrar contenidos audiovisuales.
2. Mostrar información mediante consola.
3. Guardar datos en archivos CSV.
4. Leer información almacenada en archivos CSV.
5. Validar funcionalidades mediante pruebas unitarias.
6. Aplicar buenas prácticas de diseño y desarrollo de software.
