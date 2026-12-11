
const postData = {
    title: "Learning JavaScript",
    body: "sup.",
    userId: 1
};

fetch("https://jsonplaceholder.typicode.com/posts", {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify(postData)
})
.then(response => {
    console.log("Status:", response.status);

    // Status 201 means Created: the post was created sucessfully
    if (!response.ok) {
        throw new Error(`Request failed: ${response.status}`);
    }

    return response.json();
})
.then(data => {
    console.log("Returned JSON:", data);
    console.log("Assigned Post ID:", data.id);
})
.catch(error => {
    console.log("Error:", error.message);
});
