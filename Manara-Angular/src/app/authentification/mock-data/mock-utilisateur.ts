
import { Utilisateur } from "../models/utilisateur.model";

export const UTILISATEURS: Utilisateur[] = [ 
    {
        id: 1,
        nom: "yuno",
        prenom: "ball",
        mot_de_passe: "Test1@34",
        photo: "photo.png",
        courriel: "a@gmail.com",
        compte_actif: false,
        compte_verifie: false,
        date_de_creation: new Date(),
        date_de_modification: new Date(),
        role: "Admin"
    },
    {
        id: 2,
        nom: "yunoaa",
        prenom: "ballvv",
        mot_de_passe: "Test1@34",
        photo: "photo.png",
        courriel: "aaav@gmail.com",
        compte_actif: false,
        compte_verifie: false,
        date_de_creation: new Date(),
        date_de_modification: new Date(),
        role: "Admin"
    },
    
]

/*
new Utilisateur(
        1,
        "yuno",
        "ball",
        "Test1@34",
        "photo.png",
        "a@gmail.com",
         false,
        new Date(),
        new Date(),
), new Utilisateur(
        2,
        "yuno",
        "ball",
        "Test1@34",
        "photo.png",
        "a@gmail.com",
         false,
        new Date(),
        new Date(),
)
*/