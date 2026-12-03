MARTINEZ JOSE JAFET 
07/12/2026
PRACTICA03: CONTESTADORA TELEFONICA 

Este repositorio contiene la solución a la Práctica 03 de Introducción a Ciencias de la Computación (ICC). El programa simula en consola el funcionamiento básico de una contestadora telefónica en Java utilizando arreglos de objetos.
Descripción del proyecto

La contestadora cuenta con una capacidad por omisión para 10 mensajes y permite guardar recados nuevos (reutilizando casillas vacías o mensajes que ya fueron escuchados), consultar el mensaje nuevo más reciente o reproducir todos los mensajes pendientes mediante un menú interactivo en consola.
Archivos incluidos
 Mensaje.java: Modela cada recado con su contenido de texto (String contenido) y un estado de lectura (boolean escuchado). Incluye sus constructores, métodos de acceso/modificación y los métodos escuchar() y fueEscuchado().
 Contestadora.java: Administra el arreglo de objetos Mensaje. Implementa la lógica para agregar mensajes, escuchar el mensaje nuevo más reciente, escuchar todos los mensajes sin leer y ejecutar el menú principal (main).

Dificultades durante el desarrollo

Durante la realización de la práctica se presentaron algunos retos importantes:

 Manejo de posiciones nulas y mensajes leídos: Al recorrer el arreglo de objetos, fue necesario validar siempre que una casilla no fuera null antes de llamar a métodos como fueEscuchado() para evitar errores de ejecución (NullPointerException), así como coordinar correctamente cuándo sobrescribir un mensaje ya escuchado.

 Lógica de recorrido según cada opción: Mientras que agregar mensajes y escuchar todos requiere recorrer el arreglo de inicio a fin, obtener el mensaje más reciente sin escuchar implicó invertir el recorrido (de atrás hacia adelante) para localizar el último recado registrado.

 Lectura de datos en consola con Scanner: Al combinar la lectura de opciones numéricas (nextInt()) con cadenas de texto (nextLine()) dentro del menú interactivo, se tuvo que controlar la limpieza del salto de línea en el búfer para evitar que el programa se saltara la capturadora.

 Mi propia prueba es la siguiente:
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1    
Introduce Mensaje --> Hola 
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1
Introduce Mensaje --> Hola 
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1
Introduce Mensaje --> como estas 
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1           
Introduce Mensaje --> Bien y tu ??
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1 
Introduce Mensaje --> Tambien bien, luego hablamos, adios 
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1       
Introduce Mensaje --> adios 
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 2
Mensaje 6: adios 
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 3
Mensaje 1: Hola 
Mensaje 2: Hola 
Mensaje 3: como estas 
Mensaje 4: Bien y tu ??
Mensaje 5: Tambien bien, luego hablamos, adios 
5 mensaje(s) escuchados
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 4
