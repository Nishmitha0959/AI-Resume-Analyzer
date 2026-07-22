const SIGNUP_API = "http://localhost:8080/api/auth/signup";

document.getElementById("signupForm").addEventListener("submit", async function(e){

    e.preventDefault();

    const fullName = document.getElementById("fullName").value;

    const email = document.getElementById("email").value;

    const password = document.getElementById("password").value;

    try{

        const response = await fetch(SIGNUP_API,{

            method:"POST",

            headers:{

                "Content-Type":"application/json"

            },

            body:JSON.stringify({

                fullName:fullName,

                email:email,

                password:password

            })

        });

        const result = await response.text();

        alert(result);

        if(result === "Registration Successful"){

            window.location.href = "login.html";

        }

    }
    catch(error){

        console.error(error);

        alert("Unable to connect to server.");

    }

});