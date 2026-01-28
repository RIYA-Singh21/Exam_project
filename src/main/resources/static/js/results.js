const studentId = localStorage.getItem("studentId");
const params = new URLSearchParams(window.location.search);
const examId = params.get("examId");

const resultBox = document.getElementById("resultBox");

//  Safety check
if (!studentId || !examId) {
    resultBox.innerHTML = `
        <p style="color:red">
            Missing student or exam information.
        </p>
    `;
    throw new Error("studentId or examId missing");
}

//  Fetch result from backend
fetch(`http://localhost:8082/api/student/exams/${examId}/result?studentId=${studentId}`)
    .then(async res => {
        if (!res.ok) {
            // Try to get error message from response
            const errorData = await res.json().catch(() => ({}));
            throw new Error(errorData.message || "Result not found");
        }
        return res.json();
    })
    .then(data => {
        console.log("Result data received:", data); // Debug log

        // Handle both camelCase and snake_case field names from backend
        const attemptId = data.attemptId || data.attempt_id;
        const studentIdFromData = data.studentId || data.student_id || studentId;
        const examIdFromData = data.examId || data.exam_id || examId;
        const attemptDate = data.attemptDate || data.attempt_date;
        const score = data.score;
        const resultStatus = data.resultStatus || data.result_status;

        resultBox.innerHTML = `
            <h3>Student ID: ${studentIdFromData}</h3>
            <h3>Exam ID: ${examIdFromData}</h3>
            <h3>Attempt ID: ${attemptId}</h3>
            <h3>Attempted On:</h3>
            <p>${new Date(attemptDate).toLocaleString()}</p>
            <hr>
            <h2>Score: ${score}</h2>
            <h2>Status:
                <span style="color:${resultStatus === 'PASS' ? 'green' : 'red'}">
                    ${resultStatus}
                </span>
            </h2>
        `;
    })
    .catch(err => {
        console.error("Error loading result:", err);
        resultBox.innerHTML = `
            <p style="color:red">
                Unable to load result: ${err.message}
            </p>
            <p style="color:#666; font-size:14px;">
                Please make sure you have attempted this exam.
            </p>
        `;
    });