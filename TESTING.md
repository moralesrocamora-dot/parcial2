# TESTING - Análisis de Caja Negra

## Parámetros (atributos) analizados
- Nombre
  - Reglas de aceptación: no vacío, al menos dos palabras (nombre y apellido).
- Cargo
  - Reglas de aceptación: debe pertenecer a la lista definida en Cargos.
- Salario
  - Reglas de aceptación: no nulo, no negativo, >= SALARIO_MINIMO_CONVENIO (1000.0).

## Casos válidos
| Caso | Nombre | Cargo | Salario |
|------|--------|-------|---------|
| V1 | "Ana Pérez" | "Director" | 1000.0 |
| V2 | "Luis Gómez" | "Programador" | 2000.5 |
| V3 | "María Ruiz" | "Secretario" | 1500.0 |

## Casos no válidos
| Caso | Nombre | Cargo | Salario | Motivo |
|------|--------|-------|---------|--------|
| N1 | "" | "Director" | 1200.0 | Nombre vacío |
| N2 | "Ana" | "Programador" | 1200.0 | Nombre con una sola palabra |
| N3 | "Pedro Blanco" | "Chef" | 1200.0 | Cargo no permitido |
| N4 | "Lucía López" | "Director" | 900.0 | Salario por debajo de convenio |
| N5 | "Marco Polo" | "Secretario" | -100.0 | Salario negativo |
| N6 | null | "Director" | 1200.0 | Nombre nulo |