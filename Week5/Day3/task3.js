// Using if/else statements
function greatest(x, y, z) {
    if (x >= y && x >= z) {
      return x;
    } else if (y >= x && y >= z) {
      return y;
    } else {
      return z;
    }
}

console.log(`Greatest of 7, 8, 9: ${greatest(7, 8, 9)}`);
console.log(`Greatest of 9, 11, 7: ${greatest(9, 11, 7)}`);
console.log(`Greatest of 14, 12, 13: ${greatest(14, 12, 13)}`);