// script.js
const API_URL = "http://localhost:8080/api/tables";

window.onload = function () {
  loadTables();
};

function renderTable(tables) {
  const tbody = document.getElementById("tableBody");
  tbody.innerHTML = "";
  tables.forEach((t) => {
    const row = document.createElement("tr");
    row.innerHTML = `
      <td>${t.tableId}</td>
      <td>${t.tableNumber}</td>
      <td>${t.seatingCapacity}</td>
      <td>${t.tableType || "-"}</td>
      <td>${t.floorNumber}</td>
      <td>${t.availabilityStatus || "-"}</td>
      <td>${t.reservationDate || "-"}</td>
      <td>
        <button class="edit" onclick="editTable(${t.tableId})">Edit</button>
        <button class="danger" onclick="deleteTable(${t.tableId})">Delete</button>
      </td>
    `;
    tbody.appendChild(row);
  });
}

async function loadTables() {
  const res = await fetch(API_URL);
  const data = await res.json();
  renderTable(data);
}

async function getById() {
  const id = document.getElementById("searchId").value;
  if (!id) return;
  const res = await fetch(`${API_URL}/${id}`);
  const data = await res.json();
  renderTable([data]);
}

document.getElementById("tableForm").addEventListener("submit", async function (e) {
  e.preventDefault();
  const id = document.getElementById("tableId").value;
  const table = {
    tableNumber: document.getElementById("tableNumber").value,
    seatingCapacity: parseInt(document.getElementById("seatingCapacity").value),
    tableType: document.getElementById("tableType").value,
    floorNumber: parseInt(document.getElementById("floorNumber").value),
    availabilityStatus: document.getElementById("availabilityStatus").value,
    reservationDate: document.getElementById("reservationDate").value || null
  };
  if (id) {
    await fetch(`${API_URL}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(table)
    });
  } else {
    await fetch(API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(table)
    });
  }
  resetForm();
  loadTables();
});

async function editTable(id) {
  const res = await fetch(`${API_URL}/${id}`);
  const t = await res.json();
  document.getElementById("tableId").value = t.tableId;
  document.getElementById("tableNumber").value = t.tableNumber;
  document.getElementById("seatingCapacity").value = t.seatingCapacity;
  document.getElementById("tableType").value = t.tableType || "";
  document.getElementById("floorNumber").value = t.floorNumber;
  document.getElementById("availabilityStatus").value = t.availabilityStatus || "";
  document.getElementById("reservationDate").value = t.reservationDate || "";
  document.getElementById("formTitle").innerText = "Update Table";
  document.getElementById("submitBtn").innerText = "Update";
}

async function deleteTable(id) {
  await fetch(`${API_URL}/${id}`, { method: "DELETE" });
  loadTables();
}

function resetForm() {
  document.getElementById("tableForm").reset();
  document.getElementById("tableId").value = "";
  document.getElementById("formTitle").innerText = "Add New Table";
  document.getElementById("submitBtn").innerText = "Save Table";
}