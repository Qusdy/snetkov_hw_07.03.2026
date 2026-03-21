<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Public Notes</title>
</head>
<body>
<div class="header">
    <h1>Public Notes</h1>
    <a href="/" class="btn">Home</a>
    <a href="/login" class="btn">Login</a>
</div>

<#if notes?size == 0>
    <p>No public notes yet.</p>
<#else>
    <#list notes as note>
        <div class="note">
            <div class="note-title">${note.title!}</div>
            <div class="note-content">${note.content!}</div>
            <div class="note-meta">
                <#if note.authorName??>By ${note.authorName} | </#if>
                ${note.createdAt!}
            </div>
        </div>
    </#list>
</#if>
</body>
</html>