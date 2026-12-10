function addition(a, b) {
    console.log("addition called");
    return a + b;
}

function subtraction(a, b) {
    console.log("subtraction called");
    return a - b;
}

function multiplication(a, b) {
    console.log("multiplication called");
    return a * b;
}

function division(a, b) {
    console.log("division called");
    return a / b;
}

function calculator(a, b, operations) {
    let result = operations(a, b);
    console.log("result is " + result);
}

calculator(10, 10, addition);
calculator(20, 10, subtraction);
calculator(5, 6, multiplication);
calculator(50, 5, division);