<!DOCTYPE html>
<html>
<head>
    <title>My Notes</title>
</head>
<body>
<div class="header">
    <h1>My Notes</h1>
    <a href="/notes/create">Create New Note</a> |
    <a href="/notes/public">View Public Notes</a> |
    <a href="/">Home</a> |
    <form action="/logout" method="post" style="display: inline;">
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
        <button type="submit">Logout</button>
    </form>
</div>

<#if success??>
    <div class="success">${success}</div>
</#if>

<#if error??>
    <div class="error">${error}</div>
</#if>

<#if notes?size == 0>
    <p>You don't have any notes yet. <a href="/notes/create">Create one!</a></p>
<#else>
    <#list notes as note>
        <div class="note">
            <div class="note-title">${note.title!}</div>
            <div class="note-content">${note.content!}</div>
            <div class="note-meta">
                Created: ${note.createdAt} |
                Status: <#if note.public>Public<#else>Private</#if>
            </div>
            <div class="actions">
                <a href="/notes/${note.id}/edit">Edit</a>
                <form action="/notes/${note.id}/delete" method="post" style="display: inline;">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                    <button type="submit" onclick="return confirm('Are you sure?')">Delete</button>
                </form>
            </div>
        </div>
    </#list>
</#if>
</body>
</html>