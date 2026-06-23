const searchInput = document.getElementById("searchuser");
const contactList = document.getElementById("contactList");

let originalContacts = contactList.innerHTML;


// SEARCH USERS
searchInput.addEventListener("input", function () {

    const username = this.value.trim();
    const currentUser = localStorage.getItem("username");

    if (username === "") {
        contactList.innerHTML = originalContacts;
        return;
    }

    fetch("http://localhost:8080/search?username=" + encodeURIComponent(username))
        .then(res => res.json())
        .then(data => {

            contactList.innerHTML = "";

            data.forEach(user => {

                const li = document.createElement("li");
                li.className = "contact";

                const displayName =
                    user.username === currentUser
                        ? user.username + " (You)"
                        : user.username;

                li.innerHTML = `
                    <div class="profile"></div>
                    <div class="mess">
                        <div class="name">${displayName}</div>
                        <div class="last">Start chat</div>
                    </div>
                `;

                if (user.username !== currentUser) {
                    li.onclick = function () {
                        openChat(user.username);
                    };
                }

                contactList.appendChild(li);

            });

        });

});


// OPEN CHAT FUNCTION
function openChat(username) {

    document.getElementById("chatName").innerText = username;

    localStorage.setItem("chatUser", username);

    const sender = localStorage.getItem("username");
    const receiver = username;

    const messageBox = document.getElementById("messages");
    messageBox.innerHTML = "";

    fetch(`http://localhost:8080/messages?sender=${sender}&receiver=${receiver}`)
        .then(res => res.json())
        .then(messages => {

            messages.forEach(msg => {

                const div = document.createElement("div");

                if (msg.sender === sender) {
                    div.className = "message sent";
                } else {
                    div.className = "message received";
                }

                div.innerText = msg.content;

                messageBox.appendChild(div);

            });

            messageBox.scrollTop = messageBox.scrollHeight;

        });

}


// LOAD CONTACTS WHEN PAGE LOADS
window.onload = function () {

    const username = localStorage.getItem("username");

    fetch(`http://localhost:8080/contacts?username=${username}`)
        .then(res => res.json())
        .then(users => {

            contactList.innerHTML = "";

            users.forEach(user => {

                const li = document.createElement("li");
                li.className = "contact";

                li.innerHTML = `
                    <div class="profile"></div>
                    <div class="mess">
                        <div class="name">${user.username}</div>
                        <div class="last">Last message</div>
                    </div>
                `;

                li.onclick = function () {
                    openChat(user.username);
                };

                contactList.appendChild(li);

            });

        });

};