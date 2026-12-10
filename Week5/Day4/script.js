let taskFormEl = document.getElementById("taskForm");
let taskNameEl = document.getElementById("taskName");
let detailsEl = document.getElementById("details");
let messageEl = document.getElementById("message");

let tasks = [];

taskFormEl.addEventListener("submit", (event) => {
    event.preventDefault();

    let name = taskNameEl.value.trim();

    if (name === "") {
        messageEl.textContent = "Please enter a task!";
        return;
    }
    if (name.length > 25) {
        messageEl.textContent = "Task must be 25 characters or less!";
        return;
    }

    tasks.push({ name: name, completed: false });
    messageEl.textContent = "Task added!";
    taskNameEl.value = "";
    displayTasks();
});

function displayTasks() {
    detailsEl.innerHTML = "";

    for (let i = 0; i < tasks.length; i++) {
        let div = document.createElement("div");
        div.className = "task-item";

        let checkbox = document.createElement("input");
        checkbox.type = "checkbox";
        checkbox.checked = tasks[i].completed;
        checkbox.addEventListener("change", function () {
            tasks[i].completed = checkbox.checked;
            messageEl.textContent = checkbox.checked ? "Task marked complete!" : "Task marked incomplete!";
            displayTasks();
        });

        let span = document.createElement("span");
        span.textContent = tasks[i].name;
        if (tasks[i].completed) {
            span.className = "completed";
        }

        let delBtn = document.createElement("button");
        delBtn.textContent = "Delete";
        delBtn.addEventListener("click", function () {
            tasks.splice(i, 1);
            messageEl.textContent = "Task deleted!";
            displayTasks();
        });

        div.appendChild(checkbox);
        div.appendChild(span);
        div.appendChild(delBtn);
        detailsEl.appendChild(div);
    }
}