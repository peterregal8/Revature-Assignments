const stock = {
    pen: 10,
    book: 3,
    bag: 0
}

function checkStock(item, qty) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            if (stock[item] >= qty) {
                resolve(`${qty} ${item}(s) available`);
            } else {
                reject(new Error(`Out of stock: ${item}`));
            }
        }, 1000);
    })
}


// Checking stock... gets printed first
// The stock checks run asynchronously, and results are printed
// in the same order that the promises were started
// Stock check complete always prints no matter if the promise was resolved or rejected

console.log("Checking stock...");
checkStock("pen", 5)
    .then(result => console.log(result))
    .catch(error => console.log(error.message))
    .finally(() => console.log("Stock check complete"));

checkStock("book", 5)
    .then(result => console.log(result))
    .catch(error => console.log(error.message))
    .finally(() => console.log("Stock check complete"));

checkStock("bag", 5)
    .then(result => console.log(result))
    .catch(error => console.log(error.message))
    .finally(() => console.log("Stock check complete"));