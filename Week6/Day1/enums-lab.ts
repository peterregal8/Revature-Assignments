export{};

enum Direction {
    Up,
    Down,
    Left,
    Right,
}

console.log("1.", Direction.Up, Direction.Down, Direction.Left, Direction.Right);

enum Priority {
    Low = 1,
    Medium,
    High,
}

enum HttpStatus {
    OK = 200,
    NotFound = 404,
    ServerErorr = 500,
}

console.log("2.", Priority.Low, Priority.Medium, Priority.High, "|", HttpStatus.NotFound);

console.log("3.", Direction[2]);
console.log("3. Saved value 3 means", Direction[3]);

function isUrgent(priority: Priority) {
    return priority >= Priority.High;
}

console.log("4.", isUrgent(Priority.Low), isUrgent(Priority.High));
// isUrgent(high); Cannot find name 'high'

enum OrderStatus {
    Pending = "PENDING",
    Shipped = "SHIPPED",
    Delivered = "DELIVERED",
}

let statusVar : OrderStatus = OrderStatus.Pending;
statusVar = OrderStatus.Shipped;
console.log("5.", statusVar);
//statusVar = "SHIPPED"; Type SHIPPED is not assignable to type OrderStatus

function getMessage (s : OrderStatus) : string {
    switch (s) {
        case OrderStatus.Pending: return "Your order is being prepared";
        case OrderStatus.Shipped: return "Your order is on the way";
        case OrderStatus.Delivered: return "Your order has arrived";
    }
}

console.log("6.", getMessage(OrderStatus.Shipped));

console.log("7.", Object.values(OrderStatus));
console.log("7.", Object.keys(Direction));
console.log("7.", Object.keys(Direction).filter(key => isNaN(Number(key))));

function toOrderStatus(input: string): OrderStatus | undefined{
    switch (input) {
        case "PENDING": return OrderStatus.Pending;
        case "SHIPPED": return OrderStatus.Shipped;
        case "DELIVERED": return OrderStatus.Delivered;
        default: return undefined
    }
}

console.log("8.", toOrderStatus("DELIVERED"), toOrderStatus("LOST"));

// Numeric enums are useful when you want to compare enum values directly.
// String enums are useful for API responses when you need to match the exact data.