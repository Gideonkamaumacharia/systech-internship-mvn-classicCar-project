package com.gideon.jakarta_eeproject;


import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "productlines")
public class ProductLine implements Serializable {

    @Id
    @Column(name = "productLine")
    private String productLine;

    @Column(name = "textDescription", length = 4000)
    private String textDescription;

    @Column(name = "htmlDescription", columnDefinition = "MEDIUMTEXT")
    private String htmlDescription;

    @Lob
    @Column(name = "image")
    private byte[] image;

    // IMPORTANT: JPA requires a no-arg constructor
    public ProductLine() {}

    // Getters and Setters
    public String getProductLine() { return productLine; }
    public void setProductLine(String productLine) { this.productLine = productLine; }

    public String getTextDescription() { return textDescription; }
    public void setTextDescription(String textDescription) { this.textDescription = textDescription; }

    public String getHtmlDescription() { return htmlDescription; }
    public void setHtmlDescription(String htmlDescription) { this.htmlDescription = htmlDescription; }

    public byte[] getImage() { return image; }
    public void setImage(byte[] image) { this.image = image; }
}
