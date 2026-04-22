# 🚌 Bus System - Java OOP Project

A Java-based Bus Management System demonstrating Object-Oriented Programming principles including inheritance, interfaces, abstraction, polymorphism, and the Factory design pattern.

---

## 📁 Project Structure

```
bus-system/
├── Dockerfile              # Docker configuration
├── bus-system.jar          # Pre-built JAR file
├── MANIFEST.MF             # JAR manifest
├── README.md               # This file
└── src/
    └── corestructure/
        ├── Main.java           # Entry point - interactive menu
        ├── Vehicle.java        # Abstract base class
        ├── BusManager.java     # Core bus class (extends Vehicle)
        ├── BusFactory.java     # Factory pattern implementation
        ├── Bookable.java       # Interface for booking
        ├── Trackable.java      # Interface for tracking
        ├── CityBus.java        # City bus type
        ├── ElectricBus.java    # Electric bus type
        ├── ExpressBus.java     # Express bus type
        ├── LuxuryBus.java      # Luxury bus type
        ├── SchoolBus.java      # School bus type
        ├── TouristBus.java     # Tourist bus type
        ├── Passenger.java      # Passenger model
        ├── Ticket.java         # Ticket model
        ├── Booking.java        # Booking model
        └── Payment.java        # Payment processing
```

---

## 🧱 OOP Concepts Used

| Concept | Where Used |
|---|---|
| **Abstraction** | `Vehicle` abstract class with abstract methods |
| **Inheritance** | `BusManager → Vehicle`, all bus types → `BusManager` |
| **Interfaces** | `Bookable`, `Trackable` implemented by `BusManager` |
| **Polymorphism** | Factory returns `BusManager` reference, all bus types override methods |
| **Encapsulation** | All fields private with getters/setters |
| **Factory Pattern** | `BusFactory.createBus(type)` creates bus objects |

---

## 🚀 How to Run

### Option 1: Run with Docker (Recommended)

```bash
# Build the Docker image
docker build -t bus-system .

# Run the application
docker run -it bus-system
```

### Option 2: Run the JAR directly (requires Java 25+)

```bash
java -jar bus-system.jar
```

### Option 3: Compile and run from source (requires JDK 25+)

```bash
mkdir -p out
find src -name "*.java" | xargs javac -d out/
cd out
java corestructure.Main
```

---

## 📋 Application Menu

```
=================================
   WELCOME TO BUS SYSTEM
=================================

1. Create Bus
2. Book Ticket
3. View bus info
4. Make Payment
5. View Tickets
6. Track Bus
7. Exit
```

### Bus Types Available
- `city` — City Bus with WiFi
- `electric` — Electric Bus with battery info
- `express` — Express Bus with max speed
- `luxury` — Luxury Bus with AC
- `school` — School Bus with school name
- `tourist` — Tourist Bus with guide availability

---

## 🐳 Docker Details

The Dockerfile uses a **multi-stage build**:
1. **Builder stage**: Compiles all `.java` source files using JDK 25
2. **Runtime stage**: Runs the compiled JAR using a slim JRE image

This keeps the final image small and clean.

---

## 👨‍💻 Technologies

- **Language**: Java
- **JDK**: OpenJDK 25
- **Container**: Docker
- **IDE**: IntelliJ IDEA
