/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete1;

/**
 *
 * @author juanh
 */
public class Medicamento {
    private Integer codigo;
    private String nombreMedicamento;
    private String usoMedicamento;
    private Integer stock;

    public Medicamento(Integer codigo, String nombreMedicamento, String usoMedicamento, Integer stock) {
        this.codigo = codigo;
        this.nombreMedicamento = nombreMedicamento;
        this.usoMedicamento = usoMedicamento;
        this.stock = stock;
    }

    public Medicamento() {
    }
    

    /**
     * @return the codigo
     */
    public Integer getCodigo() {
        return codigo;
    }

    /**
     * @param codigo the codigo to set
     */
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    /**
     * @return the nombreMedicamento
     */
    public String getNombreMedicamento() {
        return nombreMedicamento;
    }

    /**
     * @param nombreMedicamento the nombreMedicamento to set
     */
    public void setNombreMedicamento(String nombreMedicamento) {
        this.nombreMedicamento = nombreMedicamento;
    }

    /**
     * @return the usoMedicamento
     */
    public String getUsoMedicamento() {
        return usoMedicamento;
    }

    /**
     * @param usoMedicamento the usoMedicamento to set
     */
    public void setUsoMedicamento(String usoMedicamento) {
        this.usoMedicamento = usoMedicamento;
    }

    /**
     * @return the stock
     */
    public Integer getStock() {
        return stock;
    }

    /**
     * @param stock the stock to set
     */
    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public void setnombreMedicamento(String monitor) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
