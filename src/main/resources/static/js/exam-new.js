const studentId = localStorage.getItem("studentId");
const courseName = localStorage.getItem("courseName");

const params = new URLSearchParams(window.location.search);
const examId = params.get("examId");

// Validate examId
if (!examId || examId === "null" || examId === "undefined") {
    document.getElementById("examForm").innerHTML = `
        <p style="color:red;">
            Error: No exam ID provided in the URL.<br>
            Please go back to the dashboard and select an exam.
        </p>
        <br>
        <a href="dashboard.html">
            <button class="btn edit">Back to Dashboard</button>
        </a>
    `;
    document.getElementById("submitExamWrapper").style.display = "none";
    throw new Error("Invalid examId");
}

// Validate studentId
if (!studentId || studentId === "null" || studentId === "undefined") {
    document.getElementById("examForm").innerHTML = `
        <p style="color:red;">
            Error: No student ID found.<br>
            Please log in again.
        </p>
        <br>
        <a href="index.html">
            <button class="btn edit">Back to Login</button>
        </a>
    `;
    document.getElementById("submitExamWrapper").style.display = "none";
    throw new Error("Invalid studentId");
}

// Display course name or fallback to exam ID
document.getElementById("courseTitle").innerText =
    courseName ? "Exam: " + courseName : "Exam ID: " + examId;

// Fetch questions
fetch(`http://localhost:8082/api/student/exams/${examId}/questions?studentId=${studentId}`)
    .then(async res => {
        console.log("Response status:", res.status); // Debug log

        // Try to parse the response data
        let data;
        try {
            data = await res.json();
            console.log("Response data:", data); // Debug log
        } catch (e) {
            console.error("Failed to parse JSON:", e);
            throw new Error("Invalid response from server");
        }

        // Exam already attempted - check BEFORE checking res.ok
        if (res.status === 403) {
            if (data.message && data.message.includes("already attempted")) {
                showAlreadyAttemptedMessage();
                return null;
            }
        }

        // Other errors
        if (!res.ok) {
            throw new Error(data.message || "Failed to load questions");
        }

        return data;
    })
    .then(data => {
        if (!data) return; // Skip if already attempted

        const form = document.getElementById("examForm");

        // Clear any existing content
        form.innerHTML = "";

        data.forEach((q, index) => {
            form.innerHTML += `
                <div class="card question-block">
                    <p><b>${index + 1}. ${q.questionText}</b></p>

                    <div class="options">
                        <label class="option">
                            <input type="radio" name="q${q.questionId}" value="A">
                            ${q.optionA}
                        </label>

                        <label class="option">
                            <input type="radio" name="q${q.questionId}" value="B">
                            ${q.optionB}
                        </label>

                        <label class="option">
                            <input type="radio" name="q${q.questionId}" value="C">
                            ${q.optionC}
                        </label>

                        <label class="option">
                            <input type="radio" name="q${q.questionId}" value="D">
                            ${q.optionD}
                        </label>
                    </div>
                </div>
            `;
        });
    })
    .catch(err => {
        console.error("Error loading exam:", err);
        document.getElementById("examForm").innerHTML =
            `<p style="color:red;">Unable to load exam: ${err.message}</p>`;
    });

//  Already attempted → show View Result
function showAlreadyAttemptedMessage() {
    const form = document.getElementById("examForm");

    // Get examId from URL params at the top level
    const urlParams = new URLSearchParams(window.location.search);
    const currentExamId = urlParams.get("examId");

    console.log("showAlreadyAttemptedMessage called - examId:", currentExamId);

    form.innerHTML = `
        <div class="card" style="padding:25px; text-align:center;">
            <h3>You have already attempted this exam.</h3>
            <p>You cannot attempt it again.</p>

            <button id="viewResultBtn" class="btn edit">
                View Result
            </button>
        </div>
    `;

    // Add event listener immediately after setting innerHTML
    const viewResultBtn = document.getElementById("viewResultBtn");

    if (viewResultBtn) {
        console.log("View Result button found, attaching event listener");

        viewResultBtn.addEventListener("click", function() {
            console.log("View Result button clicked!");
            console.log("Current examId:", currentExamId);

            if (!currentExamId || currentExamId === "null" || currentExamId === "undefined") {
                console.error("No valid examId found!");
                alert("Error: No exam ID found.");
                return;
            }

            const redirectUrl = `results.html?examId=${currentExamId}`;
            console.log("Redirecting to:", redirectUrl);
            window.location.href = redirectUrl;
        });

        console.log("Event listener attached successfully");
    } else {
        console.error("View Result button NOT found!");
    }

    // Hide submit button
    setTimeout(() => {
        const submitWrapper = document.getElementById("submitExamWrapper");
        if (submitWrapper) {
            submitWrapper.style.display = "none";
        }

        const submitButton = document.getElementById("submitExamBtn");
        if (submitButton) {
            submitButton.style.display = "none";
        }
    }, 0);
}

// Submit exam
function submitExam() {
    const answers = [];

    document.querySelectorAll(".question-block").forEach(block => {
        const checked = block.querySelector("input[type='radio']:checked");
        if (checked) {
            answers.push({
                questionId: checked.name.substring(1),
                selectedOption: checked.value
            });
        }
    });

    if (answers.length === 0) {
        alert("Please answer at least one question.");
        return;
    }

    fetch(`http://localhost:8082/api/student/exams/${examId}/submit`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            studentId: studentId,
            answers: answers
        })
    })
    .then(res => {
        if (!res.ok) throw new Error("Submission failed");
        return res.json();
    })
    .then(() => {
        window.location.href = `results.html?examId=${examId}`;
    })
    .catch(err => {
        console.error(err);
        alert("Error submitting exam.");
    });
}