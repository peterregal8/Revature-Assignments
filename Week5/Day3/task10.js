"use strict";

class Employee {

    constructor(name, id, salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    displayDetails() {
        console.log(`Name: ${this.name}`);
        console.log(`Id: ${this.id}`);
        console.log(`Salary: ${this.salary}`);
    }
}

class PermanentEmployee extends Employee {

    constructor(name, id, salary, bonus) {
        super(name, id, salary);
        this.bonus = bonus;
    }
    // Overriding displayDetails method
    displayDetails() {
        super.displayDetails();
        console.log(`Bonus: ${this.bonus}`);
    }
}

let employee = new Employee("Peter", 100, 50000);
let permEmployee = new PermanentEmployee("Peter2", 101, 60000, 1000);
employee.displayDetails();
permEmployee.displayDetails();