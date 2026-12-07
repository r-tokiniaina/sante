<%@ page contentType="text/html; charset=UTF-8" %>

<%@ page import="app.medicall.entity.Patient" %>
<%@ page import="app.medicall.entity.Sexe" %>
<%@ page import="java.util.List" %>

<%
List<Sexe> sexes = (List<Sexe>) request.getAttribute("sexes");
String action = (String) request.getAttribute("action");
Patient patient = (Patient) request.getAttribute("patient");

String titre = "changement".equals(action) ? "Mise à jour du patient #" + patient.getId() : "Nouveau patient";
String lienRetour = "changement".equals(action) ? "/patients/fiche?id=" + patient.getId() : "/patients";

request.setAttribute("page-title", titre);
request.setAttribute("page-buttons", new String[][] {
    // {type, path, label}
    new String[] {"tertiary", lienRetour, "Retour"},
});
%>

<jsp:include page="../template/page-header.jsp" />

<form method="post" action="#">
    <% if ("changement".equals(action)) { %>
        <input type="hidden" name="patient-id" value="<%= patient.getId() %>">
    <% } %>

    <div class="form-item">
        <label>Nom</label>
        <input type="text" name="patient-nom" value="<%= patient == null ? "" : patient.getNom() %>">
    </div>
    <div class="form-item">
        <label>Prénom</label>
        <input type="text" name="patient-prenom" value="<%= patient == null ? "" : patient.getPrenom() %>">
    </div>
    <div class="form-item">
        <label>Date de naissance</label>
        <input type="date" name="patient-dateNaissance" value="<%= patient == null ? "" : patient.getDateNaissance() %>">
    </div>
    <div class="form-item">
        <label>Lieu de naissance</label>
        <input type="text" name="patient-lieuNaissance" value="<%= patient == null ? "" : patient.getLieuNaissance() %>">
    </div>
    <div class="form-item">
        <label>Sexe</label>
        <select name="patient-sexe-id">
            <% for (Sexe s : sexes) { %>
                <option value="<%= s.getId() %>"
                    <% if (patient != null && patient.getSexe().getId().equals(s.getId())) {
                        out.print("selected");
                    } %>
                ><%= s.getLibelle() %></option>
            <% } %>
        </select>
    </div>
    <button type="submit">Enregistrer</button>
</form>

<jsp:include page="../template/page-footer.jsp" />
