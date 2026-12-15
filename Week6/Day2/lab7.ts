// Lab 7
console.log("Lab 7");
interface LibraryItem {
    id: number;
    title: string;
    author: string;
    copies: number;
    isbn?: string;
}

type NewItem = Omit<LibraryItem, "id">;
type ItemUpdate = Partial<NewItem>;
type ItemSummary = Pick<LibraryItem, "title"|"author">;
type CatalogRecord = Readonly<Required<LibraryItem>>;

type Loan = [itemId: number, borrower: string, days: number];

const inventory: LibraryItem[] = [];
let nextId = 1;

function addItem(item: NewItem) : LibraryItem {
    const created : LibraryItem = {id: nextId++, ...item};
    inventory.push(created);
    return created;
}

function updateItem(id: number, changes : ItemUpdate) : LibraryItem | undefined {
    const index = inventory.findIndex(i => i.id === id);
    if (index === -1) return undefined;
    inventory[index] = {...inventory[index], ...changes} as LibraryItem;
    return inventory[index];
}

function getField<K extends keyof LibraryItem>(item: LibraryItem, key: K): LibraryItem[K] {
    return item[key];
}

function toCatalogRecord(item: LibraryItem): CatalogRecord {
    return { ...item, isbn: item.isbn ?? "N/A" };
}

addItem({title: "Clean Code", author: "Robert C. Martin", copies: 3});
addItem({title: "Refactoring", author: "Martin Fowler", copies: 2});

console.log("Inventory:");
for (const book of inventory) {
    console.log(`${book.id}. ${book.title} by ${book.author} (${book.copies} copies)`);
}

updateItem(2, {copies: 5});
console.log();
console.log(`Updated copies of "Refactoring": ${inventory[1]?.copies}`);

const loan1 : Loan = [1, "Amit", 14];
const loan2 : Loan = [2, "Priya", 7];
const loans : Loan[] = [loan1, loan2];
console.log();
console.log("Loans:");
for (const [itemId, borrower, days] of loans) {
    const title = inventory.find((i) => i.id === itemId);
    console.log(`${borrower} borrowed "${title!.title}" for ${days} days`);
}

const record = toCatalogRecord(inventory[1]!);
console.log();
console.log(`Catalog Record: ${record.id} | ${record.title} | ISBN: ${record.isbn}`);