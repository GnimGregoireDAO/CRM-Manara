import { ProfilEnfant } from "../models/page-enfant.model";

export const ENFANTS: ProfilEnfant[] = [
    {
        id: 1,
        nom: "test1",
        prenom: "test1",
        dateNaissance: new Date ('2015-01-01'),
        allergies: "aucun",
        notesMedicales: "ADHD",
        //UTILISATEURS.filter(u => u.id === 1 && u.role === "Parent")
    },
    {
        id: 2,
        nom: "test2",
        prenom: "test2",
        dateNaissance: new Date ('2015-01-02'),
        allergies: "aucun",
        notesMedicales: "aucun",
        //UTILISATEURS.filter(u => u.id === 1 && u.role === "Parent")
    },
] 
