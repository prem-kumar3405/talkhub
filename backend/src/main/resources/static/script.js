// -------------------------------
// RESIZE LEFT PANEL
// -------------------------------

const resizeBar = document.getElementById("resizeBar");
const leftPanel = document.querySelector(".left");

let isResizing = false;
let newWidth = 0;

resizeBar.addEventListener("mousedown", () => {
    isResizing = true;
    document.body.classList.add("resizing");
});

document.addEventListener("mousemove", (e) => {

    if (!isResizing) return;

    newWidth = e.clientX;

    requestAnimationFrame(() => {

        if (newWidth > 200 && newWidth < 600) {
            leftPanel.style.width = newWidth + "px";
        }

    });

});

document.addEventListener("mouseup", () => {

    isResizing = false;
    document.body.classList.remove("resizing");

});


// -------------------------------
// WEBSOCKET CONNECTION
// -------------------------------

let stompClient = null;

function connect() {

    const socket = new SockJS("http://localhost:8080/chat");

    stompClient = Stomp.over(socket);

    stompClient.connect({}, function (frame) {

        console.log("Connected: " + frame);

        const username = localStorage.getItem("username");

        stompClient.subscribe("/topic/messages/" + username, function (message) {

            const msg = JSON.parse(message.body);

            const activeChat = localStorage.getItem("chatUser");

            // show message only if chat is open
            if (msg.sender === activeChat) {
                showMessage(msg);
            }

        });

    });

}

connect();


// -------------------------------
// SEND MESSAGE
// -------------------------------

document.getElementById("messageInput").addEventListener("keypress", function (e) {

    if (e.key === "Enter") {
        sendMessage();
    }

});

document.getElementById("sendBtn").addEventListener("click", sendMessage);


function sendMessage() {

    const input = document.getElementById("messageInput");

    const content = input.value.trim();

    if (content === "") return;

    const sender = localStorage.getItem("username");
    const receiver = localStorage.getItem("chatUser");

    if (!receiver) {
        alert("Select a chat first");
        return;
    }

    const message = {
        sender: sender,
        receiver: receiver,
        content: content
    };

    // send realtime message
    if (stompClient && stompClient.connected) {

        stompClient.send("/app/send", {}, JSON.stringify(message));

        // show message instantly
        showMessage(message);
    }

    input.value = "";
    input.focus();
}


// -------------------------------
// SHOW MESSAGE
// -------------------------------

function showMessage(msg) {

    const sender = localStorage.getItem("username");

    const box = document.getElementById("messages");

    const div = document.createElement("div");

    if (msg.sender === sender) {
        div.className = "message sent";
    } else {
        div.className = "message received";
    }

    div.innerText = msg.content;

    box.appendChild(div);

    // SCROLL TO BOTTOM — this keeps latest message visible
    box.scrollTop = box.scrollHeight;

}