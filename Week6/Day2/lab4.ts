// Lab 4
console.log("Lab 4");
interface Customer {
    id: number; 
    name: string;
    email: string;
    password: string;
}

const customer1 : Customer = {id: 5, name: "john", email: "john.com", password: "123"};

type PickCustomer = Pick<Customer, "name"|"email">;

type OmitCustomer = Omit<Customer, "password">;

const pickCustomer1 : PickCustomer = {name: "john2", email: "john2.com"};

const omitCustomer1 : OmitCustomer = {id: 6, name: "john3", email: "john3.com"};

console.log("Customer Contact Information:");
console.log(`Name: ${pickCustomer1.name}`);
console.log(`Email: ${pickCustomer1.email}`);
console.log();
console.log("Customer Public Information:");
console.log(`ID: ${omitCustomer1.name}`);
console.log(`Name: ${omitCustomer1.name}`);
console.log(`Email: ${omitCustomer1.email}`);