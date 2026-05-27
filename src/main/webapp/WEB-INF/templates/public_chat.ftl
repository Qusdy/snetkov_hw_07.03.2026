<!DOCTYPE html>
<html>
<head>
    <title>Public Chat History</title>
</head>
<body>
<h1>Public Chat History</h1>
<div>
    <a href="/">Home</a> |
    <a href="/login">Login</a>
</div>
<div style="margin: 20px 0;">
    <form action="/chat/public" method="get">
        <input type="text" name="search" placeholder="Search messages..."
               value="${searchKeyword!''}" style="width: 300px; padding: 5px;">
        <button type="submit">Search</button>
        <#if searchKeyword??>
            <a href="/chat/public">Clear</a>
        </#if>
    </form>
</div>
<div>
    <#if searchKeyword??>
        <p>Search results for: <strong>${searchKeyword}</strong> (${messages?size} messages)</p>
    </#if>

    <#if messages?size == 0>
        <p>No messages found.</p>
    <#else>
        <#list messages as message>
            <div style="margin-bottom: 10px; padding: 5px; border-bottom: 1px solid;">
                <div>
                    <strong>${message.authorName!''}</strong>
                    <span style="font-size: 12px">(${message.sentAt!''})</span>
                </div>
                <div>${message.content!''}</div>
            </div>
        </#list>
    </#if>
</div>
</body>
</html>