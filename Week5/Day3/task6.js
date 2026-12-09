function reverseString(string) {
    // Splits the string into an array of characters, flips their order, and concatenates them again
    return string.split("").reverse().join("");
}

console.log(`Reverse of olleh is: ${reverseString("olleh")}`);