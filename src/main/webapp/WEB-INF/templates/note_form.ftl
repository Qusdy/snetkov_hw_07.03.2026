<!DOCTYPE html>
<html>
<head>
    <title><#if note.id??>Edit Note<#else>Create Note</#if></title>
</head>
<body>
<div class="header">
    <h1><#if note.id??>Edit Note<#else>Create New Note</#if></h1>
    <a href="/notes">Back to My Notes</a>
</div>

<form method="post">
    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
    <div class="form-group">
        <label for="title">Title:</label>
        <input type="text" id="title" name="title" value="${note.title!}" required>
    </div>

    <div class="form-group">
        <label for="content">Content:</label>
        <textarea id="content" name="content">${note.content!}</textarea>
    </div>

    <div class="form-group">
        <input type="checkbox" id="isPublic" name="public" <#if note.public?? && note.public>checked</#if>>
        <label for="isPublic" style="display: inline;">Make this note public</label>
    </div>

    <button type="submit">Save</button>
</form>
</body>
</html>