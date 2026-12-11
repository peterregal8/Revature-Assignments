function isValidJson(text) {
    try {
        JSON.parse(text);
        return true;
    } catch (error) {
        console.log(`Error: ${error}`);
        return false;
    }
}

console.log(`Input 1: ${isValidJson('{"name": "Asha", "age": 25}')}`);

// Uses single quotes around key and value instead of double quotes
console.log(`Input 2: ${isValidJson("{'name': 'Asha'}")}`);

// Has an extra comma at the end with no following key value pair
console.log(`Input 3: ${isValidJson('{"name": "Asha", "age": 25,}')}`);

console.log(`Input 4: ${isValidJson('[1, 2, 3]')}`);

// Doesn't have double quotes around the key
console.log(`Input 5: ${isValidJson('{name: "Asha"}')}`);
