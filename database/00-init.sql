create table role(
    id int primary key,
    code varchar(10) unique,
    libelle varchar(50)
);

insert into role(id, code, libelle) values
(1, 'ANONYME', 'Anonyme'),
(2, 'PATIENT', 'Patient'),
(3, 'MEDECIN', 'Médecin');


create table sexe(
    id int primary key,
    libelle varchar(50)
);

insert into sexe(id, libelle) values
(1, 'Masculin'),
(2, 'Féminin');


create table utilisateur(
    id serial primary key,
    login varchar(50) unique,
    mot_de_passe varchar(50),
    id_role int references role(id) on delete cascade
);

create table patient(
    id serial primary key,
    nom varchar(50),
    prenom varchar(50),
    date_naissance date,
    lieu_naissance varchar(50),
    id_sexe int references sexe(id) on delete cascade,
    id_utilisateur int references utilisateur(id) on delete cascade
);
