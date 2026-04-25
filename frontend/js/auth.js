async function register() {
    const user = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        role: "STUDENT"
    };

    const res = await registerUser(user);
    alert("Registered ID: " + res.id);
}