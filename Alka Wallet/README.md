# Alke Wallet

## Descripcion del proyecto

Alke Wallet es una aplicacion de consola creada en Java. El proyecto simula una billetera digital simple, donde un usuario puede crear una cuenta, revisar su saldo, depositar dinero, retirar dinero y convertir el saldo a otra moneda.

## Objetivo

El objetivo del proyecto es aplicar contenidos vistos en el modulo 1 y modulo 2, especialmente programacion orientada a objetos en Java.

En este proyecto se usan:

- Clases.
- Objetos.
- Atributos.
- Metodos.
- Constructores con parametros.
- Constructores sin parametros.
- Encapsulamiento.
- Getters y setters.
- Interface.
- Scanner.
- Pruebas unitarias con JUnit 5.

## Tecnologias utilizadas

- Lenguaje: Java.
- IDE: Eclipse.
- Pruebas unitarias: JUnit 5.
- Tipo de aplicacion: consola.

## Estructura del proyecto

El proyecto esta organizado de la siguiente forma:

- Principal.java: clase principal donde inicia el programa.
- Usuario.java: clase que representa al usuario de la billetera.
- CuentaWallet.java: clase que representa la cuenta digital.
- OperacionesCuenta.java: interface que define las operaciones principales de la cuenta.
- CuentaWalletTest.java: clase que contiene pruebas unitarias.

## Explicacion de las clases

### Usuario

La clase Usuario guarda los datos basicos de la persona que usa la billetera.

Tiene los atributos:

- nombre.
- correo.

Tambien tiene un constructor sin parametros, un constructor con parametros, getters y setters.

### OperacionesCuenta

OperacionesCuenta es una interface. En ella se definen los metodos principales que debe tener una cuenta:

- depositar.
- retirar.
- convertirMoneda.
- mostrarSaldo.

La interface no realiza las operaciones, solo indica que metodos deben existir.

### CuentaWallet

CuentaWallet es la clase que representa la billetera digital.

Esta clase implementa la interface OperacionesCuenta, por eso debe tener los metodos definidos en la interface.

Tiene los atributos:

- usuario.
- saldo.
- moneda.

Sus metodos permiten depositar dinero, retirar dinero, convertir el saldo a otra moneda y mostrar la informacion de la cuenta.

### Principal

La clase Principal contiene el metodo main. Desde esta clase comienza la ejecucion del programa.

Aqui se usa Scanner para pedir datos por consola, crear el usuario, crear la cuenta y ejecutar las operaciones de la billetera.

## Funcionalidades

La aplicacion permite:

- Crear un usuario con nombre y correo.
- Crear una cuenta con saldo inicial y moneda.
- Depositar dinero.
- Retirar dinero.
- Convertir el saldo a otra moneda.
- Mostrar el saldo actual.

## Conversion de moneda

Para convertir moneda se usa el valor de la nueva moneda.

Por ejemplo, si la cuenta tiene 100000 CLP y se quiere convertir a USD, se puede ingresar que 1 USD vale 940 CLP.

El calculo seria:

100000 / 940 = 106.38

Por eso el saldo convertido seria aproximadamente 106.38 USD.

## Como ejecutar el proyecto

1. Abrir el proyecto en Eclipse.
2. Abrir la clase Principal.java.
3. Hacer clic derecho sobre Principal.java.
4. Seleccionar Run As.
5. Seleccionar Java Application.
6. Ingresar los datos solicitados por consola.

## Como ejecutar las pruebas

1. Abrir la clase CuentaWalletTest.java.
2. Hacer clic derecho sobre el archivo.
3. Seleccionar Run As.
4. Seleccionar JUnit Test.
5. Revisar que las pruebas aparezcan en verde.

## Conclusiones

El proyecto cumple con una version simple de una billetera digital. Permite administrar fondos mediante deposito y retiro, ademas de convertir el saldo a otra moneda. Tambien incluye pruebas unitarias para comprobar que las operaciones principales funcionen correctamente.
