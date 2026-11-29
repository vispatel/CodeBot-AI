let currentMode = "general";

function selectAssistant(mode) {
    currentMode = mode;

    const input = document.getElementById("userInput");

    const placeholders = {
        java: "Ask your Java programming question...",
        generator: "Describe the code you want to generate...",
        dsa: "Enter your DSA problem...",
        debug: "Paste your code and error...",
        interview: "Ask your interview question..."
    };

    input.placeholder =
        placeholders[mode] || "Ask CodeBot anything...";

    input.focus();

    console.log("Selected Assistant:", mode);
}


function askSuggestion(mode) {

    selectAssistant(mode);

    const examples = {
        java: "Write a Java program to add two numbers.",
        generator: "Generate a Python calculator program.",
        dsa: "Explain binary search with Java code and dry run.",
        debug: "Help me debug this Java code: int a=10; System.out.println(b);",
        interview: "Ask me Java interview questions one by one."
    };

    document.getElementById("userInput").value =
        examples[mode] || "";

    sendMessage();
}


async function sendMessage() {

    const input = document.getElementById("userInput");

    const message = input.value.trim();

    if (message === "") return;

    const chatBox = document.getElementById("chatBox");

    const userDiv = document.createElement("div");

    userDiv.className = "user-message";
    userDiv.textContent = message;

    chatBox.appendChild(userDiv);

    input.value = "";

    const botDiv = document.createElement("div");

    botDiv.className = "bot-message";
    botDiv.textContent = "CodeBot AI is thinking...";

    chatBox.appendChild(botDiv);

    chatBox.scrollTop = chatBox.scrollHeight;

    try {

        const response = await fetch("/api/chat", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({

                message: message,

                mode: currentMode

            })

        });

        if (!response.ok) {

            throw new Error("Server error: " + response.status);

        }

        const data = await response.json();

        botDiv.textContent = data.reply;

    }

    catch (error) {

        console.error(error);

        botDiv.textContent =
            "Unable to connect to CodeBot AI. Check your backend and Ollama.";

    }

    chatBox.scrollTop = chatBox.scrollHeight;

}