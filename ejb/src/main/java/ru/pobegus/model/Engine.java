package ru.pobegus.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "engine")
public class Engine implements Serializable {

    private static final long serialVersionUID = 2L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "type")
    private String type;

    @Column(name = "catacity")
    private String capacity;

    @Column(name = "power")
    private String power;

    @Column(name = "sn")
    private String sn;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }

    public String getPower() {
        return power;
    }

    public void setPower(String power) {
        this.power = power;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    @Override
    public String toString() {
        return "Engine {" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", capacity='" + capacity + '\'' +
                ", power='" + power + '\'' +
                ", sn='" + sn + '\'' +
                '}';
    }

}
