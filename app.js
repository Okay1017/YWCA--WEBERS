// Handle citizen report form submission
document.getElementById("reportForm").addEventListener("submit", async function(event) {
    event.preventDefault();

    const name = document.getElementById("citizenName").value;
    const location = document.getElementById("location").value;
    const description = document.getElementById("description").value;

    const report = {
        citizenName: name,
        location: location,
        description: description,
        dateTime: new Date().toISOString()
    };

    try {
        const response = await fetch("http://localhost:8080/api/reports", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(report)
        });

        if (response.ok) {
            const savedReport = await response.json();
            addReportToList(savedReport);
            document.getElementById("reportForm").reset();
        } else {
            alert("Error submitting report");
        }
    } catch (error) {
        console.error("Error:", error);
        alert("Could not connect to backend");
    }
});

// Display reports in the list
function addReportToList(report) {
    const reportList = document.getElementById("reportList");
    const li = document.createElement("li");
    li.className = "list-group-item";
    li.textContent = `${report.citizenName} reported at ${report.location}: ${report.description} (${report.dateTime})`;
    reportList.appendChild(li);
}

// Load existing reports on page load
window.addEventListener("DOMContentLoaded", async () => {
    try {
        const response = await fetch("http://localhost:8080/api/reports");
        if (response.ok) {
            const reports = await response.json();
            reports.forEach(addReportToList);
        }
    } catch (error) {
        console.error("Error loading reports:", error);
    }
});
