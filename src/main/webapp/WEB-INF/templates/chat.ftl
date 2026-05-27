<!DOCTYPE html>
<html>
<head>
    <title>Chat Room</title>
</head>
<body>
<h1>Chat Room</h1>
<div>
    <a href="/">Home</a> |
    <a href="/chat/my">My Messages</a> |
    <a href="/logout">Logout</a>
</div>

<div id="messages"></div>
<div>
    <input type="text" id="messageInput" placeholder="Type your message...">
    <button id="sendBtn">Send</button>
</div>

<script src="https://cdn.jsdelivr.net/npm/sockjs-client@1/dist/sockjs.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/@stomp/stompjs@7.0.0/bundles/stomp.umd.js"></script>

<script>
    var stompClient = null;

    function connect() {
        stompClient = new StompJs.Client({
            webSocketFactory: function () {
                return new SockJS('/ws');
            },
            debug: function (str) {
                console.log(str);
            },
            reconnectDelay: 5000,
            heartbeatIncoming: 4000,
            heartbeatOutgoing: 4000
        });

        stompClient.onConnect = function (frame) {
            console.log('Connected: ' + frame);
            stompClient.subscribe('/topic/messages', function (message) {
                showMessage(JSON.parse(message.body));
            });
        };

        stompClient.onStompError = function (frame) {
            console.error('Broker reported error: ' + frame.headers['message']);
            console.error('Additional details: ' + frame.body);
        };

        stompClient.activate();
    }

    function showMessage(message) {
        var messagesDiv = document.getElementById('messages');
        var messageElement = document.createElement('div');
        messageElement.className = 'message';
        messageElement.innerHTML = '<div class="message-author">' + message.authorName +
            ' <span class="message-time">(' + message.sentAt + ')</span></div>' +
            '<div class="message-content">' + escapeHtml(message.content) + '</div>';
        messagesDiv.appendChild(messageElement);
        messagesDiv.scrollTop = messagesDiv.scrollHeight;
    }

    function sendMessage() {
        var input = document.getElementById('messageInput');
        if (input.value && stompClient && stompClient.connected) {
            stompClient.publish({
                destination: '/app/send',
                body: input.value
            });
            input.value = '';
        }
    }

    function escapeHtml(text) {
        var div = document.createElement('div');
        div.appendChild(document.createTextNode(text));
        return div.innerHTML;
    }

    document.getElementById('sendBtn').addEventListener('click', sendMessage);
    document.getElementById('messageInput').addEventListener('keypress', function(e) {
        if (e.key === 'Enter') sendMessage();
    });

    connect();
</script>
</body>
</html>