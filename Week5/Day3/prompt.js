/*
*
* Prompt: I'm new to JavaScript. 
* Please generate a .js file with descriptive comments and examples to help explain 
* the concepts of callbacks and higher order functions. 
*
*
*/
// ============================================================
// CALLBACKS AND HIGHER-ORDER FUNCTIONS IN JAVASCRIPT
// A beginner-friendly reference with examples you can run.
// ============================================================

// ------------------------------------------------------------
// 1. WHAT IS A CALLBACK?
// ------------------------------------------------------------
// A callback is simply a function that you pass as an argument
// to another function. The receiving function "calls back" your
// function at the right moment — that's where the name comes
// from.

function greet(name) {
    console.log("Hello, " + name + "!");
  }
  
  // Here we pass `greet` (without parentheses — we're passing
  // the function itself, not calling it) to setTimeout.
  // setTimeout will "call it back" after 1000 milliseconds.
  setTimeout(greet, 1000, "Alice");
  // Output (after 1 second): Hello, Alice!
  
  
  // ------------------------------------------------------------
  // 2. WHAT IS A HIGHER-ORDER FUNCTION?
  // ------------------------------------------------------------
  // A higher-order function is any function that does at least
  // one of these things:
  //   a) Takes another function as an argument  (like setTimeout above)
  //   b) Returns a function as its result
  //
  // Higher-order functions and callbacks go hand-in-hand:
  //   - The function you PASS IN is the callback.
  //   - The function that RECEIVES it is the higher-order function.
  
  
  // ------------------------------------------------------------
  // 3. WRITING YOUR OWN HIGHER-ORDER FUNCTION
  // ------------------------------------------------------------
  
  // `repeat` is a higher-order function — it accepts a callback
  // called `action` and calls it `times` number of times.
  function repeat(times, action) {
    for (let i = 0; i < times; i++) {
      action(i); // call the callback, passing the current index
    }
  }
  
  // We can pass a named function...
  function logNumber(n) {
    console.log("Iteration: " + n);
  }
  repeat(3, logNumber);
  // Output:
  //   Iteration: 0
  //   Iteration: 1
  //   Iteration: 2
  
  // ...or an anonymous (inline) function:
  repeat(3, function (n) {
    console.log("Square of " + n + " is " + n * n);
  });
  // Output:
  //   Square of 0 is 0
  //   Square of 1 is 1
  //   Square of 2 is 4
  
  // ...or the shorter arrow-function syntax (ES6+):
  repeat(3, (n) => {
    console.log("Double of " + n + " is " + n * 2);
  });
  // Output:
  //   Double of 0 is 0
  //   Double of 1 is 2
  //   Double of 2 is 4
  
  
  // ------------------------------------------------------------
  // 4. RETURNING A FUNCTION (THE OTHER KIND OF HIGHER-ORDER)
  // ------------------------------------------------------------
  
  // `createMultiplier` returns a brand-new function each time
  // you call it. The returned function "remembers" the multiplier
  // value — this is called a closure.
  function createMultiplier(multiplier) {
    return function (number) {
      return number * multiplier;
    };
  }
  
  const double = createMultiplier(2);
  const triple = createMultiplier(3);
  
  console.log(double(5));  // 10
  console.log(triple(5));  // 15
  
  
  // ------------------------------------------------------------
  // 5. BUILT-IN HIGHER-ORDER ARRAY METHODS
  // ------------------------------------------------------------
  // JavaScript arrays come with several higher-order methods.
  // Each one accepts a callback that runs once per element.
  
  const numbers = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];
  
  // --- forEach ---
  // Runs the callback for each element. Returns nothing.
  // Use it when you want a side effect (like printing).
  console.log("--- forEach ---");
  numbers.forEach(function (num) {
    console.log(num);
  });
  
  // --- map ---
  // Runs the callback for each element and collects the return
  // values into a NEW array. The original array is unchanged.
  console.log("--- map ---");
  const doubled = numbers.map(function (num) {
    return num * 2;
  });
  console.log(doubled); // [2, 4, 6, 8, 10, 12, 14, 16, 18, 20]
  
  // --- filter ---
  // Runs the callback for each element. If the callback returns
  // true, the element is kept; otherwise it's left out.
  console.log("--- filter ---");
  const evens = numbers.filter(function (num) {
    return num % 2 === 0;
  });
  console.log(evens); // [2, 4, 6, 8, 10]
  
  // --- reduce ---
  // Boils the whole array down to a single value. The callback
  // receives an "accumulator" (running total) and the current
  // element. The second argument to reduce is the starting value.
  console.log("--- reduce ---");
  const sum = numbers.reduce(function (accumulator, current) {
    return accumulator + current;
  }, 0);
  console.log(sum); // 55
  
  // --- find ---
  // Returns the FIRST element that makes the callback return true.
  // If none match, it returns undefined.
  console.log("--- find ---");
  const firstOverFive = numbers.find(function (num) {
    return num > 5;
  });
  console.log(firstOverFive); // 6
  
  // --- some & every ---
  // `some` returns true if ANY element passes the test.
  // `every` returns true only if ALL elements pass.
  console.log("--- some & every ---");
  const hasNegative = numbers.some(function (num) {
    return num < 0;
  });
  console.log("Has a negative?", hasNegative); // false
  
  const allPositive = numbers.every(function (num) {
    return num > 0;
  });
  console.log("All positive?", allPositive); // true
  
  
  // ------------------------------------------------------------
  // 6. CHAINING HIGHER-ORDER METHODS
  // ------------------------------------------------------------
  // Because map and filter return new arrays, you can chain them
  // together for clean, readable data transformations.
  
  const products = [
    { name: "Laptop", price: 999 },
    { name: "Phone", price: 699 },
    { name: "Tablet", price: 450 },
    { name: "Monitor", price: 350 },
    { name: "Keyboard", price: 75 },
  ];
  
  // Goal: get the names of products that cost $500 or more,
  // formatted as uppercase strings.
  const expensiveProducts = products
    .filter(function (product) {
      return product.price >= 500;      // keep expensive items
    })
    .map(function (product) {
      return product.name.toUpperCase(); // transform to uppercase name
    });
  
  console.log(expensiveProducts); // ["LAPTOP", "PHONE"]
  
  
  // ------------------------------------------------------------
  // 7. ARROW FUNCTION SHORTHAND
  // ------------------------------------------------------------
  // Arrow functions make callbacks shorter. The same chain above
  // written with arrows:
  
  const expensiveArrow = products
    .filter((p) => p.price >= 500)
    .map((p) => p.name.toUpperCase());
  
  console.log(expensiveArrow); // ["LAPTOP", "PHONE"]
  
  // Rules of thumb for arrow functions:
  //   - One parameter?  Parentheses are optional:  x => x * 2
  //   - Zero or 2+ parameters?  Parentheses required:  (a, b) => a + b
  //   - Single expression?  No braces or return needed:  x => x * 2
  //   - Multiple statements?  Use braces and an explicit return.
  
  
  // ------------------------------------------------------------
  // 8. REAL-WORLD PATTERN: CUSTOM SORT
  // ------------------------------------------------------------
  // Array.sort() is higher-order — it takes a comparator callback
  // that tells it how to order two elements.
  
  const names = ["Charlie", "Alice", "Bob", "Diana"];
  
  // Sort alphabetically (default):
  names.sort(function (a, b) {
    return a.localeCompare(b);
  });
  console.log(names); // ["Alice", "Bob", "Charlie", "Diana"]
  
  // Sort products by price, cheapest first:
  products.sort(function (a, b) {
    return a.price - b.price;
  });
  console.log(products.map((p) => p.name));
  // ["Keyboard", "Monitor", "Tablet", "Phone", "Laptop"]
  
  
  // ------------------------------------------------------------
  // 9. KEY TAKEAWAYS
  // ------------------------------------------------------------
  // - A CALLBACK is a function you hand to another function.
  // - A HIGHER-ORDER FUNCTION either takes a function as an
  //   argument or returns one.
  // - JavaScript's built-in array methods (forEach, map, filter,
  //   reduce, find, some, every, sort) are all higher-order
  //   functions — learn them well and your code will be shorter
  //   and easier to read.
  // - Arrow functions ( => ) are a compact syntax for writing
  //   callbacks inline.