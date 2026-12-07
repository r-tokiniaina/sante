<%@ page contentType="text/html; charset=UTF-8" %>

<%
Exception error = (Exception) request.getAttribute("error");

if (error != null) {
    out.println(error);
}
%>
