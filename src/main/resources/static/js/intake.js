function addIntake() {
    fetch("http://localhost:8080/api/intakes", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            courseId: document.getElementById("courseId").value,
            intakeName: document.getElementById("name").value,
            startDate: document.getElementById("start").value,
            endDate: document.getElementById("end").value,
            totalSeats: document.getElementById("seats").value
        })
    })
        .then(res => res.json())
        .then(() => alert("Intake Added"));
}
