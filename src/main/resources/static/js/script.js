const button = document.getElementById("slideBtn");

button.addEventListener("click", () => {
    if (button.textContent.trim() === "Log In") {
        button.textContent = "Registrarse";
        button.setAttribute("class", "btn-outline theme-success");
    } else {
        button.textContent = "Log In";
        button.setAttribute("class", "btn-outline theme-primary");
    }
});
