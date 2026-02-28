/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MED;

/**
 *
 * @author PC
 */
public class Medicamento {
    private Integer codigo;
    private String nombreMedic;
    private String usoMedic;
    private Integer stock;

    public Medicamento(Integer codigo, String nombreMedic, String usoMedic, Integer stock) {
        this.codigo = codigo;
        this.nombreMedic = nombreMedic;
        this.usoMedic = usoMedic;
        this.stock = stock;
    }

    public Medicamento() {
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public String getNombreMedic() {
        return nombreMedic;
    }

    public void setNombreMedic(String nombreMedic) {
        this.nombreMedic = nombreMedic;
    }

    public String getUsoMedic() {
        return usoMedic;
    }

    public void setUsoMedic(String usoMedic) {
        this.usoMedic = usoMedic;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
    

}
