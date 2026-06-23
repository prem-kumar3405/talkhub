function register(){

    const username = document.getElementById("name").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    const user = {
        username: username,
        email: email,
        password: password
    };

    fetch("http://localhost:8080/api/users/register", {

        method: "POST",

        headers:{
            "Content-Type":"application/json"
        },

        body: JSON.stringify(user)

    })
    .then(response => response.text())
    .then(data => {

        if(data === "email Already exists"){
            alert("Email already exists. Please use a different email.");
        }
        else{
            alert("Registration successful. Please login.");
            window.location.href = "login.html";
        }

    });

}