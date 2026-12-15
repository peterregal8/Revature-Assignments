class Stack<T> {
    private items: T[] = [];

    push(item: T): void{
        this.items.push(item);
    }

    pop() : T | undefined {
        return this.items.pop();
    }

    display() : void {
        console.log(this.items);
    }
}

const numbers : Stack<number> = new Stack<number>();
const strings : Stack<string> = new Stack<string>();

numbers.push(1);
numbers.push(2);
numbers.push(3);

strings.push("hi");
strings.push("i'm");
strings.push("peter");

numbers.display();
strings.display();

numbers.pop();
numbers.display();