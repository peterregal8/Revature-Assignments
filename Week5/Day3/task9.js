const student = {
    name: "Peter",
    rollNo: 100,
    marks: [70, 80, 85],

    // Computing average
    getAverage() {
        let total = 0;
        for (let i = 0; i < this.marks.length; i++) {
            total += this.marks[i];
        }
        return total / this.marks.length
    }
}

console.log(`Average of student marks: ${student.getAverage()}`);