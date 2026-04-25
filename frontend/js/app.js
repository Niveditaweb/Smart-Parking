async function loadSlots() {
    const slots = await getSlots();
    const list = document.getElementById("slots");
    list.innerHTML = "";

    slots.forEach(s => {
        const li = document.createElement("li");
        li.innerText = `Slot ${s.id} - ${s.type}`;
        list.appendChild(li);
    });
}