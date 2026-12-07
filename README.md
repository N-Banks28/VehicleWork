# Transit Fleet Cost & Revenue Modeling System

An object-oriented Java system that models passenger transit vehicles—airplanes, trains, and buses—to calculate operating revenue, fuel expenses, and per-passenger profitability.

## Architecture Overview
The project uses an interface and abstract class hierarchy to share common financial logic while allowing vehicle-specific overrides:

* **`IVehicle` (Interface):** Defines the core contract for all transit vehicles (`totalRevenue`, `fuelCost`, `perPassengerProfit`, `format`, and `sameVehicle`).
* **`AVehicle` (Abstract Class):** Implements shared fields (`name`, `passengerCapacity`, `fare`, `fuelCapacity`) and default financial calculations, including a standard fuel rate of **$2.55/gallon**.
* **`Airplane`:** Extends `AVehicle` with aircraft-specific fields (`code`, `isWideBody`) and overrides `fuelCost()` to reflect jet kerosene pricing at **$1.94/gallon**.
* **`Train`:** Extends `AVehicle` with rail-specific attributes (`numberOfCars`, `gauge` in millimeters).
* **`Bus`:** Extends `AVehicle` with vehicle `length` (in feet).

## Financial Calculations
* **Total Revenue:** `passengerCapacity × fare`
* **Fuel Cost:** `fuelCapacity × $2.55` (or `$1.94` for `Airplane` instances)
* **Per-Passenger Profit:** `(totalRevenue - fuelCost) ÷ passengerCapacity`

## Testing (`ExamplesVehicle`)
All models and edge cases—including zero-fuel electric trains (`Arrow III Electric Multiple Unit`) and negative per-passenger profit routes—are validated using the `tester` library (`tester.*`):
* `testTotalRevenue` — Verifies gross revenue across all vehicle types.
* `testFuelCost` — Confirms standard vs. aviation fuel rate overrides and zero-fuel handling.
* `testPerPassengerProfit` — Checks net profit/loss per rider within `0.0001` floating-point tolerance.
* `testFormat` — Validates summary string formatting (`"Name, Capacity."`).
* `testSameVehicle` — Tests structural equality across distinct vehicle subtypes.

## How to Run
1. Ensure Java (JDK 11+) and the `tester.jar` library are included in your project classpath.
2. Compile the source file(s):
   ```bash
   javac -cp tester.jar:. *.java
   ```
3. Run the test suite via the `tester.Main` runner:
   ```bash
   java -cp tester.jar:. tester.Main ExamplesVehicle
   ```
