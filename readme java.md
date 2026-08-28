# Configuración del entorno Java

Guía para instalar Java, configurar las variables de entorno y ejecutar el
programa de ejemplo de este repositorio en Windows.

## Contenido

- [Requisitos](#requisitos)
- [Instalación del JDK](#instalación-del-jdk)
- [Configuración de las variables de entorno](#configuración-de-las-variables-de-entorno)
- [Verificación](#verificación)
- [Ejecución desde la terminal](#ejecución-desde-la-terminal)
- [Ejecución en Apache NetBeans](#ejecución-en-apache-netbeans)
- [Solución de problemas](#solución-de-problemas)

## Requisitos

- Windows 10 u 11.
- Conexión a internet para descargar las herramientas.
- Permisos para instalar programas y modificar las variables de entorno.

## Instalación del JDK

El JDK (*Java Development Kit*) contiene las herramientas necesarias para
compilar y ejecutar programas Java. Se recomienda instalar una versión LTS,
como Java 17 o Java 21.

1. Descarga el instalador para Windows desde [Eclipse Adoptium](https://adoptium.net/).
2. Selecciona una versión LTS y el instalador `.msi` para Windows x64.
3. Ejecuta el instalador y acepta la licencia.
4. Conserva la ruta de instalación sugerida, por ejemplo:

	```text
	C:\Program Files\Eclipse Adoptium\jdk-21.x.x-hotspot
	```

5. Finaliza la instalación.

> También es posible usar otro proveedor del JDK, siempre que incluya el
> compilador `javac`.

## Configuración de las variables de entorno

### 1. Crear `JAVA_HOME`

1. Presiona `Windows` y busca **Editar las variables de entorno del sistema**.
2. Abre **Variables de entorno**.
3. En **Variables del sistema**, selecciona **Nueva**.
4. Escribe lo siguiente:

	| Campo | Valor |
	|---|---|
	| Nombre de la variable | `JAVA_HOME` |
	| Valor de la variable | Ruta donde instalaste el JDK |

	Ejemplo:

	```text
	C:\Program Files\Eclipse Adoptium\jdk-21.x.x-hotspot
	```

### 2. Agregar Java al `Path`

1. En **Variables del sistema**, selecciona `Path` y pulsa **Editar**.
2. Selecciona **Nuevo**.
3. Agrega esta ruta:

	```text
	%JAVA_HOME%\bin
	```

4. Confirma con **Aceptar** en todas las ventanas.
5. Cierra y vuelve a abrir la terminal para que tome la nueva configuración.

## Verificación

Abre una terminal nueva de PowerShell o CMD y ejecuta:

```powershell
java -version
javac -version
echo $env:JAVA_HOME
```

En CMD, la última orden es:

```bat
echo %JAVA_HOME%
```

La instalación es correcta si `java` y `javac` muestran una versión y
`JAVA_HOME` muestra la carpeta del JDK.

## Ejecución desde la terminal

Abre la terminal en la carpeta donde se encuentra `Main.java`:

```powershell
cd "C:\ruta\al\reto java"
```

Compila el programa:

```powershell
javac Main.java
```

Este comando genera `Main.class`. Luego ejecuta la aplicación:

```powershell
java Main
```

Para eliminar el archivo generado después de la prueba:

```powershell
Remove-Item Main.class
```

El programa muestra en consola los valores de los ocho tipos de datos
primitivos de Java y el valor de una constante declarada con `final`.

## Ejecución en Apache NetBeans

Apache NetBeans es opcional; la aplicación también funciona directamente con
la terminal.

1. Descarga Apache NetBeans desde [netbeans.apache.org](https://netbeans.apache.org/).
2. Instálalo y ábrelo.
3. Selecciona **File > Open Project** si ya tienes un proyecto, o crea uno
	nuevo con **File > New Project > Java with Ant > Java Application**.
4. Usa el JDK configurado anteriormente cuando NetBeans lo solicite.
5. Crea o selecciona la clase principal `Main`.
6. Copia el contenido de `Main.java` en la clase principal.
7. Ejecuta el proyecto con **Run Project** o con `F6`.

## Solución de problemas

### `java` o `javac` no se reconoce como comando

- Comprueba que instalaste el **JDK**, no solamente un entorno de ejecución.
- Revisa que `JAVA_HOME` apunte a la carpeta principal del JDK.
- Verifica que `Path` contenga `%JAVA_HOME%\bin`.
- Cierra y vuelve a abrir la terminal o VS Code.

### `Could not find or load main class Main`

Ejecuta `java Main` desde la misma carpeta donde se generó `Main.class` y no
incluyas `.class` en el comando.

### NetBeans no encuentra el JDK

Abre la configuración de Java Platforms de NetBeans y agrega la carpeta donde
está instalado el JDK.

## Estructura del proyecto

```text
reto java/
├── Main.java
├── README.md
└── readme java.md
```