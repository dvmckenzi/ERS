let reimbursement_data = document.getElementById('reimbursement-form');

if(reimbursement_data){
    reimbursement_data.addEventListener('submit',function (event) {
        event.preventDefault();

        let amountValue = document.getElementById('amount').value;
        let descriptionValue = document.getElementById('description').value;
        let typeValue = document.getElementById('type').value;

        let data ={
            description: descriptionValue,
            amount: amountValue,
            type: typeValue
        }
        submitReimbursement(data,reimbursement_data);
    });

}
async function submitReimbursement(data, reimbursement_data){
    await fetch("http://localhost:8080/ers/reimbursements",{
        method: "POST",
        credentials: "include",
        headers: {
            "Content-Type": "application/json" // Tell server we're sending JSON

        },
        body: JSON.stringify(data) // Convert JS object to JSON string
    })
        .then(response => {
            if (!response.ok) {
                throw new Error(`HTTP error! Status: ${response.status}`);
            }else if(response.ok) {
                return response.text(); // Parse JSON response
            }
        })
        .then(data => {
            console.log("Server response:", data);
        })
        .catch(error => {
            console.error("Request failed:", error);
        });

    // Optionally, reset the form
    if(event)
    {
        event.target.submit();
    }
    reimbursement_data.reset();

}