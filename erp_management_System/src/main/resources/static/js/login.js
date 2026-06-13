function login() {

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    fetch("http://localhost:8080/api/users/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            email: email,
            password: password
        })
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Invalid Login");
        }
        return response.json();
    })
    .then(user => {

        if (!user) {
            alert("Invalid Credentials");
            return;
        }

        localStorage.setItem(
            "loggedInUser",
            JSON.stringify(user)
        );

        alert("Login Successful");

        window.location.href = "../../dashboard.html";
    })
    .catch(error => {
        console.log(error);
        alert("Invalid Email or Password");
    });
}