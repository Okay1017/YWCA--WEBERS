document.getElementById("alertForm").addEventListener("submit", function(event) {
    event.preventDefault();

    const message = document.getElementById("message").value;
    const audience = document.getElementById("audience").value;

    const alertList = document.getElementById("alertList");

    const li = document.createElement("li");
    li.className = "list-group-item";
    li.innerHTML = `<span class="badge bg-info">${audience}</span> ${message}`;
    alertList.appendChild(li);

    // Reset form
    document.getElementById("alertForm").reset();
});
