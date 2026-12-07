
const questions = [
    {
        id: "scalp",
        title: "What best describes your scalp condition?",
        options: [
            ["dry", "Dry or flaky"],
            ["oily", "Oily"],
            ["sensitive", "Sensitive"],
            ["normal", "Normal"]
        ]
    },
    {
        id: "hair",
        title: "What is your natural hair type?",
        options: [
            ["straight", "Straight"],
            ["wavy", "Wavy"],
            ["curly", "Curly"],
            ["coily", "Coily"]
        ]
    },
    {
        id: "concern",
        title: "What is your main hair-care concern?",
        options: [
            ["dryness", "Dryness"],
            ["oiliness", "Excess oil"],
            ["breakage", "Hair breakage"],
            ["none", "General hair maintenance"]
        ]
    },
    {
        id: "goal",
        title: "What is your main hair-care goal?",
        options: [
            ["moisture", "Improve moisture"],
            ["cleanse", "Maintain a clean scalp"],
            ["strength", "Support gentle hair care"],
            ["balance", "Maintain a balanced routine"]
        ]
    },
    {
        id: "washing",
        title: "How often do you wash your hair?",
        options: [
            ["daily", "Daily"],
            ["few", "A few times a week"],
            ["weekly", "Once a week"],
            ["less", "Less often"]
        ]
    },
    {
        id: "symptoms",
        title: "Do you have persistent or concerning scalp symptoms?",
        options: [
            ["yes", "Yes"],
            ["no", "No"],
            ["unsure", "Not sure"]
        ]
    }
];

let currentQuestion = 0;

const answers = {};

const questionTitle = document.getElementById("questionTitle");
const answerOptions = document.getElementById("answerOptions");
const questionNumber = document.getElementById("questionNumber");
const progressPercent = document.getElementById("progressPercent");
const progressFill = document.getElementById("progressFill");
const progressTrack = document.getElementById("progressTrack");
const errorMessage = document.getElementById("errorMessage");

const backBtn = document.getElementById("backBtn");
const nextBtn = document.getElementById("nextBtn");


function showQuestion() {

    const question = questions[currentQuestion];

    questionTitle.textContent = question.title;

    questionNumber.textContent =
        `Question ${currentQuestion + 1} of ${questions.length}`;

    const completed = questions.filter(
        q => answers[q.id]
    ).length;

    const percentage = Math.round(
        (completed / questions.length) * 100
    );

    progressPercent.textContent = percentage + "%";

    progressFill.style.width = percentage + "%";

    progressTrack.setAttribute(
        "aria-valuenow",
        percentage
    );

    answerOptions.innerHTML = "";

    errorMessage.textContent = "";

    question.options.forEach(([value, label]) => {

        const option = document.createElement("label");

        option.className = "option";

        const input = document.createElement("input");

        input.type = "radio";
        input.name = question.id;
        input.value = value;

        input.checked = answers[question.id] === value;

        const text = document.createElement("span");

        text.textContent = label;

        if (input.checked) {
            option.classList.add("selected");
        }

        input.addEventListener("change", () => {

            answers[question.id] = value;

            showQuestion();

        });

        option.append(input, text);

        answerOptions.appendChild(option);

    });

    backBtn.disabled = currentQuestion === 0;

    nextBtn.textContent =
        currentQuestion === questions.length - 1
            ? "View My Recommendation"
            : "Next Question →";
}


// NEXT BUTTON
nextBtn.addEventListener("click", () => {

    const question = questions[currentQuestion];

    if (!answers[question.id]) {

        errorMessage.textContent =
            "Please select an answer before continuing.";

        return;
    }

    if (currentQuestion < questions.length - 1) {

        currentQuestion++;

        showQuestion();

    } else {

        const assessmentData = {
            answers: answers,
            date: new Date().toISOString()
        };

        try {

            sessionStorage.setItem(
                "vinyaAssessment",
                JSON.stringify(assessmentData)
            );

            window.location.href = "recommendation.html";

        } catch (error) {

            errorMessage.textContent =
                "Unable to save assessment data in this browser.";

        }
    }
});


// BACK BUTTON
backBtn.addEventListener("click", () => {

    if (currentQuestion > 0) {

        currentQuestion--;

        showQuestion();

    }

});


// INITIALIZE ASSESSMENT
showQuestion();
