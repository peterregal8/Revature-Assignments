async function getPostAsync(id) {
    const resultEl = document.getElementById("result");
    const loadingEl = document.getElementById("loading");

    loadingEl.hidden = false;
    resultEl.textContent = "";

    try {
        const res = await fetch(`https://jsonplaceholder.typicode.com/posts/${id}`);
        if (!res.ok) {
            throw new Error(`Request failed: ${res.status}`);
        }
        const post = await res.json();

        resultEl.textContent = "";

        const titleEl = document.createElement("h1");
        titleEl.textContent = post.title;

        const bodyEl = document.createElement("p");
        bodyEl.textContent = post.body;

        resultEl.append(titleEl);
        resultEl.append(bodyEl);
    } catch (err) {
        if (err.message.includes("404")) {
            resultEl.textContent = "Post not found (404)";
        } else {
            resultEl.textContent = `Error occurred: ${err.message}`;
        }
    } finally {
        loadingEl.hidden = true;
    }
}


async function loadPostsSequentially() {
    for (const id of [1, 2, 3]) {
        try {
            const response = await fetch(
                `https://jsonplaceholder.typicode.com/posts/${id}`
            );

            if (!response.ok) {
                throw new Error(`Request failed: ${response.status}`);
            }

            const post = await response.json();

            console.log(`Post ${id}: ${post.title}`);
        } catch (error) {
            console.log(`Error loading post ${id}: ${error.message}`);
        }
    }
}
