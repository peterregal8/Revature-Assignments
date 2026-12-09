let myArray = [12, 5, 8, 21, 3];
let sum = myArray.reduce((sum, n) => sum + n, 0); // reducing with sum
let max = myArray.reduce((a, b) => Math.max(a, b)); // reducing with Math.max
let onlyEven = myArray.filter((x) => (x % 2 == 0)); // filtering even elements

console.log(`Sum: ${sum}`);
console.log(`Max: ${max}`);
console.log(`Even numbers: ${onlyEven}`);