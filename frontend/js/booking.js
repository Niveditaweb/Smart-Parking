async function handleBooking() {
    const userId = document.getElementById("userId").value;
    const result = await bookSlot(userId);

    alert("Booked Slot: " + result.slot.id);
}