const form = document.getElementById("registrationForm");

const setError = (id, message) => {
    document.getElementById(id).textContent = message;
};

const clearErrors = () => {
    document.querySelectorAll(".error").forEach((el) => (el.textContent = ""));
    document.getElementById("successMessage").textContent = "";
};

form.addEventListener("submit", (event) => {
    event.preventDefault();
    clearErrors();

    let isValid = true;

    const fullName = document.getElementById("fullName").value.trim();
    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;
    const confirmPassword = document.getElementById("confirmPassword").value;
    const age = Number(document.getElementById("age").value);
    const dob = document.getElementById("dob").value;
    const gender = document.querySelector('input[name="gender"]:checked');
    const branch = document.getElementById("branch").value;
    const terms = document.getElementById("terms").checked;

    if (fullName.length < 3) {
        setError("nameError", "Name must be at least 3 characters.");
        isValid = false;
    }

    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailPattern.test(email)) {
        setError("emailError", "Enter a valid email address.");
        isValid = false;
    }

    if (password.length < 6) {
        setError("passwordError", "Password must be at least 6 characters.");
        isValid = false;
    }

    if (confirmPassword !== password || confirmPassword === "") {
        setError("confirmPasswordError", "Passwords do not match.");
        isValid = false;
    }

    if (!age || age < 16 || age > 60) {
        setError("ageError", "Age must be between 16 and 60.");
        isValid = false;
    }

    if (!dob) {
        setError("dobError", "Please select your date of birth.");
        isValid = false;
    }

    if (!gender) {
        setError("genderError", "Please select a gender.");
        isValid = false;
    }

    if (branch === "") {
        setError("branchError", "Please select your branch.");
        isValid = false;
    }

    if (!terms) {
        setError("termsError", "You must agree to the terms.");
        isValid = false;
    }

    if (isValid) {
        document.getElementById("successMessage").textContent =
            `Registration successful for ${fullName} (${branch})!`;
        form.reset();
    }
});

form.addEventListener("reset", clearErrors);