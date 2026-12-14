"use strict";
var Fruits;
(function (Fruits) {
    Fruits["A"] = "Apple";
    Fruits["B"] = "Banana";
    Fruits["C"] = "Cherry";
    Fruits["D"] = "Durian";
})(Fruits || (Fruits = {}));
// console.log(Object.keys(Fruits));
// console.log(Fruits.A);
// console.log(Fruits.B);
// console.log(Fruits.C);
// console.log(Fruits.D);
// let myFruit : Fruits = Fruits.A;
// console.log(myFruit);
// myFruit = Fruits.D;
// console.log(myFruit);
// console.log(Object.keys(Fruits));
// console.log(Object.values(Fruits));
var UserType;
(function (UserType) {
    UserType["Student"] = "STUDENT";
    UserType["Teacher"] = "TEACHER";
    UserType["LabStaff"] = "LAB STAFF";
    UserType["Management"] = "MANAGEMENT";
})(UserType || (UserType = {}));
function getUserTypeString(type) {
    switch (type) {
        case UserType.Student: return "Some String";
        case UserType.Teacher: return "Teacher String";
        case UserType.LabStaff: return "LabStaff String";
        case UserType.Management: return "Show Reports";
    }
}
console.log(getUserTypeString(UserType.Student));
console.log(getUserTypeString(UserType.Teacher));
console.log(getUserTypeString(UserType.LabStaff));
console.log(getUserTypeString(UserType.Management));
const user = { name: "Brett", type: UserType.Teacher };
console.log(JSON.stringify(user));
