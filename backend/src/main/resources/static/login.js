function login(){

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    fetch("http://localhost:8080/api/users/login",{

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify({
            email:email,
            password:password
        })

    })

    .then(res => res.json())

    .then(user =>{

        if(user){

            localStorage.setItem("username", user.username);
            localStorage.setItem("userEmail", user.email);

            window.location.href="messenger.html";

        }
        else{
            alert("Invalid email or password");
        }

    });

}