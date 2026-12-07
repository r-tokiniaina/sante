<%@ page contentType="text/html; charset=UTF-8" %>

<%@ page import="app.medicall.entity.Patient" %>
<%@ page import="java.util.List" %>

<%
List<Patient> patients = (List<Patient>) request.getAttribute("patients");

request.setAttribute("page-title", "Patients");
request.setAttribute("page-buttons", new String[][] {
    // {type, path, label}
    new String[] {"tertiary", "/logout", "Se déconnecter"},
    new String[] {"primary", "/patients/nouveau", "Nouveau patient"},
});
%>

<jsp:include page="../template/page-header.jsp" />

<div class="table-container">
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Date de naissance</th>
                <th>Lieu de naissance</th>
                <th>Sexe</th>
            </tr>
        </thead>
        <tbody>
            <% for (Patient p : patients) { %>
                <tr>
                    <td>
                        <a href="<%= request.getContextPath() %>/patients/fiche?id=<%= p.getId() %>" class="button">
                            #<%= p.getId() %>
                        </a>
                    </td>
                    <td><%= p.getNom() %></td>
                    <td><%= p.getPrenom() %></td>
                    <td><%= p.getDateNaissance() %></td>
                    <td><%= p.getLieuNaissance() %></td>
                    <td><%= p.getSexe().getLibelle() %></td>
                </tr>
            <% } %>
        </tbody>
    </table>
</div>

<jsp:include page="../template/page-footer.jsp" />
