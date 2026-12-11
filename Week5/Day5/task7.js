function getPost(id) {
    const resultEl = document.getElementById("result");
    fetch(`https://jsonplaceholder.typicode.com/posts/${id}`)
    .then((res) => {
        if (!res.ok) {
            throw new Error(`Request failed: ${res.status}`);
        }
        return res.json();
    })
    .then((post) => {
        resultEl.textContent = "";

        const titleEl = document.createElement("h1");
        titleEl.textContent = post.title;

        const bodyEl = document.createElement("p");
        bodyEl.textContent = post.body;

        resultEl.append(titleEl);
        resultEl.append(bodyEl);
    })
    .catch((err) => {
        if (err.message.includes("404")) {
            resultEl.textContent = "Post not found (404)";
        } else {
            resultEl.textContent = `Error occurred: ${err.message}`;
        }
    })

}