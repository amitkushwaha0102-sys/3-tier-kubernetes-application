
const form = document.getElementById("registrationForm");

form.addEventListener("submit", async function(event) {
    event.preventDefault();

    const candidate = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        computerNumber: document.getElementById("computerNumber").value
    };

    try {
        const response = await fetch(
            "/api/candidates",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(candidate)
            }
        );

        const result = await response.json();

        document.getElementById("message").innerText =
            result.message + " Candidate: " + result.candidateName;

        if (response.ok) {
            form.reset();
        }

    } catch (error) {
        document.getElementById("message").innerText =
            "Backend connection failed!";
        console.error(error);
    }
});

