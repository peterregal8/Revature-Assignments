// Using switch statement
function getGrade(marks) {

    switch (true) {
        case (marks < 50):
            return "F";
        case(marks >= 50 && marks < 75):
            return "C";
        case(marks >= 75 && marks < 90):
            return "B";
        default:
            return "A";
    }
}

console.log(`Grade for 40: ${getGrade(40)}`);
console.log(`Grade for 50: ${getGrade(50)}`);
console.log(`Grade for 80: ${getGrade(80)}`);
console.log(`Grade for 99: ${getGrade(99)}`);