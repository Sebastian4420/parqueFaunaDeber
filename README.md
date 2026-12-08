<div align="center">
  <h1 style="border-bottom: none; margin-bottom: 0;">Escuela Politécnica Nacional - EPN</h1>
  <h2 style="border-bottom: none; margin-top: 0; margin-bottom: 0;">Escuela de Formación de Tecnólogos - ESFOT</h2>
  <h3 style="margin-top: 10px;">Sistema de gestión de un parque de fauna</h3>
</div>

> **Estudiantes:**   
> Sebastián Tobar   
> Melva P Suarez C. ·  
> **Asignatura:** Programación Orientada a Objetos  
> **Lenguaje:** Java (JDK 21 o superior · probado en JDK 21)

---

## Tabla de contenido

1. [Descripción](#1-descripción)
2. [Objetivos](#2-objetivos)
3. [Estructura del proyecto](#3-estructura-del-proyecto)
4. [Diagrama UML](#4-diagrama-uml)
5. [Diseño del modelo](#5-diseño-del-modelo)
6. [Matriz de capacidades](#6-matriz-de-capacidades)
7. [Reglas de negocio](#7-reglas-de-negocio)
8. [Compilación](#8-compilación)
9. [Ejecución](#9-ejecución)
10. [Menú interactivo](#10-menú-interactivo)
11. [Pruebas de funcionamiento](#11-pruebas-de-funcionamiento)
12. [Preguntas de análisis](#12-preguntas-de-análisis)
13. [Aportes de cada integrante](#13-aportes-de-cada-integrante)
14. [Conclusiones](#14-conclusiones)

---

## 1. Descripción

**ParqueFauna** es una aplicación de consola desarrollada en Java que permite a un parque de fauna **registrar, consultar, clasificar y administrar** sus animales, controlar su **energía y alimentación**, ejecutar **actividades** (volar, nadar, caminar, trepar, correr y bucear) y generar **estadísticas** actualizadas.

El proyecto amplía el trabajo realizado en clase y aplica los siguientes conceptos de la Programación Orientada a Objetos:

- Clases y objetos, encapsulamiento y constructores.
- Sobrecarga y sobrescritura de métodos.
- Herencia simple y multinivel.
- Clases abstractas y retorno covariante.
- Interfaces múltiples.
- Polimorfismo, casting explícito e `instanceof`.
- Colecciones `ArrayList` y `HashMap`.
- Organización en paquetes.

> No utiliza interfaz gráfica, base de datos ni bibliotecas externas.

## 2. Objetivos

**General:** ampliar el proyecto de clase para construir un sistema de gestión de fauna aplicando los pilares de la POO.

**Específicos:**

- Modelar una jerarquía de animales con herencia multinivel (`Animal` → clase intermedia → clase concreta).
- Representar las capacidades de cada especie mediante seis interfaces.
- Administrar los animales con colecciones que se mantienen sincronizadas.
- Implementar un menú interactivo con validaciones y reglas de negocio.
- Documentar el diseño (UML), las pruebas y las respuestas de análisis.

## 3. Estructura del proyecto

```text
parqueFaunaDeber/
├── README.md
├── .gitignore
├── diagramas/
│   └── Diagrama_parque_fauna.png
├── documentacion/
│   ├── matriz_capacidades.csv
│   └── pruebas.md
└── src/
    ├── app/
    │   └── Main.java
    ├── contratos/                  # 6 interfaces (capacidades)
    │   ├── Buceador.java
    │   ├── Caminante.java
    │   ├── Corredor.java
    │   ├── Nadador.java
    │   ├── Trepador.java
    │   └── Volador.java
    ├── modelo/                     # 6 abstractas + 27 concretas
    │   ├── Animal.java             # abstracta (base)
    │   ├── Mamifero.java        # abstracta
    │   ├── Ave.java             # abstracta
    │   ├── Reptil.java          # abstracta
    │   ├── Pez.java             # abstracta
    │   ├── Invertebrado.java    # abstracta
    │   ├── Aguila.java
    │   ├── Avestruz.java
    │   ├── Cisne.java
    │   ├── Cocodrilo.java
    │   ├── Delfin.java
    │   ├── Elefante.java
    │   ├── Flamenco.java
    │   ├── Foca.java
    │   ├── Ganso.java
    │   ├── Guepardo.java
    │   ├── Hipopotamo.java
    │   ├── Jaguar.java
    │   ├── Koala.java
    │   ├── Lagarto.java
    │   ├── Lobo.java
    │   ├── Loro.java
    │   ├── Mono.java
    │   ├── Murcielago.java
    │   ├── Nutria.java
    │   ├── Orca.java
    │   ├── Pato.java
    │   ├── Pelicano.java
    │   ├── Perro.java
    │   ├── Pinguino.java
    │   ├── Pulpo.java
    │   ├── Tiburon.java
    │   └── TortugaTerrestre.java
    └── servicios/
        └── ParqueFauna.java
```

### Resumen de componentes

| Paquete | Contenido | Cantidad |
|---|---|---|
| `app` | Punto de entrada (`Main`) con el menú interactivo | 1 clase |
| `contratos` | Interfaces de capacidades | 6 interfaces |
| `modelo` | `Animal`, clases abstractas intermedias y clases concretas | 1 + 5 abstractas + 27 concretas |
| `servicios` | Lógica de administración del parque (`ParqueFauna`) | 1 clase |

## 4. Diagrama UML

> El diagrama incluye clases abstractas, clases concretas, interfaces y sus relaciones (herencia, implementación y asociación con `ParqueFauna`).  
> También se incluye la versión en imagen: [Diagrama UML del parque de fauna](diagramas/Diagrama_parque_fauna.png)

**Leyenda:** `<|--` herencia (`extends`) · `..|>` implementación (`implements`) · `o--` agregación · `-->` uso · `*` método abstracto · `$` estático · `-` privado · `#` protegido · `+` público.

```mermaid
classDiagram
    direction LR

%% ===== INTERFACES =====
    class Volador {
        <<interface>>
        +volar() void
    }
    class Nadador {
        <<interface>>
        +nadar() void
    }
    class Caminante {
        <<interface>>
        +caminar() void
    }
    class Trepador {
        <<interface>>
        +trepar() void
    }
    class Corredor {
        <<interface>>
        +correr() void
    }
    class Buceador {
        <<interface>>
        +bucear() void
    }

%% ===== CLASE BASE =====
    class Animal {
        <<abstract>>
        -int id
        -String nombre
        -int edad
        -double peso
        -int energia
        -String habitat
        -int cantidadAlimentos
        #COSTO_VOLAR int$
        #COSTO_NADAR int$
        #COSTO_CAMINAR int$
        #COSTO_TREPAR int$
        #COSTO_CORRER int$
        #COSTO_BUCEAR int$
        +Animal(int id, String nombre, int edad, double peso, int energia, String habitat)
        +getId() int
        +getNombre() String
        +getEdad() int
        +getPeso() double
        +getEnergia() int
        +getHabitat() String
        +getCantidadAlimentos() int
        +setId(int id) void
        +setNombre(String nombre) void
        +setEdad(int edad) void
        +setPeso(double peso) void
        +setEnergia(int energia) void
        +setHabitat(String habitat) void
        +setCantidadAlimentos(int cantidad) void
        +emitirSonido() void*
        +obtenerTipoAnimal() String*
        +copia() Animal*
        +mostrarInformacion() void
        +descansar() void
        +descansar(int minutos) void
        +alimentar() void
        +alimentar(int cantidad) void
        #gastarEnergia(int costo) boolean
    }

%% ===== ABSTRACTAS INTERMEDIAS =====
    class Mamifero {
        <<abstract>>
        -String tipoPelaje
        +getTipoPelaje() String
        +setTipoPelaje(String tipoPelaje) void
    }
    class Ave {
        <<abstract>>
        -double envergaduraAlas
        +getEnvergaduraAlas() double
        +setEnvergaduraAlas(double envergaduraAlas) void
    }
    class Reptil {
        <<abstract>>
        -double temperaturaCorporal
        +getTemperaturaCorporal() double
        +setTemperaturaCorporal(double temperaturaCorporal) void
    }
    class Pez {
        <<abstract>>
        -String tipoAgua
        +getTipoAgua() String
        +setTipoAgua(String tipoAgua) void
    }
    class Invertebrado {
        <<abstract>>
        -int numeroBrazos
        +getNumeroBrazos() int
        +setNumeroBrazos(int numeroBrazos) void
    }

%% ===== CLASES CONCRETAS =====
    class Pato {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Pato
        +volar() void
        +nadar() void
        +caminar() void
    }
    class Aguila {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Aguila
        +volar() void
        +caminar() void
    }
    class Pinguino {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Pinguino
        +nadar() void
        +caminar() void
        +bucear() void
    }
    class Ganso {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Ganso
        +volar() void
        +nadar() void
        +caminar() void
    }
    class Cisne {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Cisne
        +volar() void
        +nadar() void
        +caminar() void
    }
    class Avestruz {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Avestruz
        +caminar() void
        +correr() void
    }
    class Flamenco {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Flamenco
        +volar() void
        +caminar() void
    }
    class Pelicano {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Pelicano
        +volar() void
        +nadar() void
        +caminar() void
    }
    class Loro {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Loro
        +volar() void
        +caminar() void
    }
    class Delfin {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Delfin
        +nadar() void
        +bucear() void
    }
    class Foca {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Foca
        +nadar() void
        +caminar() void
        +bucear() void
    }
    class Elefante {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Elefante
        +nadar() void
        +caminar() void
    }
    class Murcielago {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Murcielago
        +volar() void
    }
    class Hipopotamo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Hipopotamo
        +nadar() void
        +caminar() void
    }
    class Perro {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Perro
        +nadar() void
        +caminar() void
        +correr() void
    }
    class Orca {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Orca
        +nadar() void
        +bucear() void
    }
    class Lobo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Lobo
        +nadar() void
        +caminar() void
        +correr() void
    }
    class Mono {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Mono
        +caminar() void
        +trepar() void
    }
    class Jaguar {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Jaguar
        +nadar() void
        +caminar() void
        +trepar() void
        +correr() void
    }
    class Guepardo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Guepardo
        +caminar() void
        +correr() void
    }
    class Koala {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Koala
        +caminar() void
        +trepar() void
    }
    class Nutria {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Nutria
        +nadar() void
        +caminar() void
        +bucear() void
    }
    class TortugaTerrestre {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() TortugaTerrestre
        +caminar() void
    }
    class Cocodrilo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Cocodrilo
        +nadar() void
        +caminar() void
    }
    class Lagarto {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Lagarto
        +caminar() void
        +trepar() void
    }
    class Tiburon {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Tiburon
        +nadar() void
    }
    class Pulpo {
        +emitirSonido() void
        +obtenerTipoAnimal() String
        +copia() Pulpo
        +nadar() void
        +bucear() void
    }

%% ===== SERVICIO Y PUNTO DE ENTRADA =====
    class ParqueFauna {
        -ArrayList~Animal~ animales
        -HashMap~Integer,Animal~ animalesPorId
        -ArrayList~Volador~ voladores
        -ArrayList~Nadador~ nadadores
        -ArrayList~Caminante~ caminantes
        -ArrayList~Trepador~ trepadores
        -ArrayList~Corredor~ corredores
        -ArrayList~Buceador~ buceadores
        +registrarAnimal(Animal animal) boolean
        +eliminarAnimal(int id) boolean
        +buscarPorId(int id) Animal
        +buscarPorNombre(String nombre) ArrayList~Animal~
        +duplicarAnimal(int id) Animal
        +clasificarPorCapacidad(Animal animal) void
        +ejecutarActividad(int id, String actividad) boolean
        +alimentarAnimal(int id) boolean
        +descansarAnimal(int id) boolean
        +mostrarConVariasCapacidades() void
        +mostrarEstadisticas() void
    }
    class Main {
        +main(String[] args) void$
    }

%% ===== HERENCIA =====
    Animal <|-- Mamifero
    Animal <|-- Ave
    Animal <|-- Reptil
    Animal <|-- Pez
    Animal <|-- Invertebrado
    Ave <|-- Pato
    Ave <|-- Aguila
    Ave <|-- Pinguino
    Ave <|-- Ganso
    Ave <|-- Cisne
    Ave <|-- Avestruz
    Ave <|-- Flamenco
    Ave <|-- Pelicano
    Ave <|-- Loro
    Mamifero <|-- Delfin
    Mamifero <|-- Foca
    Mamifero <|-- Elefante
    Mamifero <|-- Murcielago
    Mamifero <|-- Hipopotamo
    Mamifero <|-- Perro
    Mamifero <|-- Orca
    Mamifero <|-- Lobo
    Mamifero <|-- Mono
    Mamifero <|-- Jaguar
    Mamifero <|-- Guepardo
    Mamifero <|-- Koala
    Mamifero <|-- Nutria
    Reptil <|-- TortugaTerrestre
    Reptil <|-- Cocodrilo
    Reptil <|-- Lagarto
    Pez <|-- Tiburon
    Invertebrado <|-- Pulpo

%% ===== IMPLEMENTACION DE INTERFACES =====
    Pato ..|> Volador
    Pato ..|> Nadador
    Pato ..|> Caminante
    Aguila ..|> Volador
    Aguila ..|> Caminante
    Pinguino ..|> Nadador
    Pinguino ..|> Caminante
    Pinguino ..|> Buceador
    Ganso ..|> Volador
    Ganso ..|> Nadador
    Ganso ..|> Caminante
    Cisne ..|> Volador
    Cisne ..|> Nadador
    Cisne ..|> Caminante
    Avestruz ..|> Caminante
    Avestruz ..|> Corredor
    Flamenco ..|> Volador
    Flamenco ..|> Caminante
    Pelicano ..|> Volador
    Pelicano ..|> Nadador
    Pelicano ..|> Caminante
    Loro ..|> Volador
    Loro ..|> Caminante
    Delfin ..|> Nadador
    Delfin ..|> Buceador
    Foca ..|> Nadador
    Foca ..|> Caminante
    Foca ..|> Buceador
    Elefante ..|> Nadador
    Elefante ..|> Caminante
    Murcielago ..|> Volador
    Hipopotamo ..|> Nadador
    Hipopotamo ..|> Caminante
    Perro ..|> Nadador
    Perro ..|> Caminante
    Perro ..|> Corredor
    Orca ..|> Nadador
    Orca ..|> Buceador
    Lobo ..|> Nadador
    Lobo ..|> Caminante
    Lobo ..|> Corredor
    Mono ..|> Caminante
    Mono ..|> Trepador
    Jaguar ..|> Nadador
    Jaguar ..|> Caminante
    Jaguar ..|> Trepador
    Jaguar ..|> Corredor
    Guepardo ..|> Caminante
    Guepardo ..|> Corredor
    Koala ..|> Caminante
    Koala ..|> Trepador
    Nutria ..|> Nadador
    Nutria ..|> Caminante
    Nutria ..|> Buceador
    TortugaTerrestre ..|> Caminante
    Cocodrilo ..|> Nadador
    Cocodrilo ..|> Caminante
    Lagarto ..|> Caminante
    Lagarto ..|> Trepador
    Tiburon ..|> Nadador
    Pulpo ..|> Nadador
    Pulpo ..|> Buceador

%% ===== ASOCIACIONES =====
    Main --> ParqueFauna : usa
    ParqueFauna o-- Animal : animales / animalesPorId
    ParqueFauna o-- Volador
    ParqueFauna o-- Nadador
    ParqueFauna o-- Caminante
    ParqueFauna o-- Trepador
    ParqueFauna o-- Corredor
    ParqueFauna o-- Buceador
```

## 5. Diseño del modelo

### 5.1 Clase base `Animal` (abstracta)

Todos los atributos son **privados** y se acceden mediante getters y setters con validaciones.

| Atributo | Tipo | Validación |
|---|---|---|
| `id` | `int` | Positivo y único en el parque |
| `nombre` | `String` | No vacío |
| `edad` | `int` | No negativa |
| `peso` | `double` | Mayor que cero |
| `energia` | `int` | Entre 0 y 100 |
| `habitat` | `String` | Hábitat asignado (no vacío) |
| `cantidadAlimentos` | `int` | No negativa |

> La validación «único en el parque» no puede hacerla el propio animal (no conoce a los demás), por eso la realiza `ParqueFauna.registrarAnimal()`.

**Métodos abstractos** (cada clase concreta los implementa):

```java
public abstract void emitirSonido();
public abstract String obtenerTipoAnimal();
public abstract Animal copia();
```

**Métodos concretos** (con sobrecarga en `descansar` y `alimentar`):

```java
public void mostrarInformacion();
public void descansar();
public void descansar(int minutos);
public void alimentar();
public void alimentar(int cantidad);
protected boolean gastarEnergia(int costo);   // valida y descuenta la energía de una actividad
```

### 5.2 Herencia multinivel

Las clases abstractas intermedias definen un atributo propio, lo validan en su setter, usan `super()` en sus constructores y sobrescriben `mostrarInformacion()`.

| Clase abstracta | Atributo propio | Animales |
|---|---|---|
| `Mamifero` | `tipoPelaje` (`String`) | Delfín, Foca, Elefante, Murciélago, Hipopótamo, Perro, Orca, Lobo, Mono, Jaguar, Guepardo, Koala, Nutria |
| `Ave` | `envergaduraAlas` (`double`) | Pato, Águila, Pingüino, Ganso, Cisne, Avestruz, Flamenco, Pelícano, Loro |
| `Reptil` | `temperaturaCorporal` (`double`) | Tortuga terrestre, Cocodrilo, Lagarto |
| `Pez` | `tipoAgua` (`String`) | Tiburón |
| `Invertebrado` | `numeroBrazos` (`int`) | Pulpo |

```text
Animal (abstracta)
 ├── Mamifero (abstracta) ── Delfín, Foca, Elefante, Murciélago, Hipopótamo, Perro, Orca,
 │                           Lobo, Mono, Jaguar, Guepardo, Koala, Nutria
 ├── Ave (abstracta) ─────── Pato, Águila, Pingüino, Ganso, Cisne, Avestruz, Flamenco,
 │                           Pelícano, Loro
 ├── Reptil (abstracta) ──── Tortuga terrestre, Cocodrilo, Lagarto
 ├── Pez (abstracta) ─────── Tiburón
 └── Invertebrado (abstracta) ── Pulpo
```

### 5.3 Interfaces (capacidades)

```java
public interface Volador   { void volar();   }
public interface Nadador   { void nadar();   }
public interface Caminante { void caminar(); }
public interface Trepador  { void trepar();  }
public interface Corredor  { void correr();  }
public interface Buceador  { void bucear();  }
```

Cada animal implementa **únicamente** las interfaces de sus capacidades habituales; no existen métodos vacíos para capacidades inexistentes.

### 5.4 Animales implementados (27 clases concretas)

| N.º | Animal | Origen |
|---|---|---|
| 1 | Pato | Fase 1 |
| 2 | Águila | Fase 1 |
| 3 | Pingüino | Fase 1 |
| 4 | Tortuga terrestre | Fase 1 |
| 5 | Delfín | Fase 1 |
| 6 | Ganso | Fase 1 |
| 7 | Cisne | Fase 1 |
| 8 | Foca | Fase 1 |
| 9 | Elefante | Fase 1 |
| 10 | Murciélago | Fase 1 |
| 11 | Avestruz | Fase 1 |
| 12 | Tiburón | Fase 1 |
| 13 | Cocodrilo | Fase 1 |
| 14 | Hipopótamo | Fase 1 |
| 15 | Flamenco | Fase 1 |
| 16 | Perro | Fase 1 |
| 17 | Orca | Fase 1 |
| 18 | Pelícano | Fase 1 |
| 19 | Lobo | Libre elección |
| 20 | Loro | Libre elección |
| 21 | Lagarto | Libre elección |
| 22 | Mono | Fase 4 |
| 23 | Jaguar | Fase 4 |
| 24 | Guepardo | Fase 4 |
| 25 | Koala | Fase 4 |
| 26 | Nutria | Fase 4 |
| 27 | Pulpo | Fase 4 |

## 6. Matriz de capacidades

> La matriz también se conserva en [documentacion/matriz_capacidades.csv](documentacion/matriz_capacidades.csv).  
> ✔ = capacidad habitual de la especie (implementa la interfaz) · · = no la tiene (no implementa la interfaz).

| N.º | Animal | Clase | Volar | Nadar | Caminar | Trepar | Correr | Bucear | Total |
|:--:|---|---|:--:|:--:|:--:|:--:|:--:|:--:|:--:|
| 1 | Pato | Ave | ✔ | ✔ | ✔ | · | · | · | 3 |
| 2 | Águila | Ave | ✔ | · | ✔ | · | · | · | 2 |
| 3 | Pingüino | Ave | · | ✔ | ✔ | · | · | ✔ | 3 |
| 4 | Ganso | Ave | ✔ | ✔ | ✔ | · | · | · | 3 |
| 5 | Cisne | Ave | ✔ | ✔ | ✔ | · | · | · | 3 |
| 6 | Avestruz | Ave | · | · | ✔ | · | ✔ | · | 2 |
| 7 | Flamenco | Ave | ✔ | · | ✔ | · | · | · | 2 |
| 8 | Pelícano | Ave | ✔ | ✔ | ✔ | · | · | · | 3 |
| 9 | Loro | Ave | ✔ | · | ✔ | · | · | · | 2 |
| 10 | Delfín | Mamifero | · | ✔ | · | · | · | ✔ | 2 |
| 11 | Foca | Mamifero | · | ✔ | ✔ | · | · | ✔ | 3 |
| 12 | Elefante | Mamifero | · | ✔ | ✔ | · | · | · | 2 |
| 13 | Murciélago | Mamifero | ✔ | · | · | · | · | · | 1 |
| 14 | Hipopótamo | Mamifero | · | ✔ | ✔ | · | · | · | 2 |
| 15 | Perro | Mamifero | · | ✔ | ✔ | · | ✔ | · | 3 |
| 16 | Orca | Mamifero | · | ✔ | · | · | · | ✔ | 2 |
| 17 | Lobo | Mamifero | · | ✔ | ✔ | · | ✔ | · | 3 |
| 18 | Mono | Mamifero | · | · | ✔ | ✔ | · | · | 2 |
| 19 | Jaguar | Mamifero | · | ✔ | ✔ | ✔ | ✔ | · | 4 |
| 20 | Guepardo | Mamifero | · | · | ✔ | · | ✔ | · | 2 |
| 21 | Koala | Mamifero | · | · | ✔ | ✔ | · | · | 2 |
| 22 | Nutria | Mamifero | · | ✔ | ✔ | · | · | ✔ | 3 |
| 23 | Tortuga terrestre | Reptil | · | · | ✔ | · | · | · | 1 |
| 24 | Cocodrilo | Reptil | · | ✔ | ✔ | · | · | · | 2 |
| 25 | Lagarto | Reptil | · | · | ✔ | ✔ | · | · | 2 |
| 26 | Tiburón | Pez | · | ✔ | · | · | · | · | 1 |
| 27 | Pulpo | Invertebrado | · | ✔ | · | · | · | ✔ | 2 |
| | **Total** | | **8** | **17** | **22** | **4** | **5** | **6** | **62** |

## 7. Reglas de negocio

### 7.1 Efecto de las actividades sobre la energía

| Actividad | Efecto sobre la energía |
|---|---|
| Alimentar sin parámetros | +20 |
| Alimentar con cantidad | +5 por unidad |
| Descansar sin parámetros | +10 |
| Descansar con minutos | +1 por minuto |
| Volar | −15 |
| Nadar | −10 |
| Caminar | −5 |
| Trepar | −12 |
| Correr | −20 |
| Bucear | −18 |

- La energía siempre se limita al rango **0–100**.
- Si la energía es **insuficiente**, la actividad se rechaza y la energía no cambia.
- Cada llamada válida a `alimentar` incrementa en uno el contador `cantidadAlimentos`.
- Los valores son de **simulación**, no biológicos.

### 7.2 Colecciones del servicio `ParqueFauna`

```java
ArrayList<Animal> animales = new ArrayList<>();
HashMap<Integer, Animal> animalesPorId = new HashMap<>();
ArrayList<Volador> voladores = new ArrayList<>();
ArrayList<Nadador> nadadores = new ArrayList<>();
ArrayList<Caminante> caminantes = new ArrayList<>();
ArrayList<Trepador> trepadores = new ArrayList<>();
ArrayList<Corredor> corredores = new ArrayList<>();
ArrayList<Buceador> buceadores = new ArrayList<>();
```

- Los animales se **clasifican automáticamente** con `instanceof` y casting explícito al registrarlos.
- Las colecciones se mantienen actualizadas al **registrar, eliminar o duplicar**.
- **No se permiten IDs repetidos.**

### 7.3 Duplicación con retorno covariante

Cada clase concreta sobrescribe `copia()` retornando su propio tipo:

```java
@Override
public Pato copia() {
    Pato copia = new Pato(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitat(), getEnvergaduraAlas());
    copia.setCantidadAlimentos(getCantidadAlimentos());
    return copia;
}
```

- La copia conserva los atributos y el tipo concreto.
- `ParqueFauna.duplicarAnimal()` le asigna un **nuevo ID** antes de registrarla.
- Modificar la copia **no altera** el original (son objetos distintos).

## 8. Compilación

**Requisitos:** JDK 8 o superior (probado en JDK 21). Verificar la instalación:

```bash
java -version
javac -version
```

Desde la carpeta raíz del proyecto (`parqueFaunaDeber/`):

**Linux / macOS**

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
```

**Windows (PowerShell)**

```powershell
mkdir out -Force
javac -encoding UTF-8 -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
```

**Windows (CMD)**

```cmd
mkdir out
dir /s /B src\*.java > fuentes.txt
javac -encoding UTF-8 -d out @fuentes.txt
```

## 9. Ejecución

```bash
java -cp out app.Main
```

En Windows, si la consola muestra mal las tildes, ejecutar antes `chcp 65001` o usar `java -Dfile.encoding=UTF-8 -cp out app.Main`.

**Desde IntelliJ IDEA:** abrir el proyecto, ubicar `src/app/Main.java` y ejecutar con ▶ _Run 'Main.main()'_.

## 10. Menú interactivo

El menú se mantiene activo hasta seleccionar **0. Salir**. Una opción inválida muestra un mensaje y regresa al menú.

```text
1. Registrar animal
2. Mostrar todos los animales
3. Buscar animal por ID
4. Buscar animal por nombre
5. Modificar información de un animal
6. Eliminar animal
7. Escuchar sonidos
8. Clasificar animales por tipo
9. Clasificar animales por capacidad
10. Ejecutar actividad de un animal
11. Alimentar animal
12. Permitir descansar a un animal
13. Duplicar animal
14. Mostrar animales con varias capacidades
15. Mostrar estadísticas
0. Salir
```

- **Registro (1):** se elige la especie (27 opciones), se ingresan los datos comunes y el atributo propio de su categoría (envergadura, pelaje, temperatura, tipo de agua o número de brazos); todo se valida y un dato inválido rechaza el registro.
- **Submenú de capacidades (9):** voladores, nadadores, caminantes, trepadores, corredores o buceadores; `0` regresa.
- **Submenú de actividades (10):** volar, nadar, caminar, trepar, correr o bucear; solicita el ID y comprueba que el animal exista, que implemente la interfaz correspondiente (p. ej., un elefante no puede volar) y que tenga energía suficiente; `0` regresa.
- **Estadísticas (15):** total de animales, número por tipo y por capacidad, animales con una, dos o tres o más capacidades, promedio de edad, peso y energía, animal de mayor peso y de mayor edad, animales con energía inferior a 20 y total de alimentaciones.

## 11. Pruebas de funcionamiento

El detalle completo (procedimiento, resultado esperado y espacio para la captura de cada caso) está en [`documentacion/pruebas.md`](documentacion/pruebas.md). Las capturas de la ejecución se guardan en `documentacion/capturas/` como `captura_01.png` … `captura_16.png`.

## 12. Preguntas de análisis

**1. ¿Qué ventajas proporciona la herencia multinivel?**

Permite reutilizar código y poner cada atributo en el nivel que le corresponde. 
En el proyecto, Animal guarda lo común a todas las especies (id, nombre, edad, peso, energía, hábitat) junto con las 
validaciones y los métodos alimentar, descansar y gastarEnergia. La clase intermedia Ave agrega solo envergaduraAlas y resuelve 
obtenerTipoAnimal() una única vez para todas las aves. 
Pato, Águila o Loro solo definen lo propio de su especie: sonido, capacidades y copia. 
Si se cambia una validación en Animal, las 27 clases concretas la heredan sin modificarlas. Además, la jerarquía refleja la 
clasificación biológica (mamíferos, aves, reptiles, peces e invertebrados) y permite tratar a cualquier especie como un Animal 
mediante polimorfismo.

**2. ¿Por qué las capacidades son interfaces?**

Porque volar, nadar o caminar son habilidades que comparten animales de ramas distintas. 
Un Pato (Ave) y un Murciélago (Mamífero) vuelan, pero no tienen la misma clase padre, y Java no permite heredar de más de una clase. 
Con interfaces, cada animal combina solo las capacidades que realmente tiene:
Pato implementa Volador, Nadador y Caminante; Jaguar implementa cuatro; Murciélago solo una. Así no hay métodos vacíos para acciones
imposibles y ParqueFauna puede agrupar a los animales por capacidad.

**3. ¿Qué diferencia existe entre extends e implements?**

extends expresa herencia entre clases: la subclase recibe los atributos y métodos de una sola superclase (Pato extends Ave).
implements indica que la clase cumple el contrato de una interfaz y está obligada a escribir sus métodos; una clase 
puede implementar varias interfaces a la vez (Pato implements Volador, Nadador, Caminante). La herencia aporta código ya hecho,
mientras que la interfaz solo aporta un compromiso de comportamiento.

**4. ¿Por qué un animal puede pertenecer a varias colecciones?**

Porque cada colección es una vista distinta de los mismos objetos y guarda referencias, no copias. Un Pato es a la vez un Animal,
un Volador, un Nadador y un Caminante, así que ParqueFauna.registrar() lo agrega a la lista animales, al mapa animalesPorId y a 
las listas voladores, nadadores y caminantes. Por eso, al eliminar un animal, el método eliminar() lo quita de todas esas colecciones 
para que se mantengan sincronizadas.

**5. ¿Qué ventaja proporciona el retorno covariante?**

Permite que copia() de cada clase concreta devuelva su propio tipo aunque en Animal esté declarada como Animal copia(). 
Así, Pato.copia() devuelve un Pato y quien trabaja con la clase concreta obtiene el tipo exacto sin casting. Quien trabaja con 
Animal sigue usando el método de forma polimórfica, como hace ParqueFauna.duplicar(), que llama a original.copia() sin saber de qué 
especie es. Además, la copia es un objeto independiente: al modificarla no se altera el original.

**6. ¿Por qué usar instanceof antes de un casting?**

Porque convertir un objeto a un tipo que no es lanza una ClassCastException. En ParqueFauna, antes de hacer ((Volador) 
a).volar(), se comprueba con a instanceof Volador que el animal realmente implemente esa interfaz. Si no la implementa, 
el programa muestra el mensaje "Capacidad no soportada" (por ejemplo, un Elefante que intenta volar) en lugar de fallar. 
Lo mismo ocurre al clasificar los animales en las listas por capacidad.

**7. ¿Qué ventajas ofrece HashMap frente a ArrayList al buscar por ID?**

HashMap<Integer, Animal> encuentra un animal directamente por su clave, en tiempo prácticamente constante, con métodos 
como get() y containsKey(). En un ArrayList habría que recorrer los animales uno por uno hasta dar con el ID, y esto 
se vuelve más lento mientras más animales haya. En el proyecto, el mapa se usa en buscarPorId() y en existeId(), que rechaza
los IDs repetidos al registrar. El ArrayList se conserva para mantener el orden de registro y recorrer todos los animales, como 
al mostrarlos o al calcular las estadísticas.

**8. ¿Cómo incorporar una nueva especie sin modificar las clases existentes?**

Se crea una clase nueva que extienda la abstracta que corresponda (por ejemplo, Ave o Mamifero), 
implemente las interfaces de sus capacidades y sobrescriba emitirSonido() y copia() con retorno covariante. 
ParqueFauna no necesita cambios, porque trabaja con Animal y con las interfaces. La nueva especie se clasifica automáticamente 
con instanceof en las listas de capacidades y en las estadísticas por tipo, ya que obtenerTipoAnimal() lo 
hereda de su clase intermedia. Solo si se quiere registrar la nueva especie desde el teclado hay que agregar una opción 
en la lista de especies del menú de Main. Ninguna clase del modelo ni del servicio se modifica.

Una diferencia con tu versión anterior: en el repo de Sebastián el constructor de cada especie recibe seis parámetros, 
y el atributo propio (por ejemplo, envergaduraAlas) lo fija la propia clase. Mi respuesta 1 menciona ese atributo propio 
por categoría, lo que sigue siendo correcto.

---

## 13. Aportes de cada integrante

El trabajo se realizó en pareja y cada integrante realizó sus propios commits en el repositorio.

| Integrante | Aportes |
|---|---|
| **Melva Patricia Suarez C.** | Estructura README completo. Clases abstractas intermedias completas: `Mamifero`, `Ave`, `Reptil`, `Pez` e `Invertebrado`. Clases concretas del paquete `modelo`: Águila, Avestruz, Cisne, Cocodrilo, Delfín, Elefante, Flamenco, Foca, Ganso, Guepardo, Hipopótamo, Jaguar, Koala, Lagarto, Lobo y Loro. Carpeta `documentacion` completa: `matriz_capacidades.csv` completo y `pruebas.md` con los parámetros de cada caso. Diagrama UML. |
| **Sebastián Tobar** | Estructura del proyecto (paquetes e interfaces de `contratos`), clase abstracta principal `Animal`, clase `ParqueFauna` del paquete `servicios` y una parte de `Main`. Resto de clases concretas: Mono, Murciélago, Nutria, Orca, Pato, Pelícano, Perro, Pingüino, Pulpo, Tiburón y Tortuga terrestre. Capturas de la ejecución de las 16 pruebas. |

> Las preguntas señaladas en la actividad se contestaron conjuntamente con los resultados obtenidos de forma equitativa.   
> El historial de commits del repositorio permite verificar los cambios y aportes de cada integrante: [https://github.com/Sebastian4420/parqueFaunaDeber](https://github.com/Sebastian4420/parqueFaunaDeber).

## 14. Conclusiones
Aquí tienes la sección de conclusiones reescrita con un tono mucho más natural y directo, iniciando con la frase que solicitaste y enfocándose en los resultados prácticos de la actividad:

---

## 14. Conclusiones

En el proyecto de la siguiente actividad se pudo comprobar que organizar bien el código desde el principio hace que todo el sistema 
funcione de manera mucho más sencilla. Al separar las habilidades en seis interfaces, logramos crear animales muy distintos sin llenar
el código de métodos vacíos. Esto fue clave para que el sistema clasificara a los animales de forma automática (usando `instanceof` y 
casting) de manera limpia y sin errores. Además, usar herencia en varios 
niveles nos ahorró muchísimo trabajo, ya que evitó que tuviéramos que repetir atributos y validaciones en cada una de las 27 especies.

Por otro lado, juntar `ArrayList` y `HashMap` fue una gran decisión para manejar la información. 
Las listas nos ayudaron a mostrar los datos de forma ordenada en la consola, mientras que el `HashMap` 
hizo que buscar un animal por su ID fuera casi instantáneo. Para que esto funcionara bien, lo más importante 
fue aprender a mantener las colecciones sincronizadas cada vez que se registraba, eliminaba o duplicaba un animal.
Con las validaciones que implementamos tanto en los setters como en la 
lógica de `ParqueFauna` dieron como resultado un menú muy sólido. Ahora el 
sistema verifica cualquier dato incorrecto que ingrese el usuario,
mostrando el error en pantalla sin que el programa se cierre de golpe.

---

> ***Autores:***  
> *Sebastián Tobar*  
> *Melva Suarez*   
> ***Link del repositorio:** [Parque Fauna](https://github.com/Sebastian4420/parqueFaunaDeber)*

> El proyecto académico fue desarrollado con fines educativos como actividad de implementación de
> encapsulamiento, constructores, sobrecarga, sobrescritura, herencia simple y multinivel, clases abstractas,
> retorno covariante, interfaces múltiples, polimorfismo, casting, `instanceof`, `ArrayList`, `HashMap` y paquetes.