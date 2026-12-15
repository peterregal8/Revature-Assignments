// Lab 5
console.log("Lab 5");
interface Vehicle {
    id?: number;
    brand?: string;
    model?: string;
}

type RequiredVehicle = Required<Vehicle>;

type ReadOnlyVehicle = Readonly<RequiredVehicle>;

const lockedVehicle : ReadOnlyVehicle = {id: 101, brand: "Toyota", model: "Innova"};

console.log(`Vehicle ID: ${lockedVehicle.id}`);
console.log(`Vehicle Brand: ${lockedVehicle.brand}`);
console.log(`Vehicle Model: ${lockedVehicle.model}`);
// lockedVehicle.brand = "Innova2";