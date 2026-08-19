/** Get the form element
 *
 *
 * @type {HTMLElement}
 */

let loginForm = document.getElementById('login-form');
let registerForm = document.getElementById('register-form');
let nameValue;
let passwordValue;
/** Attach login submit event listener
 *
 *
 *
 */
if(loginForm) {
    loginForm.addEventListener('submit', function (event) {
        // Prevent the default form submission (page reload)
        event.preventDefault();

        // Get form data safely
        nameValue = document.getElementById('username').value;
        passwordValue = document.getElementById('pwd1').value;
        //let encoded = btoa(nameValue+":"+passwordValue);

        login(loginForm);
    });
}
/** Attach register submit event listener
 *
 *
 *
 */
if(registerForm) {
    registerForm.addEventListener('submit', function (event) {
        // Prevent the default form submission (page reload)
        event.preventDefault();

        // Get form data safely
        let nameValue = document.getElementById('username').value;
        let firstNameValue = document.getElementById('firstname').value;
        let lastNameValue = document.getElementById('lastname').value;
        let departmentValue = document.getElementById('department').value;
        let roleValue = document.getElementById('role').value;
        let passwordValue = document.getElementById('pwd').value;
        let passwordConfirmValue = document.getElementById('pwd-confirm').value;
        passwordValue = btoa(nameValue+":"+passwordValue);
        passwordConfirmValue = btoa(nameValue+":"+passwordConfirmValue);

        // Create javascript object
        let data = {
            username: nameValue,
            firstName: firstNameValue,
            lastName: lastNameValue,
            department: departmentValue,
            role: roleValue,
            password: passwordValue
        }
        if (passwordValue !== passwordConfirmValue) {
            alert("Passwords do not match!");
        } else {
            let test = JSON.stringify(data, null, 1);

            register(data, registerForm);
        }

    });
}

/**Send POST request with JSON body
 *
 *
 * @param data
 * @param form
 * @returns {Promise<void>}
 */
async function register(data,form) {

    let formInfo = await fetch("http://localhost:8080/ers/users", {
        method: "POST",
        credentials: "include",
        headers: {
            "Content-Type": "application/json" // Tell server we're sending JSON
        },
        body: JSON.stringify(data) // Convert JS object to JSON string
    })
        .then(response => {
            if (!response.ok) {
                throw new Error(`HTTP error! Status: ${response.status} `);
            }
            else {
                    return response.json();
                }

        })
        .then(data => {
            alert(data);
            console.log("Server response:", data);
        })
        .catch(error => {
            alert("registration unsuccessful"+ error);
            console.error("Request failed:", error);
        });

    // Optionally, reset the form
    if(event)
    {
        event.target.submit();
    }
    form.reset();
}

/**
 * Login
 *
 *
 */
async function login(form) {
    data2 ={username: nameValue};
    await fetch("http://localhost:8080/login", {
        method: "POST",
        credentials: "include",
        headers: {
            "Authorization":`${btoa(nameValue+":"+passwordValue)}`,
            "Content-Type": "application/json" // Tell server we're sending JSON
        },
        body: JSON.stringify(data2) // Convert JS object to JSON string
    })
        .then(response => {

            if (!response.ok) {
                if(response.status === 500)
                {
                    alert("username not found");
                    throw new Error(`HTTP error! Status: ${response.status}`);
                }
                else if(response.status === 401)
                {
                    alert("incorrect password");
                    throw new Error(`HTTP error! Status: ${response.status}`);
                }else if(response.status === 404)
                {
                    alert("incorrect password");
                    throw new Error(`HTTP error! Status: ${response.status}`);
                }
                else {
                    throw new Error(`HTTP error! Status: ${response.status}`);
                }
            }
            else{
                window.location.href = "dashboard.html";
            }// Parse JSON response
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
    form.reset();
}

