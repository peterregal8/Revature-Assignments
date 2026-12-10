function addition(a, b) {
    return a + b;
}

function subtraction(a, b) {
    return a - b;
}

function multiplication(a, b) {
    return a * b;
}

function division(a, b) {
    return a / b;
}

function calculator(a, b, callback) {
    return callback(a, b);
}

let a = 8;
let b = 5;
console.log(`${a} + ${b} = ${calculator(a, b, addition)}`);
console.log(`${a} - ${b} = ${calculator(a, b, subtraction)}`);
console.log(`${a} * ${b} = ${calculator(a, b, multiplication)}`);
console.log(`${a} / ${b} = ${calculator(a, b, division)}`);