/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugas;

/**
 *
 * @author Mahasiswa
 */
public class Tugas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Student undergrad = new Student(101, "Alice", "alice@school.com");
        
        // Buat objek GraduateStudent
        GraduateStudent gradStudent = new GraduateStudent(
            202, 
            "Bob", 
            "bob@school.com", 
            "Quantum Computing"
        );

        // Tampilkan detail Student
        System.out.println("=== Undergraduate Student ===");
        undergrad.displayDetails();

        System.out.println("\n=== Graduate Student ===");
        gradStudent.displayDetails();

        // Contoh penggunaan getter spesifik
        System.out.println("\nGrad Student Name: " + gradStudent.getName());
        System.out.println("Grad Student Thesis: " + gradStudent.getThesisTopic());
    }
    
}
