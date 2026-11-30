package ma.ensa.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "salle_equipements",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"salle_id", "equipement_id"}
                )
        }
)
public class SalleEquipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "salle_id", nullable = false)
    private Salle salle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "equipement_id", nullable = false)
    private Equipement equipement;

    @Column(nullable = false)
    private int quantite = 1;

    public SalleEquipement() {
    }

    public SalleEquipement(Salle salle, Equipement equipement, int quantite) {
        this.salle = salle;
        this.equipement = equipement;
        this.quantite = quantite;
    }

    // Getters et Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    public Equipement getEquipement() {
        return equipement;
    }

    public void setEquipement(Equipement equipement) {
        this.equipement = equipement;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}