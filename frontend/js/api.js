const BASE_URL = "http://localhost:8080";

async function getSlots() {
    const res = await fetch(`${BASE_URL}/api/slots`);
    return res.json();
}

async function bookSlot(userId) {
    const res = await fetch(`${BASE_URL}/api/book/${userId}`, {
        method: "POST"
    });
    return res.json();
}

async function registerUser(user) {
    const res = await fetch(`${BASE_URL}/user/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(user)
    });
    return res.json();
}