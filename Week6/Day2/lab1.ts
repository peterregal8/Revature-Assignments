// Lab 1
console.log("Lab 1");
let student : [number, string, number] = [100, "Peter", 85];

const [id, name1, marks] = student;

console.log(`Student ID: ${id}`);
console.log(`Student Name: ${name1}`);
console.log(`Marks: ${marks}`);
console.log(`Student Name in Uppercase: ${name1.toUpperCase()}`);

// student = ["amit", 101, 85];
// Order matters because that is how the tuple is indexed