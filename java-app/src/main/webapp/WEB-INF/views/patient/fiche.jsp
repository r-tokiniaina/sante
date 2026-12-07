<%@ page contentType="text/html; charset=UTF-8" %>

<%@ page import="app.medicall.entity.Patient" %>
<%@ page import="app.medicall.service.PropertyService" %>

<%
Patient patient = (Patient) request.getAttribute("patient");

request.setAttribute("page-title", "Patient #" + patient.getId());
request.setAttribute("page-buttons", new String[][] {
    // {type, path, label}
    new String[] {"tertiary", "/patients", "Retour"},
    new String[] {"secondary", "/patients/changement?id=" + patient.getId(), "Modifier"},
    new String[] {"danger", "/patients/suppression?id=" + patient.getId(), "Supprimer"},
});
%>

<jsp:include page="../template/page-header.jsp" />

<div class="fiche-grid">
    <div class="fiche-field">
        <label>ID</label>
        <span>#<%= patient.getId() %></span>
    </div>

    <div class="fiche-field">
        <label>Nom</label>
        <span><%= patient.getNom() %></span>
    </div>

    <div class="fiche-field">
        <label>Prénom</label>
        <span><%= patient.getPrenom() %></span>
    </div>

    <div class="fiche-field">
        <label>Date de naissance</label>
        <span><%= patient.getDateNaissance() %></span>
    </div>

    <div class="fiche-field">
        <label>Lieu de naissance</label>
        <span><%= patient.getLieuNaissance() %></span>
    </div>

    <div class="fiche-field">
        <label>Sexe</label>
        <span><%= patient.getSexe().getLibelle() %></span>
    </div>
</div>

<jsp:include page="../template/page-footer.jsp" />
