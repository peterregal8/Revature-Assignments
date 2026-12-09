// Using for loop for factorial
function factorial(n) {
    let count = 1;
    for (i = 1; i <= n; i++) {
        count *= i;
    }
    return count;
}

console.log(`Factorial of 5: ${factorial(5)}`);