
# Sistema de Gestión de Contenido Audiovisual

## 1. Descripción del proyecto

Este proyecto consiste en un sistema desarrollado en Java para administrar diferentes tipos de contenidos audiovisuales mediante una interfaz de consola.

El sistema permite registrar, consultar, eliminar, almacenar y recuperar películas, series de televisión, documentales, podcasts y cursos online.

El proyecto aplica principios de programación orientada a objetos, código limpio, principios SOLID y el patrón arquitectónico Modelo-Vista-Controlador (MVC).

## 2. Objetivos

- Implementar la lectura y escritura de información mediante archivos CSV.
- Mejorar la organización y legibilidad del código.
- Aplicar los cinco principios SOLID.
- Separar las responsabilidades utilizando el patrón MVC.
- Implementar pruebas unitarias con JUnit 5.

## 3. Funcionalidades

- Registro de películas y sus actores.
- Registro de series y sus temporadas.
- Registro de documentales y sus investigadores.
- Registro de podcasts.
- Registro de cursos online.
- Consulta de contenidos por identificador.
- Visualización del catálogo completo.
- Eliminación de contenidos.
- Guardado y recuperación automática mediante archivos CSV.

## 4. Estructura del proyecto

```text
ContenidoAudiovisual_Unidad4/
│
├── src/
│   ├── uni1a/
│   │   ├── ContenidoAudiovisual.java
│   │   ├── Pelicula.java
│   │   ├── SerieDeTV.java
│   │   ├── Documental.java
│   │   ├── Podcast.java
│   │   ├── CursoOnline.java
│   │   ├── Actor.java
│   │   ├── Temporada.java
│   │   ├── Investigador.java
│   │   └── SistemaAudiovisual.java
│   │
│   ├── persistencia/
│   │   ├── ArchivoCSV.java
│   │   └── RepositorioContenidoCSV.java
│   │
│   ├── vista/
│   │   └── VistaConsola.java
│   │
│   ├── controlador/
│   │   └── ControladorAudiovisual.java
│   │
│   ├── util/
│   │   └── EntradaConsola.java
│   │
│   └── poo/
│
├── test/
│   ├── uni1a/
│   └── persistencia/
│
├── docs/
│   ├── DiagramaClases_Unidad4.drawio
│   └── DiagramaClases_Unidad4.png
│
├── data/
│   ├── contenidos.csv
│   ├── actores.csv
│   ├── temporadas.csv
│   └── investigadores.csv
│
└── README.md
```

## 5. Tecnologías utilizadas

- Lenguaje de programación: Java.
- Entorno de desarrollo: Eclipse IDE.
- Pruebas unitarias: JUnit 5.
- Almacenamiento: archivos CSV.
- Administración del repositorio: GitHub Desktop.
- Diagrama de clases: draw.io

## 6. Aplicación de MVC

**Modelo:** contiene las clases que representan los contenidos audiovisuales y sus entidades relacionadas.

**Vista:** presenta el menú y recibe los datos introducidos por el usuario mediante la consola.

**Controlador:** coordina las operaciones y conecta la vista con el modelo y el repositorio.

## 7. Principios SOLID

- SRP: separación de responsabilidades entre las clases.
- OCP: utilización de una clase base y subclases para representar diferentes contenidos.
- LSP: las subclases pueden utilizarse como contenidos audiovisuales.
- ISP: separación de funcionalidades específicas según cada clase.
- DIP: utilización de componentes separados e inyección de dependencias en el controlador.

## 8. Requisitos para ejecutar

- Tener instalado Java JDK.
- Tener instalado Eclipse IDE.
- Incorporar la biblioteca JUnit 5 para ejecutar las pruebas.

## 9. Clonar el proyecto

El repositorio puede obtenerse desde GitHub Desktop:

1. Abrir GitHub Desktop.
2. Seleccionar File > Clone Repository.
3. Introducir la dirección del repositorio.
4. Elegir la ubicación local.
5. Seleccionar Clone.

También puede utilizarse el comando:

```bash
git clone URL_DEL_REPOSITORIO
```

## 10. Ejecución del programa

1. Abrir Eclipse IDE.
2. Importar el proyecto mediante File > Import > Existing Projects into Workspace.
3. Seleccionar la carpeta del proyecto.
4. Esperar a que Eclipse compile las clases.
5. Abrir uni1a/SistemaAudiovisual.java.
6. Seleccionar Run As > Java Application.

El programa mostrará el menú principal en la consola.

## 11. Ejecución de pruebas unitarias

1. Abrir la carpeta test.
2. Hacer clic derecho sobre ella.
3. Seleccionar Run As > JUnit Test.
4. Revisar los resultados en la pestaña JUnit.

Las pruebas verifican constructores, identificadores, operaciones de las clases y recuperación de información desde los archivos CSV.

## 12. Almacenamiento de información

El sistema utiliza cuatro archivos CSV:

- contenidos.csv
- actores.csv
- temporadas.csv
- investigadores.csv

Estos archivos permiten conservar los registros y sus relaciones para recuperarlos posteriormente.






