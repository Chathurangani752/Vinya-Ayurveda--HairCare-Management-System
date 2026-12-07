
const routineTitle = document.getElementById("routineTitle");
const routineDescription = document.getElementById("routineDescription");
const recommendationReason = document.getElementById("recommendationReason");
const routineSteps = document.getElementById("routineSteps");
const profileSummary = document.getElementById("profileSummary");
const saveBtn = document.getElementById("saveBtn");
const saveMessage = document.getElementById("saveMessage");

const rawData = sessionStorage.getItem("vinyaAssessment");

let assessment = null;

try {
    assessment = rawData ? JSON.parse(rawData) : null;
} catch (error) {
    assessment = null;
}


// PROFILE LABELS
const labels = {
    scalp: "Scalp Condition",
    hair: "Hair Type",
    concern: "Main Concern",
    goal: "Hair-Care Goal",
    washing: "Washing Frequency",
    symptoms: "Concerning Symptoms"
};


// ANSWER LABELS
const answerLabels = {
    dry: "Dry or flaky",
    oily: "Oily",
    sensitive: "Sensitive",
    normal: "Normal",

    straight: "Straight",
    wavy: "Wavy",
    curly: "Curly",
    coily: "Coily",

    dryness: "Dryness",
    oiliness: "Excess oil",
    breakage: "Hair breakage",
    none: "General maintenance",

    moisture: "Improve moisture",
    cleanse: "Maintain a clean scalp",
    strength: "Support gentle hair care",
    balance: "Maintain a balanced routine",

    daily: "Daily",
    few: "A few times a week",
    weekly: "Once a week",
    less: "Less often",

    yes: "Yes",
    no: "No",
    unsure: "Not sure"
};


// RECOMMENDATION GENERATION
function generateRecommendation(answers) {

    if (
        answers.symptoms === "yes" ||
        answers.symptoms === "unsure"
    ) {

        return {
            title: "Professional-Care Guidance",

            description:
                "Consider obtaining advice from a qualified professional before selecting a new routine.",

            reason:
                "You reported persistent, concerning, or uncertain scalp symptoms. A hair-care questionnaire cannot diagnose medical conditions.",

            steps: [
                "Consult an appropriate qualified healthcare professional.",
                "Avoid treating this assessment as a medical diagnosis.",
                "Review any product instructions before using new products."
            ]
        };
    }


    if (answers.scalp === "sensitive") {

        return {
            title: "Gentle Hair-Care Guidance",

            description:
                "A cautious approach may be appropriate for your reported scalp sensitivity.",

            reason:
                "You selected a sensitive scalp. Product suitability cannot be confirmed by this demonstration questionnaire.",

            steps: [
                "Review the ingredients and warnings on each product.",
                "Follow the manufacturer's approved usage instructions.",
                "Discontinue a product if irritation occurs."
            ]
        };
    }


    if (
        answers.scalp === "dry" ||
        answers.concern === "dryness" ||
        answers.goal === "moisture"
    ) {

        return {
            title: "Hair Oil + Shampoo Bar Routine",

            description:
                "A combined hair oil and shampoo bar routine may align with your stated hair-care goals.",

            reason:
                "Your answers indicate scalp dryness, hair dryness, or a goal of improving moisture.",

            steps: [
                "Use Vinya Ayurveda hair oil according to its approved product instructions.",
                "Cleanse using the shampoo bar as directed.",
                "Observe your hair and scalp response.",
                "Discontinue use if irritation occurs."
            ]
        };
    }


    if (
        answers.scalp === "oily" ||
        answers.concern === "oiliness" ||
        answers.goal === "cleanse"
    ) {

        return {
            title: "Shampoo Bar Routine",

            description:
                "A simple shampoo bar routine may suit your stated cleansing goals.",

            reason:
                "Your responses indicate an oily scalp, excess oil, or a preference for scalp cleansing.",

            steps: [
                "Use the shampoo bar according to approved instructions.",
                "Choose a washing frequency appropriate to your comfort and the product directions.",
                "Monitor your scalp response.",
                "Stop using the product if irritation occurs."
            ]
        };
    }


    return {
        title: "Hair Oil Routine",

        description:
            "A simple hair oil routine may align with your general hair-care goals.",

        reason:
            "Your responses did not indicate a particular dryness or cleansing priority. The demonstration rules selected a general hair oil option.",

        steps: [
            "Review the approved Vinya Ayurveda hair oil instructions.",
            "Use the product only as directed.",
            "Observe your hair and scalp response.",
            "Discontinue use if irritation occurs."
        ]
    };

}


// DISPLAY RECOMMENDATION
function displayRecommendation(result) {

    routineTitle.textContent = result.title;

    routineDescription.textContent = result.description;

    recommendationReason.textContent = result.reason;

    routineSteps.innerHTML = "";

    result.steps.forEach(step => {

        const li = document.createElement("li");

        li.textContent = step;

        routineSteps.appendChild(li);

    });

}


// DISPLAY PROFILE
function displayProfile(answers) {

    profileSummary.innerHTML = "";

    Object.keys(labels).forEach(key => {

        const item = document.createElement("div");

        item.className = "summary-item";

        const heading = document.createElement("strong");

        heading.textContent = labels[key];

        const value = document.createElement("span");

        value.textContent =
            answerLabels[answers[key]] ||
            answers[key] ||
            "Not provided";

        item.append(heading, value);

        profileSummary.appendChild(item);

    });

}


// VALIDATE ASSESSMENT DATA
const validOptions = {

    scalp: ["dry", "oily", "sensitive", "normal"],

    hair: ["straight", "wavy", "curly", "coily"],

    concern: ["dryness", "oiliness", "breakage", "none"],

    goal: ["moisture", "cleanse", "strength", "balance"],

    washing: ["daily", "few", "weekly", "less"],

    symptoms: ["yes", "no", "unsure"]

};


const isValidAssessment =
    assessment &&
    assessment.answers &&
    Object.entries(validOptions).every(
        ([key, options]) =>
            options.includes(assessment.answers[key])
    );


// DISPLAY RESULTS
if (!isValidAssessment) {

    routineTitle.textContent = "Assessment Not Found";

    routineDescription.textContent =
        "Please complete the hair and scalp assessment first.";

    recommendationReason.textContent =
        "A completed assessment is required to generate a recommendation.";

    routineSteps.innerHTML = "";

    saveBtn.disabled = true;

} else {

    const answers = assessment.answers;

    const result = generateRecommendation(answers);

    displayRecommendation(result);

    displayProfile(answers);


    // SAVE ROUTINE BUTTON
    saveBtn.addEventListener("click", () => {

        try {

            const saved = JSON.parse(
                localStorage.getItem("vinyaDemoResults") || "[]"
            );

            if (!Array.isArray(saved)) {
                throw new Error("Invalid saved history");
            }

            saved.push({

                date: assessment.date,

                answers: answers,

                recommendation: result

            });

            localStorage.setItem(
                "vinyaDemoResults",
                JSON.stringify(saved)
            );

            saveMessage.textContent =
                "Your routine has been saved in this browser for demonstration purposes.";

            saveBtn.disabled = true;

        } catch (error) {

            saveMessage.textContent =
                "Unable to save your routine in this browser.";

        }

    });

}
