# Simulación concurrente de un apocalipsis zombi

Simulación multihilo en **Java 21** de un refugio de supervivientes. Miles de humanos y zombis son hilos independientes que compiten por túneles, comida y zonas compartidas. Incluye una interfaz gráfica en **Swing** que muestra el estado en tiempo real y un **cliente remoto por RMI** para consultar estadísticas y pausar o reanudar la simulación.

Es el proyecto final de *Programación Avanzada* (2º curso del Grado en Ingeniería Informática, Universidad de Alcalá, 2025).

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Maven](https://img.shields.io/badge/Build-Maven-blue?logo=apachemaven)
![Swing](https://img.shields.io/badge/GUI-Swing-lightgrey)
![RMI](https://img.shields.io/badge/Distribuido-Java%20RMI-green)

## Capturas

**Interfaz principal**: estado en tiempo real del refugio, los túneles y las áreas inseguras.

![Interfaz principal de la simulación](docs/captura-simulacion.png)

**Cliente remoto (RMI)**: estadísticas en vivo, ranking de zombis y control de pausa y reanudación desde otro proceso.

![Cliente remoto RMI](docs/captura-cliente-remoto.png)

## Qué hace

- Se lanzan **10.000 humanos** de forma escalonada, uno cada 0,5–2 s, y un primer zombi.
- Cada **humano** repite un ciclo mientras siga vivo:
  1. Se prepara en la **zona común**.
  2. Sale del refugio por uno de los **4 túneles**, en grupos de 3.
  3. Busca comida en el **área insegura** correspondiente a ese túnel.
  4. Vuelve por el mismo túnel y deposita la comida en el **comedor**.
  5. Descansa, come y, si un zombi le ha atacado, pasa un tiempo extra recuperándose.
- Cada **zombi** entra en un área insegura aleatoria y ataca a un humano. El humano se defiende con probabilidad 2/3 y en ese caso queda *marcado* y vuelve sin comida. Si no se defiende, muere y **se convierte en un nuevo hilo zombi**.
- La simulación lleva un **ranking de los zombis más letales**.

```mermaid
flowchart LR
    ZC["Zona común"] --> TS["Túnel: salida en grupos de 3"]
    TS --> AI["Área insegura: recolecta comida"]
    AI --> TE["Túnel: entrada con prioridad"]
    TE --> CO["Comedor: deposita comida"]
    CO --> DE["Zona de descanso"]
    DE --> CM["Comedor: come"]
    CM -->|"si fue atacado"| RE["Recuperación"]
    CM --> ZC
    RE --> ZC
```

## Concurrencia

| Recurso | Mecanismo | Qué resuelve |
|---|---|---|
| **Túneles** (`Tunel`) | `ReentrantLock` + 2 `Condition` | Solo cruza un humano a la vez. Los que **entran** al refugio tienen prioridad sobre los que salen, y los que salen solo cruzan cuando se forma un **grupo de 3**. |
| **Comida** (`Comedor`) | `Semaphore` justo (*fair*) | Cada pieza depositada es un permiso, y comer bloquea al hilo hasta que haya comida. |
| **Zonas y áreas** | `BlockingQueue` | Entradas y salidas thread-safe de humanos y zombis. |
| **Pausa global** (`Entorno`) | `ReentrantLock` + `Condition` + `volatile` | Todos los hilos se detienen en puntos seguros y se reanudan a la vez. |
| **Ataques** (`Zombie`) | `synchronized` sobre el humano | El humano atacado queda bloqueado mientras se defiende. |
| **Ranking** | `ConcurrentHashMap.merge` | Contador de muertes por zombi sin carreras. |
| **Log** (`Logs`) | Singleton con métodos `synchronized` | Escritura ordenada en `apocalipsis.txt` desde miles de hilos. |

## Arquitectura

```
src/main/java
├── simulacion/   Lógica de la simulación: Entorno, Humano, Zombie, Tunel, zonas y Logs
├── interfaz/     Interfaces Swing: panel principal (Interfaz) y panel remoto (Remoto)
└── rmi/          Servidor, interfaz remota MonitorRemoto, su implementación y el cliente
```

`Entorno` es el estado compartido: túneles, refugio y zona de riesgo. El panel Swing lo lee periódicamente y el servidor RMI lo expone a través de `MonitorRemoto`. El diagrama de clases completo está en [`docs/diagrama-clases.jpg`](docs/diagrama-clases.jpg).

## Cómo ejecutarlo

Requisitos: **JDK 21** y **Maven 3.8+**.

```bash
git clone https://github.com/marcosruizg05/simulacion-apocalipsis-zombi.git
cd simulacion-apocalipsis-zombi
mvn package
```

**1. Simulación** (abre la interfaz principal y el servidor RMI en el puerto 1099):

```bash
java -jar target/simulacion-apocalipsis-zombi-1.0.0.jar
```

**2. Cliente remoto**, en otra terminal y con la simulación en marcha:

```bash
java -cp target/simulacion-apocalipsis-zombi-1.0.0.jar rmi.ClienteRMI
```

Los eventos de la simulación se guardan en `apocalipsis.txt`, en el directorio desde el que se ejecuta.

## Autores

- **Marcos Ruiz Gómez**: [GitHub](https://github.com/marcosruizg05)
- **Javier Razola**
