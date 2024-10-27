var ws;

function connect() {
    var username = document.getElementById("username").value;
    var wsserver = document.getElementById("wsserver").value;
    var entranceMessage = document.getElementById("entranceMsg").value; // Get entrance message
    var url = wsserver + username;

    ws = new WebSocket(url);

    ws.onmessage = function(event) {
        console.log(event.data);
        var log = document.getElementById("log");
        log.innerHTML += "message from server: " + event.data + "\n";
    };

    ws.onopen = function(event) {
        var log = document.getElementById("log");
        log.innerHTML += "Connected to " + event.currentTarget.url + "\n";
        // Send entrance message upon connection
        if (entranceMessage) {
            ws.send(username + " joined: " + entranceMessage);
        }
    };
}

function send() {
    var content = document.getElementById("msg").value;
    ws.send(content);
}

function sendEntranceMsg() {
    var entranceContent = document.getElementById("entranceMsg").value;
    if (entranceContent) {
        ws.send(entranceContent);
        document.getElementById("entranceMsg").value = ""; // Clear the input field
    }
}
