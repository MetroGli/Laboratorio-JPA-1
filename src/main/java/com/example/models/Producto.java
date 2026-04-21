/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.models;
import com.sun.istack.NotNull;
import java.io.Serializable;
import java.util.Calendar;
import javax.persistence.*;
import static javax.persistence.CascadeType.ALL;
/**
 *
 * @author duvan
 */


@Entity
public class Producto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotNull
    @Column(name="created_at", updatable=false)
    @Temporal(TemporalType.DATE)
    private Calendar createdAt;

    @NotNull
    @Column(name="updated_at")
    @Temporal(TemporalType.DATE)
    private Calendar updatedAt;

    private String name;
    private Double price;
    private String description;

    @ManyToOne(cascade=ALL)
    private Competitor competitor;

    public Producto(){}

    @PrePersist
    private void creationTimestamp(){
        this.createdAt = this.updatedAt = Calendar.getInstance();
    }

    @PreUpdate
    private void updateTimestamp(){
        this.updatedAt = Calendar.getInstance();
    }

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }

    public String getName(){ return name; }
    public void setName(String name){ this.name=name; }

    public Double getPrice(){ return price; }
    public void setPrice(Double price){ this.price=price; }

    public String getDescription(){ return description; }
    public void setDescription(String description){ this.description=description; }

    public Competitor getCompetitor(){ return competitor; }
    public void setCompetitor(Competitor competitor){ this.competitor=competitor; }
}