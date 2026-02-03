# 📻 RadioAlura

Este repositorio contiene el proyecto **RadioAlura**, desarrollado como **proyecto desafío** del curso **"Java: aplicando la Orientación a Objetos"**, perteneciente a la formación **Java Orientado a Objetos G9 – Oracle Next Education (ONE)**.

El proyecto simula una aplicación sencilla de reproducción y gestión de audios, aplicando de forma práctica los **principios fundamentales de la Programación Orientada a Objetos (POO)** en Java.

---

## 🎯 Objetivo del proyecto

El objetivo principal de RadioAlura es consolidar los conceptos de **Orientación a Objetos** mediante la creación de un modelo de dominio para distintos tipos de audio, permitiendo su reutilización y extensión.

Con este desafío se busca:

* Modelar un sistema usando clases, atributos y métodos
* Aplicar **herencia** para reutilizar comportamientos comunes
* Usar **polimorfismo** para tratar distintos tipos de audio de forma genérica
* Implementar **encapsulamiento** para proteger los datos
* Centralizar lógica común en clases base

---

## 🧠 Conceptos de POO aplicados

En el desarrollo del proyecto se aplicaron los siguientes pilares:

* **Abstracción:** Representación de audios mediante clases del dominio
* **Encapsulamiento:** Uso de modificadores de acceso y métodos públicos controlados
* **Herencia:** Clases específicas que extienden comportamientos comunes
* **Polimorfismo:** Manejo de diferentes tipos de audio desde una referencia base
* **Reutilización de código:** Centralización de lógica compartida

---

## 🗂️ Estructura del proyecto

```text
src/
└── com.aluracursos.radioalura
    ├── modelos
    │   ├── Audio.java
    │   ├── Cancion.java
    │   ├── Podcast.java
    │   └── MisFavoritos.java
    └── principal
        └── Principal.java
```

### 📁 Paquete `modelos`

Contiene las clases que representan el dominio de la aplicación:

* **Audio:** Clase base con atributos y comportamientos comunes
* **Cancion:** Representa una canción musical
* **Podcast:** Representa un podcast
* **MisFavoritos:** Gestiona y clasifica los audios favoritos

### ▶️ Paquete `principal`

* **Principal:** Clase encargada de ejecutar el programa y probar el funcionamiento del modelo creado.

---

## 🛠️ Tecnologías utilizadas

* **Lenguaje:** Java
* **IDE:** IntelliJ IDEA
* **Paradigma:** Programación Orientada a Objetos

---

## 📚 Formación

* **Curso:** Java: aplicando la Orientación a Objetos
* **Proyecto:** Desafío RadioAlura
* **Programa:** Oracle Next Education (ONE)
* **Ruta:** Java Orientado a Objetos
* **Grupo:** G9

---

✍️ *Proyecto desafío desarrollado como parte del proceso de aprendizaje y consolidación de la Programación Orientada a Objetos en Java.*
