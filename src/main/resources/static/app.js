function track(name) {
    window.goatcounter?.count?.({ path: name, title: name, event: true });
}
function setupGame(id, tileCount, url) {
    const screen = document.getElementById(id);
    const feedback = screen.querySelector(".feedback");

    for (const button of feedback.querySelectorAll("button")) {
        button.addEventListener("click", () => {
            track(`${id}-${button.dataset.vote}`);
            feedback.hidden = true;
            message.textContent = "Thanks for the feedback!";
        });
    }
    const board = screen.querySelector(".board");
    const message = screen.querySelector(".message");
    const results = screen.querySelector(".results");
    const tiles = [];

    for (let i = 0; i < tileCount; i++) {
        const tile = document.createElement("input");
        tile.maxLength = 1;
        tile.className = "tile";
        tile.setAttribute("aria-label", `Letter ${i + 1}`);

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
        tiles.push(tile);

    }
    board.addEventListener("keydown", (event) => {
        if (event.key === "Enter") {
            screen.querySelector(".solve").click();
        }
    });

    screen.querySelector(".solve").addEventListener("click", async () => {
        results.innerHTML = "";
        message.textContent = "Solving...";
        feedback.hidden = true;
        const letters = tiles.map(tile => tile.value).join("");


        let response;
        try {
            response = await fetch(url, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ letters })
            });
        } catch {
            message.textContent = "Couldn't reach the server. Try again.";
            track(`${id}-error`);
            return;
        }

        if (!response.ok) {
            message.textContent = response.status === 400
                ? "Check your letters and try again."
                : `Something went wrong (status ${response.status}).`;
            track(`${id}-error`);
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
        track(`${id}-solved`);
        feedback.hidden = false;
    });

    screen.querySelector(".reset").addEventListener("click", () => {
        for (const tile of tiles) {
            tile.value = "";
        }
        results.innerHTML = "";
        message.textContent = "";
        feedback.hidden = true;
        tiles[0].focus();
    });
}

setupGame("hunt", 16, "/api/solve");
setupGame("unscramble", 7, "/api/anagrams");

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