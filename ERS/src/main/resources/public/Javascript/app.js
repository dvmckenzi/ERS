/** Get the form element
 *
 *
 * @type {HTMLElement}
 */

let loginForm = document.getElementById('login-form');
let registerForm = document.getElementById('register-form');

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
        const nameValue = document.getElementById('username').value;
        const passwordValue = document.getElementById('pwd1').value;

        // Create javascript object
        let data = {
            username: nameValue,
            password: passwordValue
        }
        login(data, loginForm);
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
        const nameValue = document.getElementById('username').value;
        const firstNameValue = document.getElementById('firstname').value;
        const lastNameValue = document.getElementById('lastname').value;
        const departmentValue = document.getElementById('department').value;
        const roleValue = document.getElementById('role').value;
        const passwordValue = document.getElementById('pwd').value;
        const passwordConfirmValue = document.getElementById('pwd-confirm').value;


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
            const test = JSON.stringify(data, null, 1);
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
    await fetch("http://localhost:8080/ers/users", {
        method: "POST",
        headers: {
            "Content-Type": "application/json" // Tell server we're sending JSON
        },
        body: JSON.stringify(data) // Convert JS object to JSON string
    })
        .then(response => {
            if (!response.ok) {
                throw new Error(`HTTP error! Status: ${response.status}`);
            }else {
                alert("Registration successful! You can now log in.");
                return response.json(); // Parse JSON response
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
    form.reset();
}

/**
 * Login
 *
 *
 */
async function login(data,form) {
    await fetch("http://localhost:8080/ers/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json" // Tell server we're sending JSON
        },
        body: JSON.stringify(data) // Convert JS object to JSON string
    })
        .then(response => {
            if (!response.ok) {
                throw new Error(`HTTP error! Status: ${response.status}`);
            }
            else {
                alert("Login successful!");
                return response.json();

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

