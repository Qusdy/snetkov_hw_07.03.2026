<!DOCTYPE html>
<html>
<head>
    <title>My Messages</title>
</head>
<body>
<h1>My Messages</h1>
<div>
    <a href="/">Home</a> |
    <a href="/chat">Chat Room</a> |
    <a href="/logout">Logout</a>
</div>

<#if success??>
    <div class="success">${success}</div>
</#if>
<#if error??>
    <div class="error">${error}</div>
</#if>

<div>
    <#if messages?size == 0>
        <p>You haven't sent any messages yet.</p>
    <#else>
        <#list messages as message>
            <div class="message">
                <form action="/chat/${message.id}/delete" method="post" style="display: inline;">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                    <button type="submit" class="delete-btn" onclick="return confirm('Delete this message?')">Delete</button>
                </form>
                <div class="message-time">${message.sentAt!''}</div>
                <div>${message.content!''}</div>
            </div>
        </#list>
    </#if>
</div>
</body>
</html>