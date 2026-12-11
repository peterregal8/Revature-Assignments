function login(username) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            if (username.length > 0) {
                resolve({ id: 1, name: username});
            } else {
                reject(new Error("Username is empty"));
            }
        }, 500);
    })
}

function getCart(user) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            const cart = [
                {"item": "Pen", "price": 20, "qty": 5},
                {"item": "Book", "price": 350, "qty": 2}
            ];
            resolve(cart);
        }, 500);
    })
}

function placeOrder(cart) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            const numItems = cart.length;
            const price = cart.reduce((sum, i) => sum += (i.price * i.qty), 0);
            resolve(`Number of items: ${numItems}, Total: ${price}`);
        }, 500);
    })
}

login("Peter")
    .then(getCart)
    .then(placeOrder)
    .then(console.log)
    .catch(console.error);

// The later steps are skipped because the console error is caught from the login step
login("")
    .then(getCart)
    .then(placeOrder)
    .then(console.log)
    .catch(console.error);