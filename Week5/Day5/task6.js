let resultEl = document.getElementById("result");

function loadUsers() {
    resultEl.textContent = "Loading..."
    // get json data
    fetch("https://jsonplaceholder.typicode.com/users")
    // fetch returns a promise
    // converts response to json format
    .then(response => response.json())
    .then(function (data) {
        resultEl.textContent = "";
        data.forEach(user => {
            const card = document.createElement("div");
            card.className = "card";

            const name = document.createElement("h2");
            name.textContent = "Name: " + user.name;
            
            const email = document.createElement("p");
            email.textContent = "Email: " + user.email;

            const city = document.createElement("p");
            city.textContent = "City: " + user.address.city;
            
            card.appendChild(name);
            card.appendChild(email);
            card.appendChild(city);
            resultEl.appendChild(card);
        });
    })
    .catch((error) => {
        resultEl.textContent = "Something went wrong: " + error;
    })
}
