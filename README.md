# Sistema de Gestión de Pedidos

Aplicación de consola desarrollada en Java para la gestión de clientes, productos y pedidos, aplicando los principios de Programación Orientada a Objetos, principios SOLID, genéricos, manejo personalizado de excepciones y el patrón de diseño **Strategy**.

## Integrantes

* **Mauricio Correa**
* **Martín Acosta**
  **Repositorio:** [https://github.com/whoismao/proyecto-poo](https://github.com/whoismao/proyecto-poo.git)

## Requisitos previos

* **Java Development Kit (JDK):** versión 17 o superior.
* **Git** (opcional, para clonar el repositorio).

## Estructura del proyecto

```text
src/
└── edu/
    └── ucab/
        └── app/
            ├── console/      # Menú interactivo e inicio de la aplicación (Main, ConsolaApp)
            ├── exception/    # Jerarquía de excepciones de negocio (NegocioException y subclases)
            ├── model/        # Entidades del dominio, estados y modalidades de entrega
            ├── repository/   # Interfaz genérica IRepositorio y almacenamiento en memoria
            └── service/      # Lógica de negocio y validaciones (Cliente, Producto y Pedido)