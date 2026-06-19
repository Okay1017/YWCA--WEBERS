// Handle alert form submission
document.getElementById("alertForm").addEventListener("submit", async function(event) {
    event.preventDefault();

    const message = document.getElementById("message").value;
    const audience = document.getElementById("audience").value;

    const alertData = {
        message: message,
        audience: audience,
        dateTime: new Date().toISOString()
    };

    try {
        const response = await fetch("http://localhost:8080/api/alerts", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(alertData)
        });

        if (response.ok) {
            const savedAlert = await response.json();
            addAlertToList(savedAlert);
            document.getElementById("alertForm").reset();
        } else {
            alert("Error sending alert");
        }
    } catch (error) {
        console.error("Error:", error);
        alert("Could not connect to backend");
    }
});

// Display alerts in the list
function addAlertToList(alert) {
    const alertList = document.getElementById("alertList");
    const li = document.createElement("li");
    li.className = "list-group-item";
    li.innerHTML = `<span class="badge bg-warning">${alert.audience}</span> ${alert.message} (${alert.dateTime})`;
    alertList.appendChild(li);
}

// Load existing alerts on page load
window.addEventListener("DOMContentLoaded", async () => {
    try {
        const response = await fetch("http://localhost:8080/api/alerts");
        if (response.ok) {
            const alerts = await response.json();
            alerts.forEach(addAlertToList);
        }
    } catch (error) {
        console.error("Error loading alerts:", error);
    }
});
