<%@ page contentType="text/html; charset=UTF-8" %>

<%
request.setAttribute("page-title", "Connexion");
request.setAttribute("page-buttons", new String[][] {
    // {type, path, label}
    new String[] {"secondary", "/sans-login", "Ne pas se connecter"},
});
%>

<jsp:include page="../template/page-header.jsp" />

<form method="post" action="#">
    <div class="form-item">
        <label>Login</label>
        <input type="text" name="login">
    </div>
    <div class="form-item">
        <label>Mot de passe</label>
        <input type="password" name="motDePasse">
    </div>
    <button type="submit">Se connecter</button>
</form>

<jsp:include page="../template/page-footer.jsp" />
