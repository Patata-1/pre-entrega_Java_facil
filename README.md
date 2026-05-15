# pre-entrega_Java_facil
Talento Tech | BackEnd JAVA - Comisión 26138 

# introducción
Para cumplir con la consigna, aproveché partes del proyecto guía de la clase y lo adapté para crear un simulador de cajero automático (sencillo, pero funcional). Organicé el código de forma modular. Creé carpetas (model, service, util, exception), algo similar al proyecto guía, y repartí el código, para que cada archivo tuviese responsabilidades y tareas diferentes, y dependientes. Cada archivo con su correspondiente ubicación (package com.) así java entiende qué debe relacionarse entre sí. Y utilicé la sentencia import para conectar los diferentes módulos, permitiendo que el Main interactue con los esos datos de manera organizada. 

# Productos.java | CuentaBancaria.java
El productos.java del proyecto guía me facilitó poder ordenar la información para representar una entidad financiera. Mantuve la idea de un objeto con atributos privados y métodos públicos. En donde definí la cuenta, con sus atributos (id,titular, saldo), en un entorno privado, pero que pueden ser modificados a través de los getters y setters de manera segura.

# ProductosService.java | CajeroServicio.java
Donde el proyecto guía agrega stock, mi sistema realiza depósitos, y donde se resta stock por ventas realizadas, mi sistema procesa retiros. En este caso, aunque resulta tentador regalar dinero al usuario, tuve la precaución de validar que no se pudiera retirar más de lo que se tiene en la cuenta. Por lo tanto, Cajeroservice detecta que no hay fondos, y lanza una excepción que el Main captura con el e.getMessage() y le avisa al usuario amablemente: "Saldo insuficiente", y lo devuelve al menú principal.

# Validador.java
El validador evita que ingresen texto en lugar de números (con el try-catch sobre InputMismatchException). No se admiten números negativos, y se valida que no esté vacío el titular de la cuenta. El nombre del titular es obligatorio y no se procesan campos vacíos.

# Main.java
Inicia con un cuenta de prueba para facilitar el testeo, sin tener que crear los datos cada vez que corre el programa.
Al igual que el proyecto guía, utilicé el ciclo "do while" para que el programa corra por lo menos una vez, despliegue el menú, y luego el sistema se pregunta si es distinto (!=) de 4. El sistema se repite.. a menos que el usuario elija la opción 4 para salir del programa.
Mantener el uso de case 1 -> { ... } permitió un código limpio y fácil de ordenar, y luego leer.