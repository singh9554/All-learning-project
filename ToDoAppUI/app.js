// Base API URL
const API_BASE = "http://localhost:8080/api";

const elements = {
  taskForm: document.getElementById("task-form"),
  taskInput: document.getElementById("task-input"),
  taskList: document.getElementById("task-list"),
  taskCount: document.getElementById("task-count"),
  emptyState: document.getElementById("empty-state"),
  refreshBtn: document.getElementById("refresh-btn"),
  toast: document.getElementById("toast"),
  statusIndicator: document.getElementById("status-indicator"),
  themeToggle: document.getElementById("theme-toggle"),
  themeIcon: document.getElementById("theme-icon"),
};

let tasks = [];

// ---------- THEME HANDLING ----------
function applyTheme(theme) {
  document.body.setAttribute("data-theme", theme);
  localStorage.setItem("todo-theme", theme);

  if (theme === "light") {
    elements.themeIcon.textContent = "light_mode";
    elements.themeToggle.title = "Switch to dark mode";
  } else {
    elements.themeIcon.textContent = "dark_mode";
    elements.themeToggle.title = "Switch to light mode";
  }
}

function initTheme() {
  const saved = localStorage.getItem("todo-theme");
  const preferred = saved || "dark";
  applyTheme(preferred);
}

// ---------- STATUS / TOAST HELPERS ----------
function setStatus(text, syncing = false) {
  elements.taskCount.textContent = text;
  if (syncing) {
    elements.statusIndicator.classList.remove("idle");
    elements.statusIndicator.querySelector(".label").textContent = "Syncing";
  } else {
    elements.statusIndicator.classList.add("idle");
    elements.statusIndicator.querySelector(".label").textContent = "Idle";
  }
}

function showToast(message) {
  elements.toast.textContent = message;
  elements.toast.classList.remove("hidden");
  requestAnimationFrame(() => {
    elements.toast.classList.add("show");
  });

  setTimeout(() => {
    elements.toast.classList.remove("show");
    setTimeout(() => elements.toast.classList.add("hidden"), 250);
  }, 2500);
}

function normalizeTask(raw) {
    return {
      id: raw.id,
      title: raw.task,      // 👈 use task from backend
      completed: !!raw.completed,
    };
  }
  

// ---------- RENDER ----------
function renderTasks() {
  elements.taskList.innerHTML = "";

  if (!tasks.length) {
    elements.emptyState.classList.remove("hidden");
    setStatus("No tasks yet. Add one to get started.", false);
    return;
  }

  elements.emptyState.classList.add("hidden");

  tasks.forEach((task) => {
    const li = document.createElement("li");
    li.className = "task-item";
    if (task.completed) li.classList.add("completed");
    li.dataset.id = task.id;

    // Checkbox
    const checkbox = document.createElement("button");
    checkbox.className = "task-checkbox";
    checkbox.type = "button";
    checkbox.innerHTML =
      '<span class="material-symbols-rounded">check</span>';

    // Text
    const textSpan = document.createElement("span");
    textSpan.className = "task-text";
    textSpan.textContent = task.title;

    const main = document.createElement("div");
    main.className = "task-main";
    main.appendChild(checkbox);
    main.appendChild(textSpan);

    // Delete button
    const delBtn = document.createElement("button");
    delBtn.className = "delete-btn";
    delBtn.type = "button";
    delBtn.innerHTML =
      '<span class="material-symbols-rounded">delete</span>';

    // Local toggle completed (UI only)
    checkbox.addEventListener("click", () => {
      task.completed = !task.completed;
      li.classList.toggle("completed", task.completed);
      const completedCount = tasks.filter((t) => t.completed).length;
      const total = tasks.length;
      const pending = total - completedCount;
      setStatus(`${total} task(s) • ${pending} pending`);
    });

    // Delete via API
    delBtn.addEventListener("click", async () => {
      await deleteTask(task.id);
    });

    li.appendChild(main);
    li.appendChild(delBtn);
    elements.taskList.appendChild(li);
  });

  const completedCount = tasks.filter((t) => t.completed).length;
  const total = tasks.length;
  const pending = total - completedCount;
  setStatus(`${total} task(s) • ${pending} pending`);
}

// ---------- API CALLS ----------
async function fetchTasks() {
  try {
    setStatus("Loading tasks from API…", true);

    const res = await fetch(`${API_BASE}/tasks`, {
      headers: {
        Accept: "application/json",
      },
    });

    if (!res.ok) {
      throw new Error(`GET /tasks failed: ${res.status}`);
    }

    const data = await res.json();
    tasks = Array.isArray(data) ? data.map(normalizeTask) : [];
    renderTasks();
  } catch (err) {
    console.error(err);
    showToast("Failed to fetch tasks. Check your API.");
    setStatus("Error loading tasks.", false);
  }
}

async function addTask(title) {
    try {
      setStatus("Adding task…", true);
  
      const res = await fetch(`${API_BASE}/add`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Accept: "application/json",
        },
        body: JSON.stringify({
          task: title,       // 👈 must match backend field name
          completed: false,  // optional but fits your model
        }),
      });
  
      if (!res.ok) {
        throw new Error(`POST /add failed: ${res.status}`);
      }
  
      await fetchTasks();
    } catch (err) {
      console.error(err);
      showToast("Failed to add task. Check your API.");
      setStatus("Error adding task.", false);
    }
  }
  

async function deleteTask(id) {
  if (!id && id !== 0) return;

  try {
    setStatus("Deleting task…", true);

    const res = await fetch(`${API_BASE}/${id}`, {
      method: "DELETE",
    });

    if (!res.ok) {
      throw new Error(`DELETE /${id} failed: ${res.status}`);
    }

    tasks = tasks.filter((t) => String(t.id) !== String(id));
    renderTasks();
  } catch (err) {
    console.error(err);
    showToast("Failed to delete task. Check your API.");
    setStatus("Error deleting task.", false);
  }
}

// ---------- EVENTS ----------
elements.taskForm.addEventListener("submit", async (e) => {
  e.preventDefault();
  const value = elements.taskInput.value.trim();
  if (!value) return;
  await addTask(value);
  elements.taskInput.value = "";
  elements.taskInput.focus();
});

elements.refreshBtn.addEventListener("click", () => {
  fetchTasks();
});

elements.themeToggle.addEventListener("click", () => {
  const current = document.body.getAttribute("data-theme") || "dark";
  const next = current === "dark" ? "light" : "dark";
  applyTheme(next);
});

// ---------- INIT ----------
initTheme();
fetchTasks();
