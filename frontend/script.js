function register() {
    const name = document.getElementById("name").value.trim();
    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;
    const resultElement = document.getElementById("result");

    // Clear previous result styling
    resultElement.className = "";

    // Basic validation
    if (!name || !email || !password) {
        resultElement.innerText = "All fields are required!";
        resultElement.className = "error";
        return;
    }

    if (password.length < 6) {
        resultElement.innerText = "Password must be at least 6 characters!";
        resultElement.className = "error";
        return;
    }

    if (!isValidEmail(email)) {
        resultElement.innerText = "Please enter a valid email address!";
        resultElement.className = "error";
        return;
    }

    // Show loading state
    resultElement.innerText = "Registering...";
    resultElement.className = "";

    fetch("http://localhost:8080/api/register", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            name: name,
            email: email,
            password: password
        })
    })
    .then(res => res.text())
    .then(data => {
        resultElement.innerText = data;
        resultElement.className = data.includes("success") ? "success" : "error";

        // Clear form on success
        if (data.includes("success")) {
            document.getElementById("registrationForm").reset();
        }
    })
    .catch(err => {
        console.error("Error:", err);
        resultElement.innerText = "Error connecting to server. Make sure the server is running.";
        resultElement.className = "error";
    });
}

function isValidEmail(email) {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
}