# 📦 Empresa de Paquetería — Proyecto Final Estructuras de Datos I

Sistema en **Java Swing (NetBeans)** donde todas las estructuras de datos se construyen desde cero con **nodos dinámicos propios y genéricos** (`<T>`), sin `java.util.*` ni base de datos.

## Integrantes
- Mario Osuna

## Cómo ejecutarlo
1. Abrir la carpeta en NetBeans (*File → Open Project*), es un proyecto Maven.
2. Dar **Run Project** (clase principal: `paqueteria.Main`).
3. En cada formulario el botón **"Siguiente ejemplo >>"** llena los campos con datos precargados para registrar rápido (después presionar *Insertar*).

## Estructuras genéricas (`paqueteria.estructuras`)
| Clase | Uso |
|---|---|
| `Nodo<T>` | Nodo dinámico genérico |
| `ListaCircularOrdenada<T extends Comparable<T>>` | Empleados (RFC), clientes (CURP), guías (número) y movimientos (fecha). El último nodo apunta a la cabeza. |
| `ColaPrioridad<T>` | Fila de atención en mostrador (P1 Empresa, P2 Frecuente, P3 Público general; FIFO dentro de cada nivel) |
| `PilaAcotada<T>` | Pila de deserción con máximo 10 movimientos (el 11° descarta el más antiguo) |
| `ArbolBST<T>` | Árbol de envíos del cliente con recorridos inorden, preorden y postorden |
| `Grafo<T>` | Grafo dirigido y ponderado de transferencias/reenvíos con BFS (usa `Cola<T>`) y DFS (usa `Pila<T>`) |
| `ListaSimple<T>`, `Cola<T>`, `Pila<T>`, `Criterio<T>` | Auxiliares propios |

## Herencia (`paqueteria.modelo`)
- `Persona` → `Empleado`, `Cliente`
- `GuiaEnvio` → `EnvioEstandar`, `EnvioExpress`
- `MovimientoPaqueteria` → `RecepcionDocumentacion`, `ConsultaRastreo`, `EntregaCobro`, `TransferenciaReenvio`

## Módulos
1. **Empleados y repartidores** – lista circular ordenada por RFC (validación de formato, duplicados, salario no negativo).
2. **Clientes** – lista circular ordenada por CURP (no se elimina si tiene guías activas o turno en mostrador).
3. **Guías de envío** – número de 10 dígitos automático, polimorfismo Estándar/Express, enlace obligatorio cliente (CURP) y empleado (RFC), árbol BST dibujado.
4. **Mostrador** – fila de prioridad, peek, contar, turnos duplicados bloqueados, underflow.
5. **Movimientos logísticos** – lista ordenada por fecha, pila de deserción (pop revierte saldos), grafo dibujado con BFS/DFS.

## Interfaz (NetBeans GUI Builder)
Toda la interfaz está hecha con el diseñador de NetBeans (archivos `.form` en `paqueteria/vista`): `VentanaPrincipal.form` (pestañas) y un formulario por módulo: `PanelEmpleados`, `PanelClientes`, `PanelGuias`, `PanelMostrador` y `PanelMovimientos`. El árbol (`PanelArbol`) y el grafo (`PanelGrafo`) son componentes propios con dibujo vectorial que se colocan dentro de los formularios. Los nombres de los integrantes se muestran en la interfaz y se imprimen en consola al abrir y al cerrar.

## Persistencia (java.io)
Al cerrar se guardan `empleados_paqueteria.txt`, `clientes_paqueteria.txt`, `guias_envio.txt` y `movimientos_paqueteria.txt` en la carpeta `datos/`, y se leen al abrir.
