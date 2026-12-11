const orderJSON = `
{
    "orderId": 1042,
    "status": "PLACED",
    "customer": 
        {
            "name": "Ravi", 
            "city": "Pune"
        },
    "items": [
        {"item": "Pen", "price": 20, "qty": 5},
        {"item": "Book", "price": 350, "qty": 2},
        {"item": "Bag", "price": 900, "qty": 1}
    ]
}`;

const order = JSON.parse(orderJSON);
console.log(`Customer name: ${order.customer.name}, City: ${order.customer.city}`);
console.log(order.items.map(o => `${o.item} x 5 = ${o.price * 5}`));
console.log("Total: ", order.items.reduce((sum, o) => sum += (o.price * o.qty), 0));
console.log("Updated order: ", JSON.stringify(order, null, 2));


