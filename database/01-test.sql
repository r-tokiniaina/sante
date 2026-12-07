insert into utilisateur(login, mot_de_passe, id_role) values
('alice', '1234', 2),
('bob', '1234', 2),
('carlos', '1234', 3);


insert into patient(nom, prenom, date_naissance, lieu_naissance, id_sexe, id_utilisateur) values
('Rabe', 'Alice', '2000-01-01', 'Toamasina', 2, 1),
('Rakoto', 'Bob', '2002-06-01', 'Antananarivo', 1, 2);
