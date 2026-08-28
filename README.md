# Actividad calificable — Configuración del entorno e introducción a Java

## Información del estudiante

| Campo | Valor |
|---|---|
| Nombre completo | [NOMBRE COMPLETO] |
| Ruta seleccionada | [A o B] |
| Sistema operativo | [SISTEMA OPERATIVO] |
| Fecha de entrega | [FECHA] |

---

## 1. Introducción

Esta actividad tiene como objetivo demostrar que el entorno de desarrollo Java está correctamente configurado (cuando aplica) y que comprendo los conceptos básicos de variables, tipos de datos primitivos e impresión en consola en Java.

A continuación se documenta todo el proceso realizado, junto con el código fuente y las capturas de pantalla que evidencian cada paso.

---

## 2. Ruta de la actividad

Marca con una X la ruta que corresponde a tu caso.

| Ruta | Descripción | ¿Aplica? |
|---|---|---|
| Ruta A | Computador personal (requiere instalación) | [ ] |
| Ruta B | Computador de CampusLands (JDK y NetBeans ya instalados) | [ ] |

> Si tu ruta es **B**, puedes omitir toda la sección 3 (Parte 1) y pasar directamente a la sección 4 (Parte 2).

---

## 3. Parte 1 — Configuración del entorno (solo Ruta A)

### 3.1 Instalación del JDK

Se instaló la versión LTS del JDK (Java Development Kit) para el sistema operativo [SISTEMA OPERATIVO].

**Captura de pantalla:** coloca aquí la imagen del instalador o de la carpeta de instalación del JDK.

```
[COLOCA AQUÍ LA CAPTURA: instalación del JDK]
```

### 3.2 Configuración de JAVA_HOME y Path

Se configuraron las variables de entorno `JAVA_HOME` y `Path` para que el sistema reconozca los comandos de Java desde la terminal.

**Captura de pantalla:** coloca aquí la imagen de la configuración de variables de entorno.

```
[COLOCA AQUÍ LA CAPTURA: configuración de JAVA_HOME y Path]
```

### 3.3 Verificación de la instalación

Se verificó que el JDK quedó correctamente instalado ejecutando el siguiente comando en la terminal:

```bash
java -version
```

**Captura de pantalla:** coloca aquí la imagen de la terminal mostrando el resultado del comando.

```
[COLOCA AQUÍ LA CAPTURA: resultado de java -version]
```

### 3.4 Instalación de Apache NetBeans

Se instaló el IDE Apache NetBeans para el desarrollo de los programas en Java.

**Captura de pantalla:** coloca aquí la imagen del instalador o de la pantalla de bienvenida de NetBeans.

```
[COLOCA AQUÍ LA CAPTURA: instalación de NetBeans]
```

### 3.5 Creación del primer proyecto en NetBeans

Se creó un proyecto de prueba en NetBeans para comprobar que el entorno funciona correctamente.

**Captura de pantalla:** coloca aquí la imagen del proyecto creado en NetBeans.

```
[COLOCA AQUÍ LA CAPTURA: primer proyecto en NetBeans]
```

---

## 4. Parte 2 — Primer programa en Java

### 4.1 ¿Qué son los tipos de datos primitivos en Java?

Los tipos de datos primitivos son las formas más básicas que tiene Java para guardar información en la memoria del computador. No son objetos, son valores simples que el lenguaje ya trae definidos desde el principio, y cada uno tiene un tamaño fijo en memoria y un rango de valores que puede almacenar.

Java tiene 8 tipos primitivos, y elegir uno u otro depende de qué tipo de información se necesita guardar y cuánto "espacio" o precisión se necesita para esa información. A continuación se explica cada uno.

#### boolean

- **Qué es:** guarda solamente dos posibles valores: `true` o `false`. Se usa para representar situaciones de sí/no o verdadero/falso.
- **Tamaño en memoria:** técnicamente la JVM no define un tamaño exacto en bits (depende de la implementación), pero conceptualmente se maneja como 1 bit de información (1 bit de verdad).
- **Rango de valores:** solo `true` o `false`.
- **Uso típico:** condiciones, banderas de control, resultados de comparaciones.
- **Ejemplo:** `boolean esMayorDeEdad = true;`

#### byte

- **Qué es:** un número entero muy pequeño.
- **Tamaño en memoria:** 8 bits.
- **Rango de valores:** de -128 a 127.
- **Uso típico:** cuando se sabe con certeza que el número va a ser pequeño, por ejemplo la edad de una persona, y se quiere ahorrar memoria (útil en arreglos muy grandes).
- **Ejemplo:** `byte edad = 20;`

#### short

- **Qué es:** un número entero un poco más grande que `byte`.
- **Tamaño en memoria:** 16 bits.
- **Rango de valores:** de -32,768 a 32,767.
- **Uso típico:** valores intermedios, como un año escolar o una cantidad pequeña de productos.
- **Ejemplo:** `short anio = 2005;`

#### int

- **Qué es:** el tipo entero más usado en Java.
- **Tamaño en memoria:** 32 bits.
- **Rango de valores:** de -2,147,483,648 a 2,147,483,647.
- **Uso típico:** contadores, identificadores, número de documento, cualquier cantidad entera "normal" del día a día.
- **Ejemplo:** `int numeroDocumento = 123456789;`

#### long

- **Qué es:** un número entero mucho más grande que `int`.
- **Tamaño en memoria:** 64 bits.
- **Rango de valores:** aproximadamente de -9.2 x 10^18 a 9.2 x 10^18.
- **Uso típico:** cuando la cifra supera lo que puede guardar un `int`, por ejemplo la población mundial, o marcas de tiempo (timestamps) en milisegundos.
- **Ejemplo:** `long poblacionMundial = 8000000000L;`

> **¿Por qué usar `int` en un caso y `long` en otro?** Se usa `int` casi siempre porque es suficiente para la mayoría de los números que se manejan en un programa (edades, cantidades, contadores). Se usa `long` únicamente cuando el número es tan grande que se sale del rango de `int`, como cuando se trabaja con población mundial, dinero en pesos con muchos ceros, o tiempo en milisegundos desde 1970. Si se usara `int` en esos casos, el programa produciría un error de desbordamiento (overflow).

#### float

- **Qué es:** un número decimal (con punto flotante) de precisión simple.
- **Tamaño en memoria:** 32 bits.
- **Rango de valores:** aproximadamente ±3.4 x 10^38, con unos 6-7 dígitos decimales de precisión.
- **Uso típico:** decimales que no requieren demasiada exactitud, por ejemplo un promedio de notas.
- **Ejemplo:** `float promedio = 4.5f;`

#### double

- **Qué es:** un número decimal de precisión doble, es el tipo decimal más usado en Java.
- **Tamaño en memoria:** 64 bits.
- **Rango de valores:** aproximadamente ±1.7 x 10^308, con unos 15-16 dígitos decimales de precisión.
- **Uso típico:** cálculos que requieren mayor exactitud, como dinero, cálculos científicos o resultados matemáticos.
- **Ejemplo:** `double saldo = 1500000.75;`

> **¿Por qué `float` y `double` no tienen la misma precisión si ambos guardan decimales?** Aunque los dos representan números con punto decimal, `double` usa el doble de bits que `float` (64 contra 32), lo que le permite guardar muchos más dígitos decimales de forma exacta. Por eso `double` es más preciso y es el que normalmente se recomienda usar, mientras que `float` se reserva para casos donde se necesita ahorrar memoria y no importa perder algo de precisión.

#### char

- **Qué es:** almacena un único carácter, como una letra, un número escrito como símbolo o un signo.
- **Tamaño en memoria:** 16 bits.
- **Rango de valores:** representa caracteres Unicode, desde `\u0000` hasta `\uffff`.
- **Uso típico:** guardar una inicial, una letra de opción (por ejemplo 'S' de "sí" o 'N' de "no"), o un símbolo individual.
- **Ejemplo:** `char inicial = 'J';`

### 4.2 Comparación general de los tipos primitivos

| Tipo | Tamaño (bits) | Ejemplo de uso |
|---|---|---|
| boolean | ~1 bit (lógico) | Validaciones y condiciones |
| byte | 8 | Números pequeños, ahorro de memoria |
| short | 16 | Números medianos |
| int | 32 | Números enteros de uso general |
| long | 64 | Números enteros muy grandes |
| float | 32 | Decimales con poca exigencia de precisión |
| double | 64 | Decimales que requieren mayor precisión |
| char | 16 | Un solo carácter |

En resumen, la diferencia principal entre los tipos numéricos enteros (`byte`, `short`, `int`, `long`) es simplemente el rango de valores que pueden almacenar, y entre los decimales (`float`, `double`) la diferencia principal es la precisión. Elegir el tipo correcto ayuda a que el programa use la memoria de forma eficiente y evita errores como el desbordamiento.

### 4.3 Impresión en consola

En Java existen dos métodos principales para mostrar información en la consola:

1. **`System.out.println()`**: imprime el texto y luego salta a una nueva línea. Esto significa que lo siguiente que se imprima aparecerá en la línea de abajo.

   ```java
   System.out.println("Hola mundo");
   System.out.println("Esto aparece en otra línea");
   ```

2. **`System.out.print()`**: imprime el texto pero **no** salta de línea. Lo siguiente que se imprima continuará en la misma línea.

   ```java
   System.out.print("Hola ");
   System.out.print("mundo");
   // Resultado: Hola mundo (en una sola línea)
   ```

**Diferencia principal:** `println` agrega automáticamente un salto de línea al final del texto, mientras que `print` no lo hace y deja el cursor justo después del texto impreso.

### 4.4 Código fuente completo

El siguiente programa cumple con todos los requisitos de la actividad: declara los 8 tipos de datos primitivos, declara una constante con `final`, imprime un mensaje inicial y muestra en consola el valor de cada variable identificando su tipo.

```java
public class Main {

    public static void main(String[] args) {

        // Constante declarada con "final"
        final double PI = 3.1416;

        // Declaración de los 8 tipos de datos primitivos
        boolean esEstudiante = true;
        byte edadEnAnios = 20;
        short anioDeNacimiento = 2005;
        int numeroDeDocumento = 123456789;
        long poblacionMundial = 8000000000L;
        float promedioDeNotas = 4.5f;
        double saldoDeCuenta = 1500000.75;
        char inicialDelNombre = 'J';

        // Mensaje inicial en consola
        System.out.println("¡Bienvenido al programa de tipos de datos en Java!");
        System.out.println("--------------------------------------------------");

        // Impresión de cada variable identificando su tipo
        System.out.println("Valor boolean: " + esEstudiante);
        System.out.println("Valor byte: " + edadEnAnios);
        System.out.println("Valor short: " + anioDeNacimiento);
        System.out.println("Valor int: " + numeroDeDocumento);
        System.out.println("Valor long: " + poblacionMundial);
        System.out.println("Valor float: " + promedioDeNotas);
        System.out.println("Valor double: " + saldoDeCuenta);
        System.out.println("Valor char: " + inicialDelNombre);
        System.out.println("Valor de la constante (final) PI: " + PI);
    }
}
```

### 4.5 Ejecución del programa en NetBeans

Se creó un nuevo proyecto Java en Apache NetBeans, se copió el código anterior en la clase principal y se ejecutó usando la opción **Run Project** (o el botón de "Play" verde).

**Captura de pantalla:** coloca aquí la imagen del proyecto en NetBeans con el código.

```
[COLOCA AQUÍ LA CAPTURA: código en NetBeans]
```

**Captura de pantalla:** coloca aquí la imagen de la consola de salida mostrando el resultado del programa.

```
[COLOCA AQUÍ LA CAPTURA: resultado en la consola de NetBeans]
```

---

## 5. Conclusiones

Con esta actividad se logró comprender qué son los tipos de datos primitivos en Java, cuánto espacio ocupan en memoria, qué rango de valores pueden almacenar y en qué situaciones conviene usar uno u otro. Además, se practicó la impresión de información en consola utilizando `System.out.println()` y `System.out.print()`, y se comprobó el funcionamiento del programa ejecutándolo en Apache NetBeans.

---

## 6. Estructura del repositorio

```
📦 nombre-del-repositorio
 ┣ 📜 Main.java
 ┣ 📜 README.md
 ┗ 📂 capturas
    ┣ 📷 jdk-instalacion.png
    ┣ 📷 java-version.png
    ┣ 📷 netbeans-instalacion.png
    ┣ 📷 netbeans-proyecto.png
    ┗ 📷 consola-resultado.png
```
