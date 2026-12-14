export{};

//Task 1
class Book {
    title : string = "";
    author : string = "";

    constructor(title : string, author : string) {
        this.title = title;
        this.author = author;
    }

    getInfo() : string {
        return `${this.title} by ${this.author}`;
    }
}

let b1 = new Book("TypeScript Basics", "Asha");
console.log("1.", b1.getInfo());

// Task 2
class LibraryMember {
    readonly memberId : string = "";
    private borrowedCount : number = 0;

    constructor(memberId : string) {
        this.memberId = memberId;
    }

    borrow() : void {
        if (this.borrowedCount > 2) console.log("2. Limit reached: you can borrow only 3 books");
        else this.borrowedCount++;
    }

    getBorrowedCount() : number {
        return this.borrowedCount;
    }
}

let lm1 = new LibraryMember("M-101");
lm1.borrow();
lm1.borrow();
lm1.borrow();
lm1.borrow();
// lm1.borrowedCount Property 'borrowedCount' is private and only accessible within class 'LibraryMember'.
// lm1.memberId = "hi"; Cannot assign to 'memberId' because it is a read-only property.
console.log(`2. M-101 has borrowed ${lm1.getBorrowedCount()}`);

// Task 3
class Laptop {
    constructor(public brand : string, private price : number) {
        this.brand = brand;
        this.price = price;
    }

    priceAfterDiscount(percent : number) : number {
        return this.price - (this.price * (percent / 100));
    }
}

let dell = new Laptop("Dell", 50000);
console.log(`3. ${dell.brand} after 10% discount: ${dell.priceAfterDiscount(10)}`);

// Task 4
class Result {
    private _score : number = 0;

    set score(value: number) {
        if (value < 0 || value > 100) console.log("4. Invalid score: ", value);
        else this._score = value;
    }

    get grade(): string {
        if (this._score >= 90) return "4. Grade: A";
        else if (this._score >= 75) return "4. Grade: B";
        else if (this._score >= 50) return "4. Grade: C";
        else return "F";
    }
}

let result = new Result();
result.score = 120;
result.score = 82;
console.log(result.grade);

// Task 5
class IdGenerator {
    static nextId : number = 1;

    static generate(): string {
        return `EMP-${IdGenerator.nextId++}`;
    }
}

console.log("5.", IdGenerator.generate(), IdGenerator.generate(), IdGenerator.generate());

// Task 6
class Employee {
    name : string = "";
    salary : number = 0;

    constructor(name : string, salary : number) {
        this.name = name;
        this.salary = salary;
    }

    describe() : string {
        return `${this.name} earns \$${this.salary}`;
    }
}

class Manager extends Employee {
    teamSize : number = 0;

    constructor(name : string, salary : number, teamSize : number) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    describe() : string {
        return super.describe() + ` and manages ${this.teamSize} people`;
    }
}

let e1 = new Employee("Ravi", 40000);
let m1 = new Manager("Meera", 90000, 5);
console.log(`6. ${e1.describe()}`);
console.log(`6. ${m1.describe()}`);

// Task 7
abstract class Vehicle {
    name : string = "";

    constructor(name : string) {
        this.name = name;
    }

    abstract wheels() : number;
    info() : string {
        return `${this.name} has ${this.wheels()} wheels`;
    }
}

class Car extends Vehicle {

    constructor(name : string) {
        super(name);
    }
    wheels() {
        return 4;
    }
}

class Bike extends Vehicle {
    constructor(name : string) {
        super(name);
    }
    wheels() {
        return 2;
    }
}
let vehicles : Vehicle[] = [new Car("Swift"), new Bike("Pulsar")];
vehicles.forEach(v => console.log(`7. ${v.info()}`));
// Cannot create an instance of an abstract class.
// new Vehicle("test");

// Task 8
interface Payable {
    pay(amount : number) : string;
}

class UpiPayment implements Payable {
    upiId : string = "";

    constructor(upiId : string) {
        this.upiId = upiId;
    }

    pay(amount: number) : string {
        return `8. Paid \$${amount} using UPI (${this.upiId})`;
    }
}

class CardPayment implements Payable {
    cardNumber : number = 0;

    constructor(cardNumber : number) {
        this.cardNumber = cardNumber;
    }

    pay(amount: number) : string {
        return `8. Paid \$${amount} using card ending ${this.cardNumber.toString().slice(-4)}`;
    }
}

let payments : Payable[] = [new UpiPayment("asha@okbank"), new CardPayment(4445-4321)];
payments.forEach(p => console.log(p.pay(500)));

// An abstract class can have non-abstract methods, while an interface is only a promise
// that a class has to implement everything the interface lists.

// A class can only extend one abstract class, but can implement more than one interface.

