// Lab 2
console.log("Lab 2");
interface Product {
    id: number;
    name: string;
    price: number;
    category: string;
}

type ProductKeys = keyof Product;

function displayProductProperty(key: keyof Product): void {
    console.log(`Product Property: ${key}`);
    console.log(`Value: ${p1[key]}`);
}

const p1 : Product = {id: 100, name: "Laptop", price: 55000, category: "Electronics"};
displayProductProperty("id");
console.log();
displayProductProperty("name");
// Argument of type '"hi"' is not assignable to parameter of type 'keyof Product'.
// displayProductProperty("hi");