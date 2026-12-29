const button = document.getElementById("solve");
const message = document.getElementById("message");
const results = document.getElementById("results");
const board = document.getElementById("board");

for (let i = 0; i < 16; i++) {
    const tile = document.createElement("input");
    tile.maxLength = 1;
    tile.className = "tile";

    tile.addEventListener("input", () => {
        if (tile.value && tile.nextElementSibling) {
            tile.nextElementSibling.focus();
        }
    });

    tile.addEventListener("keydown", (event) => {
        if (event.key === "Backspace" && !tile.value && tile.previousElementSibling) {
            event.preventDefault();
            tile.previousElementSibling.focus();
        }
    });

    board.appendChild(tile);
}

button.addEventListener("click", async () => {
    results.innerHTML = "";
    message.textContent = "";

    let letters = "";
    for (const tile of document.querySelectorAll(".tile")) {
        letters += tile.value;
    }

    const response = await fetch("/api/solve", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ letters })
    });

    if (!response.ok) {
        message.textContent = `Status ${response.status}, sent ${letters.length} letters`;
        return;
    }

    const words = (await response.json()).filter(word => word.length >= 3);
    words.reverse();
    message.textContent = `Found ${words.length} words`;

    for (const word of words) {
        const item = document.createElement("li");
        item.textContent = word;
        results.appendChild(item);
    }
});   // closes the Solve click handler

function showScreen(id) {
    document.body.className = id;
    for (const section of document.querySelectorAll("section")) {
        section.hidden = section.id !== id;
    }
}
for (const choice of document.querySelectorAll(".choice")) {
    choice.addEventListener("click", () => showScreen(choice.dataset.screen));
}

for (const back of document.querySelectorAll(".back")) {
    back.addEventListener("click", () => showScreen("menu"));
}

document.getElementById("reset").addEventListener("click", () => {
    for (const tile of document.querySelectorAll(".tile")) {
        tile.value = "";
    }
    results.innerHTML = "";
    message.textContent = "";
    document.querySelector(".tile").focus();
});
