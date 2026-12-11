
async function fetchJson(url) {
    const response = await fetch(url);

    if (!response.ok) {
        throw new Error(`Request failed: ${response.status}`);
    }

    return response.json();
}

async function showDashboard() {
    const resultEl = document.getElementById("result");
    const id = Number(document.getElementById("userId").value);

    if (!id || id < 1 || id > 10 || !Number.isInteger(id)) {
        resultEl.textContent = "Please enter a user ID between 1 and 10.";
        return;
    }

    resultEl.textContent = "Loading dashboard...";

    try {
        const userURL = `https://jsonplaceholder.typicode.com/users/${id}`;
        const postsURL = `https://jsonplaceholder.typicode.com/posts?userId=${id}`;
        const todosURL = `https://jsonplaceholder.typicode.com/todos?userId=${id}`;

        // PARALLEL REQUESTS
        console.time("Parallel Requests");

        const [user, posts, todos] = await Promise.all([
            fetchJson(userURL),
            fetchJson(postsURL),
            fetchJson(todosURL)
        ]);

        console.timeEnd("Parallel Requests");

        // SEQUENTIAL REQUESTS (for comparison)
        console.time("Sequential Requests");

        const userSequential = await fetchJson(userURL);
        const postsSequential = await fetchJson(postsURL);
        const todosSequential = await fetchJson(todosURL);

        console.timeEnd("Sequential Requests");

        // Promise.all generally takes less time because
        // all three requests execute concurrently.
        // Sequential awaits must wait for each request to finish.

        // COUNT COMPLETED TODOS
        const completedTodos = todos.filter(todo => todo.completed).length;
        const totalTodos = todos.length;

        // DISPLAY DASHBOARD
        resultEl.textContent = "";

        const userEl = document.createElement("h2");
        userEl.textContent = `User: ${user.name}`;

        const companyEl = document.createElement("p");
        companyEl.textContent = `Company: ${user.company.name}`;

        const postsEl = document.createElement("h3");
        postsEl.textContent = `Total Posts: ${posts.length}`;

        const todosEl = document.createElement("p");
        todosEl.textContent =
            `Todos: ${completedTodos} of ${totalTodos} completed`;

        const postHeading = document.createElement("h3");
        postHeading.textContent = "First Three Posts:";

        resultEl.append(
            userEl,
            companyEl,
            postsEl,
            todosEl,
            postHeading
        );

        posts.slice(0, 3).forEach(post => {
            const postEl = document.createElement("p");
            postEl.textContent = post.title;
            resultEl.appendChild(postEl);
        });

    } catch (error) {
        resultEl.textContent = `Something went wrong: ${error.message}`;
    }
}

// Parallel Requests: 47.010986328125 ms
// Sequential Requests: 186.04296875 ms
