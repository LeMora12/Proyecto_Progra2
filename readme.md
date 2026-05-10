# Mini-Proyecto IS-210 Programación II

## Requerimientos
El sistema tendrá que contar con una pantalla principal donde estarán centralizadas todas las funcionalidades del mismo.

El sistema contará con 4 funcionalidades principales que se separarán en pestañas:
#### **Excepciones:**
- El usuario podrá presionar los botones *Producir Excepción FormatNumber*, *Producir Excepción PlayerInWater*, *Producir Excepcion CantFly* y *Producir Excepción NeedsAKeyToOpen*.
- Debe de tener un checkbox donde al presionar se cambia los nombres de los botones de "Excepción" a "Error".
- Cada vez que se presione el boton debe de aparecer una ventana de diálogo de error o de advertencia.
- Incluira contadores de cada vez que se presione el boton que el usuario haya presionado.
- Si se cierra el programa, el sistema debe recordar las veces que hayamos presionado los botones

#### **Programas Externos:** 
- El usuario podrá presionar los botones *LLamar Mousepad*, *LLamar a Consola*, *LLamar HTOP en Consola* y *LLamar PING Google.com en consola*.
- Al presionar el boton seleccionado abrira una aplicacion del sistema.
- El último comando requiere recibir parámetros para hacer ping sobre la dirección de "google.com".

**Multi Hilo:** 
- El usuario podrá presionar el boton *Procesar*.
- Al presionar el boton *Procesar* procesara 3 objetos distintoss, donde cada uno entregará resultados cada uno independiente del resto.
- Incluira tablas donde aparecerea los resultados de cada uno de las ejecuciones realizadas.
- Se haran 3 procesos: ***`Factorial N<=40`***, ***`Fibonacci N<=50`*** y ***`Impares N<=2,000,000`*** donde se estara ejecutando en tiempo real incluyendo un scroll en cada tabla.
- Si se cierra el programa, el sistema debe recordar las veces que hayamos presionado los botones

**Archivos:** 
- El usuario podrá presionar el boton *Abrir*.
- Al presioner el boton *Abrir* deberá poder mostrar el equivalente a un File Dialog de Java Swing o Java AWT, el cual permite buscar archivos en un computador.
- Incluira una tabla donde aparecerea el archivo buscado por el Usuario y que se muestre la ruta del archivo abierto en un texto por encima de la tabla.

También, existirá una barra de menú ubicado en la parte superior del frame principal donde se encontrarán 2 opciones:
1. **Archivos:** Contiene las opciones relacionadas con los serializados y el cierre del programa:
- **Borrar Modelos de datos:** Elimina los datos que se hayan guardado del programa.
- **Salir:** Finaliza la ejecución del sistema.
2. **Ayuda:** Debe contener:
- **Acerca De:** desplegará una nueva ventana con informacion especifica del creador: 
- Autor del sistema
- Nombre del sistema
- Número de cuenta 
- Correo institucional 
- Asignatura
- Fecha
- Docente
- 2-3 párrafos de análisis principal
- **Instrucciones** Explicara como es el funcionamiento del programa

Finalmente se tendrá que generar Diálogos para las acciones del sistema ejecutados.

## Análisis Orientado a Objetos

### Program
Esta clase contiene los elementos GUI del sistema. La ventana será redimensionable pero al tener una configuración predeterminada de el tamaño de la ventana no se podra modificar en si el ancho y alto.

### CounterButton
Se contara las veces que el usuario haya presionado los botones de la pestaña Excepciónes asi acumulandolas en los label de cada uno de las excepciónes y errores asi haciendo que en el programa principal quede simplificado teniendo todo lo abstracto que debe de ejercer el boton en una sola clase.

### Configuration
Tendra las constantes de *Factorial*, *Fibonacci* y *Numeros Impares* para que nadie pueda modificar cuanto es el limite al calcuar cada uno de ellas y tendra el nombre del serializado teniendo un "data.clca".

### SaveStateData
Tiene la copia de los datos que se ocupan serializar.

### Serializable
Guarda el contenido de las ventanas, carga todo lo almacenado de los contenidos de las ventanas y permitira borrar el serializado que se haya creado.

### Factorial
Aqui se hara las secuencia de ejecucion para la pestaña Multi Hilos donde hara un hilo de **factorial** desde un *numero <= 40* donde calculara cada una y lo imprimira en el area de texto desigando y no interrumpira las demas secuencias de hilos.

### Fibonacci
Aqui se hara las secuencia de ejecucion para la pestaña Multi Hilos donde hara un hilo de **fibonacci** desde un *numero <= 50* donde calculara cada una y lo imprimira en el area de texto desigando y no interrumpira las demas secuencias de hilos.

### Odd
Aqui se hara las secuencia de ejecucion para la pestaña Multi Hilos donde hara un hilo de **numeros impares** desde un *numero <= 2,000,000* donde calculara cada una y lo imprimira en el area de texto desigando y no interrumpira las demas secuencias de hilos.

### SubProcess
Se ejecutan todos los porcesos que se deben de abrir como **mousepad** presionando el boton ***`Llamar a MousePad`*** ejecutando ese proceso de ejecucción, **consola** presionando el boton ***`Llamar a Consola`*** ejecutando ese proceso de ejecucción, **consola** y dentro de la **consola** se escribira el comando de **htop** ejecuatando el programa desde consola presionando el boton ***`Llamar HTOP en COnsola`*** ejecutando ese proceso de ejecucción y **consola** y dentro de la **consola** se escribira el comando de **ping google.com** y requiere recibir parámetros ejecuatando el programa desde consola presionando el boton ***`Llamar a PING Google.com desde Consola`*** ejecutando ese proceso de ejecucción

