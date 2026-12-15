// Lab 3
console.log("Lab 3");
interface Book {
    id: number;
    title: string;
    author: string;
    price: number;
}

type UpdateBook = Partial<Book>;

const book : Book = {id: 100, title: "My Book", author: "Me", price: 500};

const priceUpdate : UpdateBook = {price: 600};

const updatedBook : Book = {...book, ...priceUpdate};

console.log(`Original Book Price: ${book.price}`);
console.log(`Updated Book Price: ${updatedBook.price}`);