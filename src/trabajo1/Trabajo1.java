/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajo1;

import Paquete1.Medicamento;

/**
 *
 * @author juanh
 */
public class Trabajo1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Medicamento medicamento=new Medicamento();
        medicamento.setCodigo(10);        
        medicamento.setNombreMedicamento("Paracetamol");
        medicamento.setUsoMedicamento("dolor");
        medicamento.setStock(10);
        
        System.out.println("MEDICAMENTO");
        System.out.println("Codigo= "+medicamento.getCodigo());
        System.out.println("Nombre de medicamento= "+medicamento.getNombreMedicamento());
        System.out.println("Uso del medicamento= "+medicamento.getUsoMedicamento());
        System.out.println("Stock= "+medicamento.getStock());
        
        System.out.println("-------------------------");
        
        Doctor doctor=new Doctor();
        doctor.codigo=1;
        doctor.nombre="Rosa Melano";
        doctor.telefono="2131534";
        doctor.especialidad="Chisme";
        
        System.out.println("DOCTOR");
        System.out.println("Codigo= "+doctor.codigo);
        System.out.println("Nombre= "+doctor.nombre);
        System.out.println("Telefomo= "+doctor.telefono);
        System.out.println("Especialidad= "+doctor.especialidad);
        
    }
    
}
