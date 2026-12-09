function calcInterest(principal, rate, time) {
    // Applying formula
    return (principal * rate * time) / 100;
}

let principal = 100;
let rate = 0.1;
let time = 2;
let interest = calcInterest(principal, rate, time);
console.log(`Simple interest: ${interest}`);
console.log(`Total amount: ${principal + interest}`);