package ru.pobegus.model;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "transmission")
public class Transmission implements Serializable  {

    private static final long serialVersionUID = 3L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "type")
    private String type;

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

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    @Override
    public String toString() {
        return "Transmission {" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", sn='" + sn + '\'' +
                '}';
    }

}
