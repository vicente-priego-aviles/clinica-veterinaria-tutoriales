# Clínica veterinaria

Proyecto de prácticas de los tutoriales de Java (ArchUnit, jMolecules, Lombok, MapStruct, Instancio…). Es una aplicación pequeña a propósito: mascotas con su propietario, visitas con un veterinario y analíticas que se piden a un laboratorio externo simulado. Los datos se guardan en memoria.

## Arrancar

```bash
./mvnw test              # los tests
./mvnw spring-boot:run   # la aplicación, en http://localhost:8080
```

Necesita Java 25.

## Paquetes

```text
dev.javacadabra.clinica
├── dominio            modelo, repositorio (interfaces) y excepcion; sin Spring
├── aplicacion         servicio, puerto (entrada y salida), dto y mapper
└── infraestructura
    └── adaptador      entrada/rest, salida/persistencia y salida/laboratorio
```

Las dependencias van hacia dentro: infraestructura → aplicación → dominio.

## Ramas

| Rama | Qué es |
|---|---|
| `main` | La base, en Java normal y sin las librerías de los tutoriales. Cada versión lleva su etiqueta: `base-1`, `base-2`… |
| `tutorial/<tema>` | Las prácticas de un tutorial. Sale de una etiqueta de la base y no se fusiona en `main` |

- Cada rama de tutorial empieza con un commit de preparación y, al terminarlo, lleva la etiqueta `<tema>-fin`.
- `tutorial/jmolecules` es la excepción: sale de `archunit-fin`, porque continúa ese trabajo.
- `main` solo cambia si a un tutorial le falta algo en la base. Los tutoriales ya empezados siguen en su etiqueta.

En la base hay código repetitivo a propósito (getters, un builder, constructores y mappers a mano): es lo que sustituyen Lombok y MapStruct.
