function addCourse() {

    const data = {
        courseCode: document.getElementById("code").value,
        courseName: document.getElementById("name").value,
        durationMonths: document.getElementById("duration").value,
        courseLevel: document.getElementById("level").value
    };

    fetch("http://localhost:8080/api/courses", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    })
        .then(res => {
            if (!res.ok) throw new Error("Failed");
            return res.json();
        })
        .then(() => {
            alert("Course saved successfully!");
        })
        .catch(console.error);
}

function deleteCourse(id) {
    if (!confirm("Are you sure?")) return;

    fetch(`http://localhost:8080/api/courses/${id}`, {
        method: "DELETE"
    })
        .then(() => {
            alert("Course Deleted");
            location.reload();
        });
}

/* ===== MODAL UPDATE LOGIC ===== */

let currentCourseId = null;

function openCourseModal(id, name, level, duration) {
    currentCourseId = id;

    document.getElementById("modalCourseName").value = name;
    document.getElementById("modalCourseLevel").value = level;
    document.getElementById("modalCourseDuration").value = duration;

    document.getElementById("modalBackdrop").classList.remove("hidden");
    document.getElementById("editModal").classList.remove("hidden");
}

function closeCourseModal() {
    document.getElementById("modalBackdrop").classList.add("hidden");
    document.getElementById("editModal").classList.add("hidden");
}

function saveCourseChanges() {
    fetch(`http://localhost:8080/api/courses/${currentCourseId}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            courseName: document.getElementById("modalCourseName").value,
            courseLevel: document.getElementById("modalCourseLevel").value,
            durationMonths: document.getElementById("modalCourseDuration").value
        })
    })
        .then(() => {
            alert("Course Updated");
            location.reload();
        })
        .catch(console.error);
}

/* ===== LOAD COURSES ===== */

fetch("http://localhost:8080/api/courses")
    .then(res => res.json())
    .then(data => {
        document.getElementById("courseTable").innerHTML =
            data.map(c => `
                <tr>
                    <td>${c.courseId}</td>
                    <td>${c.courseCode}</td>
                    <td>${c.courseName}</td>
                    <td>${c.courseLevel}</td>
                    <td>
                        <button class="btn edit"
                            onclick="openCourseModal(${c.courseId},
                                '${c.courseName}',
                                '${c.courseLevel}',
                                ${c.durationMonths})">
                            <i class="fa fa-pen"></i>
                        </button>
                        <button class="btn delete"
                            onclick="deleteCourse(${c.courseId})">
                            <i class="fa fa-trash"></i>
                        </button>
                    </td>
                </tr>
            `).join("");
    })
    .catch(console.error);
