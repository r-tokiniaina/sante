<%@ page contentType="text/html; charset=UTF-8" %>

<%@ page import="java.util.StringJoiner" %>

<%
String redirection = (String) request.getAttribute("redirection");

if (redirection != null) {
    StringJoiner params = new StringJoiner("&", redirection.contains("?") ? "&" : "?", "");
    request.getAttributeNames()
        .asIterator()
        .forEachRemaining(n -> {
            if (! n.startsWith("jakarta.") && ! n.equals("redirection")) {
                params.add(n + "=" + request.getAttribute(n));
            }
        });

    response.sendRedirect(request.getContextPath() + redirection + params.toString());
}
%>
