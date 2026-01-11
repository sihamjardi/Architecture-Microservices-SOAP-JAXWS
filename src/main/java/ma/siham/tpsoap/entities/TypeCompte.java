package ma.siham.tpsoap.entities;


import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;

// Cette énumération définit les types de comptes bancaires disponibles
@XmlType(name = "TypeCompte")
@XmlEnum
public enum TypeCompte {
    COURANT,  // Compte courant classique
    EPARGNE   // Compte d'épargne
}
