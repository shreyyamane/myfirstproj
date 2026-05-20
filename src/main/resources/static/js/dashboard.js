document.addEventListener("DOMContentLoaded", function () {
    // Fetch total machines
    fetch('/assets/count')
        .then(res => res.json())
        .then(data => {
            document.getElementById('totalMachines').textContent = data.count;
        });



    fetch('/assets/status')
        .then(res => res.json())
        .then(data => {
            document.getElementById('onlineCount').textContent = data.online;
            document.getElementById('offlineCount').textContent = data.offline;
        });

    // Fetch active alerts
    fetch('/alerts/active')
        .then(res => res.json())
        .then(data => {
            document.getElementById('activeAlerts').textContent = data.count;
        });

});