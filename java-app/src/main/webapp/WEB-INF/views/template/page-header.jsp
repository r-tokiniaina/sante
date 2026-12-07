<%@ page contentType="text/html; charset=UTF-8" %>

<%
String title = (String) request.getAttribute("page-title");
String[][] buttons = (String[][]) request.getAttribute("page-buttons"); // {type, path, label}
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/static/css/style.css">
    <title>Medicall - <%= title %></title>
</head>
<body>
    <div class="content">
        <div class="content-header">
            <div class="left">
                <h1><%= title %></h1>
            </div>
            <div class="right">
                <% for (String[] button : buttons) { %>
                    <a class="button button-<%= button[0] %>"
                            href="<%= request.getContextPath() + button[1] %>">
                        <%= button[2] %>
                    </a>
                <% } %>
            </div>
        </div>
        <div class="content-message">
            <% for (String type : new String[] {"success", "warning", "error"}) { %>
                <% if (request.getAttribute(type) != null) { %>
                    <div class="<%= type %>">
                        <p><%= request.getAttribute(type) %></p>
                    </div>
                <% } else if (request.getParameter(type) != null) { %>
                    <div class="<%= type %>">
                        <p><%= request.getParameter(type) %></p>
                    </div>
                <% } %>
            <% } %>
        </div>
