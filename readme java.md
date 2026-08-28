# Instalación de Java

## Instalación del JDK

El JDK permite compilar y ejecutar programas desarrollados en Java.

1. Descargar el JDK desde [Eclipse Adoptium](https://adoptium.net/).
2. Seleccionar una versión LTS para Windows, como Java 17 o Java 21.
3. Descargar el instalador `.msi` para Windows x64.
4. Ejecutar el instalador y aceptar las opciones predeterminadas.
5. Finalizar la instalación.

## Configuración de variables de entorno

### Variable `JAVA_HOME`

1. Buscar en Windows **Editar las variables de entorno del sistema**.
2. Seleccionar **Variables de entorno**.
3. En **Variables del sistema**, seleccionar **Nueva**.
4. Crear la variable con estos datos:

| Campo | Valor |
|---|---|
| Nombre | `JAVA_HOME` |
| Valor | Ruta donde se instaló el JDK |

Ejemplo:

```text
C:\Program Files\Eclipse Adoptium\jdk-21.x.x-hotspot
```

### Variable `Path`

1. En **Variables del sistema**, seleccionar `Path`.
2. Presionar **Editar** y luego **Nuevo**.
3. Agregar la siguiente ruta:

```text
%JAVA_HOME%\bin
```

4. Presionar **Aceptar** en todas las ventanas.
5. Cerrar y abrir nuevamente la terminal.

## Verificación de la instalación

Abrir PowerShell y ejecutar:

```powershell
java -version
javac -version
```

Si ambos comandos muestran una versión, el JDK se instaló correctamente.

## Instalación de Apache NetBeans

Apache NetBeans es un entorno de desarrollo integrado (IDE) que permite crear,
editar y ejecutar proyectos Java.

1. Descargar Apache NetBeans desde [netbeans.apache.org](https://netbeans.apache.org/).
2. Descargar la versión más reciente disponible.
3. Ejecutar el instalador de Apache NetBeans.
4. Seleccionar el JDK instalado cuando el instalador lo solicite.
5. Aceptar las opciones predeterminadas y finalizar la instalación.
6. Abrir Apache NetBeans para comprobar que inicia correctamente.

### Evidencia de la instalación de Apache NetBeans

![Instalación de Apache NetBeans](image-1.png)

## Evidencia de la instalación

La siguiente imagen muestra la instalación y configuración realizada:

![Evidencia de instalación de Java](image.png)