let myReimbursements = [];
let allReimbursements = [];
let user = null;
let userID;

async function loadDashboard() {
    user = await getUser();
    userID = await user.userID;


    const managerOnly = document.getElementById("reimbursements-todo");

    let response = await getReimbursement(`/ers/users/${userID}/reimbursements`);
    myReimbursements = await response.json();

    const myStatusFilter = document.getElementById("my-status-filter");
    myStatusFilter.addEventListener("change", applyFilters);

    displayReimbursements(myReimbursements, document.getElementById("my-reimbursements"), user);

    if (user.role === "MANAGER"){
        managerOnly.classList.remove('hidden');

        let response = await getReimbursement("/ers/reimbursements");
        allReimbursements = await response.json();
        console.log(allReimbursements);

        displayReimbursements(allReimbursements, document.getElementById("todo-reimbursements"),user);

        const statusFilter = document.getElementById("status-filter");
        const departmentFilter = document.getElementById("department-filter");

        statusFilter.addEventListener("change", applyFilters);
        departmentFilter.addEventListener("change", applyFilters);
    }

}

function displayReimbursements(reimbursements, container, user) {
    container.innerHTML = "";

   reimbursements.forEach(reimbursement => {
        const card = document.createElement("div");

        card.className = "reimbursement-card";
        card.innerHTML = `
            <div class="card-body">
                
                <p>Amount: $${reimbursement.amount}</p>
                <p>Type: ${reimbursement.type}</p>
                <p>Status: ${reimbursement.status}</p>
            </div>
        `;
        card.addEventListener("click", () => {
            showReimbursementPopup(reimbursement, user);
        })
        container.appendChild(card);
    })
}

async function getReimbursement(url) {
   return await fetch(url, {
        method: "GET",
        credentials: "include"
    });
    if (!response.ok) {
        throw new Error(`HTTP error! Status: ${response.status}`);
        }
    return await response.text();
}

function showReimbursementPopup(reimbursement,user) {
    const popup = document.getElementById("reimbursement-popup");
    let buttons = "";

    const isAuthor = reimbursement.author === user.username;
    const isManager = user.role === "MANAGER";
    const isPending = reimbursement.status === "PENDING";

    if(isAuthor && isPending) {
        buttons += `<button id="edit-button">Edit</button>`;
    }

    if(isManager && isPending && !isAuthor) {
        buttons += `
        <button id="approve-button">Aprove</button>
        <button id="deny-button">Deny</button>
        `
    }
    popup.innerHTML = `
        <div class="modal-content">
            <button class="close-button" id="close-popup">&times</button>
            
            <h2>Reimbursement Details</h2>
            
            <p><strong>Author:</strong>  ${reimbursement.author}</p>
            <p><strong>Amount:</strong> $${reimbursement.amount}</p>
            <p><strong>Type:</strong> ${reimbursement.type}</p>
            <p><strong>Status:</strong> ${reimbursement.status}</p>
            <p><strong>Description:</strong> ${reimbursement.description}</p>
            <p><strong>Resolved By:</strong> ${reimbursement.resolver || "Not resolved"}</p>
            
            <div class="popup-buttons">
                ${buttons}
            </div>
        </div>
    `;
    popup.style.display = "block";

    const editButton = popup.querySelector("#edit-button");
    const approveButton = popup.querySelector("#approve-button");
    const denyButton = popup.querySelector("#deny-button");

    if(editButton) {
        editButton.addEventListener("click", () => {
            showEditForm(reimbursement, user);
        });
    }
    if (approveButton) {
        approveButton.addEventListener("click", () => {
            updateReimbursementStatus(reimbursement.id, "APPROVED");
        })
    }
    if (denyButton) {
        denyButton.addEventListener("click", () => {
            updateReimbursementStatus(reimbursement.id, "DENIED");
        })
    }

    popup.querySelector(".close-button").addEventListener("click", () => {
        popup.innerHTML="";
        popup.style.display = "none";
    });
}

function sectionCollapsibles(){
    const buttons = document.querySelectorAll(".collapse-button");

    buttons.forEach(button => {
        button.addEventListener("click", () => {
            const content = button.nextElementSibling;

            content.classList.toggle("collapsed");
        })
    })
}

async function updateReimbursementStatus(id, status){
    try{
        const response = await fetch(
            `/ers/reimbursements/${id}/${status}`,
            {
                method: "PUT",
                credentials: "include",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    status: "PENDING"
                })
            }
        );
        if (!response.ok) {
            throw new Error(`HTTP error! Status: ${response.status}`);
        }
        console.log("Reimbursement updated successfully");

        document.getElementById("reimbursement-popup").style.display = "none";

        loadDashboard();
    }catch(error){
        console.error("Request failed: ", error);
    }
}

function showEditForm(reimbursement, user){
    const popup = document.getElementById("reimbursement-popup");

    popup.innerHTML = `
        <div class="modal-content">
            <button class="close-button" id="close-popup">&times;</button>

            <h2>Edit Reimbursement</h2>

            <form id="edit-reimbursement-form">

                <label for="edit-amount">Amount</label>
                <input
                    type="number"
                    id="edit-amount"
                    step="0.01"
                    value="${reimbursement.amount}"
                    required
                >

                <label for="edit-type">Type</label>
                <select id="edit-type" required>
                    <option value="TRAVEL">Travel</option>
                    <option value="FOOD">Food</option>
                    <option value="LODGING">Lodging</option>
                    <option value="OTHER">Other</option>
                </select>

                <label for="edit-description">Description</label>
                <textarea
                    id="edit-description"
                    required
                >${reimbursement.description}</textarea>

                <button type="submit">Save</button>
            </form>
        </div>
    `;

    document.getElementById("edit-type").value = reimbursement.type;

    popup.querySelector(".close-button").addEventListener("click", () => {
        popup.innerHTML="";
        popup.style.display = "none";
    });

    document.getElementById("edit-reimbursement-form").addEventListener("submit", (e) => {
        e.preventDefault();

        const data = {
            amount: document.getElementById("edit-amount").value,
            type: document.getElementById("edit-type").value,
            description: document.getElementById("edit-description").value,
        };

        editReimbursement(reimbursement.id, data);
    })
}

async function editReimbursement(id, data){
    try{
        const response = await fetch(
            `/ers/reimbursements/${id}`,
            {
                method: "PUT",
                credentials: "include",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(data)
            }
        );
        if (!response.ok) {
            throw new Error(`HTTP error! Status: ${response.status}`);
        }
        console.log("Reimbursement edited successfully");

        document.getElementById("reimbursement-popup").style.display = "none";

        loadDashboard();
    }catch(error){
        console.error("Request failed: ", error);
    }
}

function filterReimbursements(reimbursements, status, department) {
    return reimbursements.filter(reimbursement => {
        const statusMatch = status === "All" || reimbursement.status === status;
        const departmentMatch = department === "All" || reimbursement.department === department;
        return statusMatch && departmentMatch;
    })
}

function applyFilters(){
    const myStatus = document.getElementById("my-status-filter").value;
    const status = document.getElementById("status-filter").value;
    const department = document.getElementById("department-filter").value;

    const filteredReimbursements = filterReimbursements(allReimbursements, status, department);
    const myFilteredReimbursements = filterReimbursements(myReimbursements, myStatus, "All");

    displayReimbursements(filteredReimbursements, document.getElementById("todo-reimbursements"), user);
    displayReimbursements(myFilteredReimbursements, document.getElementById("my-reimbursements"), user);

}

document.addEventListener("DOMContentLoaded", () => {
    loadDashboard();
    sectionCollapsibles();
});