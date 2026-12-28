const input = document.getElementById("letters");
const button = document.getElementById("solve");
const message = document.getElementById("message");
const results = document.getElementById("results");

button.addEventListener("click", async () => {
    results.innerHTML = "";
    message.textContent = "";

    const response = await fetch("/api/solve", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ letters: input.value })
    });

    if (!response.ok) {
        message.textContent = "Enter exactly 16 letters (A-Z).";
        return;
    }

    const words = await response.json();
    message.textContent = `Found ${words.length} words`;

    words.reverse();
    for (const word of words) {
        const item = document.createElement("li");
        item.textContent = word;
        results.appendChild(item);
    }
});