<#include "menu.ftlh" />
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>welcome</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<@menu/>
<body>
<h1>WELCOME YOU REGISTERED</h1>

<#if user?? && user.role == 'ADMIN'>
    <a href = "/adminka">adminka</a>
</#if>

</body>