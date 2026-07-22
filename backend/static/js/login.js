const LOGIN_API = "http://localhost:8080/api/auth/login";

document.getElementById("loginForm").addEventListener("submit", async function(e){

    e.preventDefault();

    const email = document.getElementById("email").value;

    const password = document.getElementById("password").value;

    try{

        const response = await fetch(LOGIN_API,{

            method:"POST",

            headers:{
                "Content-Type":"application/json"
            },

            body:JSON.stringify({

                email:email,

                password:password

            })

        });

        const result = await response.text();

        alert(result);

        if(result === "Login Successful"){

            window.location.href = "dashboard.html";

        }

    }
    catch(error){

        console.error(error);

        alert("Unable to connect to server.");

    }

});