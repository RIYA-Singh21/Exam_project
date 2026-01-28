function startExam() {
    const studentId = document.getElementById("studentId").value;
    const courseId = document.getElementById("courseId").value;
    const courseName = document.getElementById("courseName").value;

    if (!studentId || !courseId || !courseName) {
        alert("Please fill all fields");
        return;
    }

    // Store in localStorage
    localStorage.setItem("studentId", studentId);
    localStorage.setItem("courseId", courseId);
    localStorage.setItem("courseName", courseName);

    // Based on your database schema:
    // Course 1 (Java Programming) → Exam 1
    // Course 2 (Python Programming) → Exam 2
    // Course 3 (Database Systems) → Exam 3
    const courseToExamMap = {
        "1": "1",  // Java Programming → Java Basics Test
        "2": "2",  // Python Programming → C++ Basics Test
        "3": "3",  // Database Systems → C Basics Test
    };

    const examId = courseToExamMap[courseId] || courseId; // Fallback to courseId if not in map

    console.log("Starting exam - courseId:", courseId, "examId:", examId); // Debug log

    // Redirect to exam page with the examId
    window.location.href = `exam.html?examId=${examId}`;
}