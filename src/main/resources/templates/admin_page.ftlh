<#include "menu.ftlh" />
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>User Management</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }
        .user-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        .user-table th, .user-table td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: left;
        }
        .user-table th {
            background-color: #f8f9fa;
        }
        .user-table tr:nth-child(even) {
            background-color: #f2f2f2;
        }
        .user-table tr:hover {
            background-color: #e9ecef;
        }
        .status-active {
            color: #28a745;
            font-weight: bold;
        }
        .status-blocked {
            color: #dc3545;
            font-weight: bold;
        }
    </style>
</head>
<@menu/>
<body>
<h1>User List</h1>

<#if users?? && users?size gt 0>
    <table class="user-table">
        <thead>
        <tr>
            <th>ID</th>
            <th>First Name</th>
            <th>Last Name</th>
            <th>Email</th>
            <th>Role</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <#list users as item>
            <tr>
                <td>${item.id!''}</td>
                <td>${item.firstName!''}</td>
                <td>${item.secondName!''}</td>
                <td>${item.email!''}</td>
                <td>${item.role!''}</td>
                <td class="<#if item.status?? && item.status == 'ACTIVE'>status-active<#else>status-blocked</#if>">
                    ${item.status!''}
                </td>
                <td>
                    <#if user.id == item.id>

                    <#else>
                        <form action="/adminka/change-user-status/${item.id}" method="post">
                        <#if item.status?? && item.status == 'ACTIVE'> </#if>
                        <button type="submit">
                            <#if item.status?? && item.status == 'ACTIVE'>block<#else>unblock</#if>
                        </button>
                        </form>
                    </#if>

                </td>
            </tr>
        </#list>
        </tbody>
    </table>
<#else>
    <p>No users found.</p>
</#if>
<form action="/logout" method="post">
    <button type="submit">Выйти</button>
</form>
</body>
</html>