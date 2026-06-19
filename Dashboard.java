// Example data for demo purposes
const hotspotData = {
    "Johannesburg": 5,
    "Pretoria": 3,
    "Soweto": 7,
    "Tembisa": 2
};

const ctx = document.getElementById('hotspotChart').getContext('2d');
new Chart(ctx, {
    type: 'bar',
    data: {
        labels: Object.keys(hotspotData),
        datasets: [{
            label: 'Reports per Location',
            data: Object.values(hotspotData),
            backgroundColor: 'rgba(255, 99, 132, 0.6)'
        }]
    }
});

document.getElementById("totalReports").textContent = 
    Object.values(hotspotData).reduce((a, b) => a + b, 0);
