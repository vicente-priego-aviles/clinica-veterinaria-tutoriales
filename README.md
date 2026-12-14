# Clínica veterinaria

![Arquitectura hexagonal de la clínica: la API REST, la persistencia y el laboratorio dependen de la aplicación y del dominio](docs/arquitectura.png)

Proyecto de prácticas de los tutoriales de Java (ArchUnit, jMolecules, Lombok, MapStruct, Instancio…). Es una aplicación pequeña a propósito: mascotas con su propietario, visitas con un veterinario y analíticas que se piden a un laboratorio externo simulado. Los datos se guardan en memoria.

## Por dónde empezar a leer

1. [Visita](src/main/java/dev/javacadabra/clinica/dominio/modelo/Visita.java): las reglas de negocio, como no programar una visita en el pasado ni cancelar una que ya ha empezado.
2. [Mascota](src/main/java/dev/javacadabra/clinica/dominio/modelo/Mascota.java): el otro agregado, con su builder a mano.
3. [VisitaServicio](src/main/java/dev/javacadabra/clinica/aplicacion/servicio/VisitaServicio.java): los casos de uso de las visitas.
4. [VisitaController](src/main/java/dev/javacadabra/clinica/infraestructura/adaptador/entrada/rest/VisitaController.java): la entrada por la API.
5. [LaboratorioSimulado](src/main/java/dev/javacadabra/clinica/infraestructura/adaptador/salida/laboratorio/LaboratorioSimulado.java): el laboratorio que falla una de cada tres veces.
6. [ClinicaApplicationTests](src/test/java/dev/javacadabra/clinica/ClinicaApplicationTests.java): el recorrido completo, en un test.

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

## Licencia

[MIT](LICENSE).
