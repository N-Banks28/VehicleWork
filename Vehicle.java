import tester.*;

interface IVehicle {
	// computes the total revenue of this Vehicle
	double totalRevenue();

	// computes the cost of fully fueling this Vehicle
	double fuelCost();

	// computes the per-passenger profit of this Vehicle
	double perPassengerProfit();

	// produce a String that shows the name and passenger capacity of this Vehicle
	String format();

	boolean sameVehicle(IVehicle that);

}

abstract class AVehicle implements IVehicle {
	String name;
	int passengerCapacity;
	double fare; // per passenger fare
	int fuelCapacity; // gallons of fuel

	AVehicle(String name, int passengerCapacity, double fare, int fuelCapacity) {
		this.name = name;
		this.passengerCapacity = passengerCapacity;
		this.fare = fare;
		this.fuelCapacity = fuelCapacity;
	}

	// computes the total revenue of operating this Vehicle
	public double totalRevenue() {
		return this.passengerCapacity * this.fare;
	}

	// computes the cost of fully fueling this Vehicle
	public double fuelCost() {
		return this.fuelCapacity * 2.55;
	}

	// computes the per-passenger profit of this Vehicle
	public double perPassengerProfit() {
		return (this.totalRevenue() - this.fuelCost())/this.passengerCapacity;
	}

	// produce a String that shows the name and passenger capacity of this Vehicle
	public String format() {
		return this.name + ", " + this.passengerCapacity + ".";
	}

	public abstract boolean sameVehicle(IVehicle that);
}
class Airplane extends AVehicle {
// gallons of fuel (kerosene @ 1.94/gallon)
	String code; // ICAO type designator
	boolean isWideBody; // twin-aisle aircraft

	Airplane(String name, int passengerCapacity, double fare, int fuelCapacity, String code,
					 boolean isWideBody) {
	super(name, passengerCapacity, fare, fuelCapacity);
		this.code = code;
		this.isWideBody = isWideBody;
	}

	// computes the cost of fully fueling this Airplane
	public double fuelCost() {
		return super.fuelCapacity * 1.94;
	}

	// is this Airplane the same as that IVehicle?
	public boolean sameVehicle(IVehicle that) {
		if (that instanceof Airplane) {
			Airplane other = (Airplane) that;
			return super.name.equals(other.name) && super.passengerCapacity == other.passengerCapacity
					&& super.fare == other.fare && super.fuelCapacity == other.fuelCapacity
					&& this.code.equals(other.code) && this.isWideBody == other.isWideBody;
		}
		return false;
	}

}


class Train extends AVehicle {
	int numberOfCars; // cars per trainset
	int gauge; // track gauge in millimeters

	Train(String name, int passengerCapacity, double fare, int fuelCapacity, int numberOfCars,
				int gauge) {
		super(name, passengerCapacity, fare, fuelCapacity);
		this.numberOfCars = numberOfCars;
		this.gauge = gauge;
	}

	// is this Train the same as that IVehicle?
	public boolean sameVehicle(IVehicle that) {
		if (that instanceof Train) {
			Train other = (Train) that;
			return super.name.equals(other.name) && super.passengerCapacity == other.passengerCapacity
					&& super.fare == other.fare && super.fuelCapacity == other.fuelCapacity
					&& this.numberOfCars == other.numberOfCars && this.gauge == other.gauge;
		}
		return false;
	}
}

class Bus extends AVehicle {
	int length; // length in feet

	Bus(String name, int passengerCapacity, double fare, int fuelCapacity, int length) {
		super(name, passengerCapacity, fare, fuelCapacity);
		this.length = length;
	}

	// is this Bus the same as that IVehicle?
	public boolean sameVehicle(IVehicle that) {
		if (that instanceof Bus) {
			Bus other = (Bus) that;
			return super.name.equals(other.name) && super.passengerCapacity == other.passengerCapacity
					&& super.fare == other.fare && super.fuelCapacity == other.fuelCapacity
					&& this.length == other.length;
		}
		return false;
	}
}


class ExamplesVehicle {
	IVehicle dreamliner = new Airplane("Boeing 787", 242, 835.0, 33340, "B788", false);
	IVehicle a330neo = new Airplane("Airbus A330neo", 465, 400.0, 139090, "A339", true);
	IVehicle commuterRail = new Train("MPI HSP46", 500, 11.50, 2000, 6, 1435);
	IVehicle emu = new Train("Arrow III Electric Multiple Unit", 476, 10.95, 0, 4, 1435);
	IVehicle silverLine = new Bus("Neoplan AN460LF", 77, 1.70, 100, 60);
	IVehicle xd40 = new Bus("New Flyer Xcelsior XD40", 83, 1.90, 100, 41);

	// testing total revenue method
	boolean testTotalRevenue(Tester t) {
		return t.checkInexact(this.dreamliner.totalRevenue(), 242 * 835.0, .0001)
			&& t.checkInexact(this.a330neo.totalRevenue(), 465 * 400.0, .0001)
			&& t.checkInexact(this.commuterRail.totalRevenue(), 500 * 11.5, .0001)
			&& t.checkInexact(this.emu.totalRevenue(), 476 * 10.95, .0001)
			&& t.checkInexact(this.silverLine.totalRevenue(), 77 * 1.7, 0.001)
			&& t.checkInexact(this.xd40.totalRevenue(), 83 * 1.9, 0.001);
	}

	boolean testFuelCost(Tester t) {
		return t.checkInexact(this.dreamliner.fuelCost(), 33340 * 1.94, .0001)
			&& t.checkInexact(this.a330neo.fuelCost(), 139090 * 1.94, .0001)
			&& t.checkInexact(this.commuterRail.fuelCost(), 2000 * 2.55, .0001)
			&& t.checkInexact(this.emu.fuelCost(), 0 * 2.55, .0001)
			&& t.checkInexact(this.silverLine.fuelCost(), 100 * 2.55, .0001)
			&& t.checkInexact(this.xd40.fuelCost(), 100 * 2.55, .0001);
	}

	boolean testPerPassengerProfit(Tester t) {
		return t.checkInexact(this.dreamliner.perPassengerProfit(), (242 * 835.0 - 33340 * 1.94) / 242, .0001)
			&& t.checkInexact(this.a330neo.perPassengerProfit(), (465 * 400.0 - 139090 * 1.94) / 465, .0001)
			&& t.checkInexact(this.commuterRail.perPassengerProfit(), (500 * 11.5 - 2000 * 2.55) / 500, .0001)
			&& t.checkInexact(this.emu.perPassengerProfit(), (476 * 10.95 - 0 * 2.55) / 476, .0001)
			&& t.checkInexact(this.silverLine.perPassengerProfit(), (77 * 1.7 - 100 * 2.55) / 77, .0001)
			&& t.checkInexact(this.xd40.perPassengerProfit(), (83 * 1.9 - 100 * 2.55) / 83, .0001);
	}

	boolean testFormat(Tester t) {
		return t.checkExpect(this.dreamliner.format(), "Boeing 787, 242.")
			&& t.checkExpect(this.a330neo.format(), "Airbus A330neo, 465.")
			&& t.checkExpect(this.commuterRail.format(), "MPI HSP46, 500.")
			&& t.checkExpect(this.emu.format(), "Arrow III Electric Multiple Unit, 476.")
			&& t.checkExpect(this.silverLine.format(), "Neoplan AN460LF, 77.")
			&& t.checkExpect(this.xd40.format(), "New Flyer Xcelsior XD40, 83.");
	}

	boolean testSameVehicle(Tester t) {
		return t.checkExpect(this.dreamliner.sameVehicle(this.a330neo), false)
			&& t.checkExpect(this.commuterRail.sameVehicle(this.emu), false)
			&& t.checkExpect(this.silverLine.sameVehicle(this.xd40), false)
			&& t.checkExpect(this.dreamliner.sameVehicle(this.dreamliner), true)
			&& t.checkExpect(this.xd40.sameVehicle(this.xd40), true)
			&& t.checkExpect(this.silverLine.sameVehicle(this.silverLine), true);
	}
}