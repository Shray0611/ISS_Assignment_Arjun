function showError(msg) {
    document.getElementById("clientError").textContent = msg;
    return false;
}

function validateLoginForm() {
    const user = document.getElementById("loginUser").value.trim();
    const pass = document.getElementById("loginPass").value;
    if (user === "" || pass === "") {
        return showError("Username and password are required.");
    }
    return true;
}

function validateRegisterForm() {
    const user = document.getElementById("regUser").value.trim();
    const pass = document.getElementById("regPass").value;
    const confirm = document.getElementById("regConfirm").value;

    if (user.length < 3) {
        return showError("Username must be at least 3 characters.");
    }
    if (pass.length < 6) {
        return showError("Password must be at least 6 characters.");
    }
    if (pass !== confirm) {
        return showError("Passwords do not match.");
    }
    return true;
}