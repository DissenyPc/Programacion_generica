# Programacion_Generica ♻️

Proyecto de ejercicios prácticos de **programación genérica en Java** (Generics). Demuestra cómo crear clases y métodos parametrizados con tipos genéricos, así como su uso combinado con `ArrayList` y jerarquías de clases.

## 📂 Estructura del proyecto

```
src/
├── clases_propias/
│   ├── Pareja.java              → Clase genérica Pareja<A, B> con dos atributos de tipo variable
│   ├── UsoPareja.java           → Instanciación y uso de Pareja<> con distintos tipos
│   ├── MetodosGenericos.java    → Métodos genéricos estáticos con <T> en la firma
│   ├── empleado.java            → Clase base Empleado
│   └── trabajadores.java        → Subclase de Empleado
└── array_list/
    └── UsoEmpleado.java         → ArrayList<Empleado> con polimorfismo y genéricos
```

## ✨ Temas cubiertos

### 📌 Clase genérica `Pareja<A, B>`
```java
Pareja<String, Integer> par = new Pareja<>("Hola", 42);
```
Permite agrupar dos valores de cualquier tipo de forma tipada y segura.

### 📌 Métodos genéricos
```java
public static <T> void imprimir(T elemento) { ... }
```
Métodos que funcionan con cualquier tipo sin duplicar código.

### 📌 ArrayList con herencia
Uso de `ArrayList<Empleado>` con objetos de subclases (`trabajadores`) aprovechando el polimorfismo.

## 🛠️ Tecnologías

| Concepto | Descripción |
|---|---|
| **Genéricos** | Clases y métodos parametrizados con `<T>`, `<A, B>` |
| **Wildcards** | Uso de `?`, `extends`, `super` en parámetros genéricos |
| **ArrayList<T>** | Colección tipada con tipos genéricos |
| **Herencia** | Jerarquía `Empleado → Trabajadores` |
| **Polimorfismo** | Colecciones de la clase base con objetos de subclases |

## 🚀 Ejecución

```bash
java clases_propias.UsoPareja         # Uso de la clase genérica Pareja<A,B>
java clases_propias.MetodosGenericos  # Métodos genéricos
java array_list.UsoEmpleado           # ArrayList con herencia
```

## 📚 Conceptos aplicados

- **Clases genéricas** con uno o más parámetros de tipo
- **Métodos genéricos** con `<T>` en la declaración
- **Type safety** en tiempo de compilación con generics
- Combinación de **genéricos con herencia y polimorfismo**
- **ArrayList<T>** con tipos parametrizados

---
*Proyecto desarrollado como práctica de programación genérica (Generics) en Java.*
