# 🌷 Java POO Garden

Una pequeña **tienda de plantas** de consola escrita en Java, hecha como ejercicio de **Programación Orientada a Objetos (POO)**. Compras plantas y macetas, riegas tus plantas, les asignas maceta y completas la info de las que vienen incompletas. También hay un panel de administrador para gestionar el stock.

## ✨ Qué se puede hacer

**Como cliente:**
- Comprar plantas y macetas (cada una con su precio y stock).
- Buscar una planta por nombre.
- Ver tu inventario de plantas y de macetas.
- Ver las macetas libres y asignar una maceta a una planta (una maceta por planta).
- Regar tus plantas (crecen, se ahogan o se secan según el cuidado).
- Completar el perfil de las plantas que vienen sin datos (nombre científico, luz, etc.).
- Ver un resumen de tu inventario.

**Como administrador:**
- Ver el stock de plantas y macetas.
- Ajustar manualmente la cantidad o reabastecer.

## 🧩 Conceptos de POO que se practican

- **Herencia y clases abstractas:** `Plant` es abstracta y cada especie (`Lavender`, `Cactus`, `Orchid`...) la extiende.
- **Polimorfismo:** cada planta define su propio `growPlant()` y se clona con `newInstance()` (patrón *Prototype*).
- **Encapsulamiento:** getters/setters y validaciones (p. ej. no regar más de una vez al día).
- **Identidad de objetos:** plantas y macetas tienen `id` propio para distinguir unidades individuales.
- **Colecciones:** uso de `List`, `Map` y `Dictionary` para inventarios e historial de riego.

## 📁 Estructura

```
src/
├── Main.java          # Menú de navegación (cliente / admin)
├── User.java          # El jugador: puntos, inventarios y acciones
├── Plant.java         # Clase abstracta Plant + las 11 especies
├── Pot.java           # Las macetas
├── WateringData.java  # Historial de riego de cada planta
├── ShopCatalog.java   # Catálogo de la tienda (plantas y macetas)
├── WeekOfCurYear.java # Utilidad de semanas del año
└── getYear.java       # Utilidad de fecha
```

## ▶️ Cómo ejecutarlo

Desde la carpeta `src/`:

```bash
javac -encoding UTF-8 -d out *.java
java -cp out Main
```

O simplemente abre el proyecto en IntelliJ IDEA y ejecuta `Main`.

## 📝 Notas

- Es un proyecto de aprendizaje, pensado para practicar POO en Java.
- No hay persistencia: los usuarios y compras existen solo mientras el programa está abierto.
