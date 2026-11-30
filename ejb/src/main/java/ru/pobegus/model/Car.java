package ru.pobegus.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "car")
public class Car implements Serializable {

    private static final long serialVersionUID = 4L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "brand")
    private String brand;

    @OneToOne
    @JoinColumn(name = "id_body")
    public Body body;

    @OneToOne
    @JoinColumn(name = "id_engine")
    public Engine engine;

    @OneToOne
    @JoinColumn(name = "id_transmission")
    public Transmission transmission;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Body getBody() {
        return body;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public Transmission getTransmission() {
        return transmission;
    }

    public void setTransmission(Transmission transmission) {
        this.transmission = transmission;
    }

    @Override
    public String toString() {
        return "Car {" +
                "id=" + id +
                ", brand='" + brand + '\'' +
                ", " + body +
                ", " + engine +
                ", " + transmission +
                '}';
    }

}
