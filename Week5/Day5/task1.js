const product = {
    id: 100,
    name: 'Towel',
    price: 50.00,
    inStock: true,
    tags: ['beach', 'outdoors'],
    createdOn: new Date(),
    discount: undefined,

    getLabel() {
        return (`${this.name}: \$${this.price}`);
    }
};

let json = JSON.stringify(product);
let object = JSON.parse(json);
console.log(`JSON string of product: ${json}`);
// getLabel is removed because functions aren't serialized by JSON
// discount is removed because its value is undefined
// createdOn gets serialized into a timestamp
console.log("Object of product:", object);

