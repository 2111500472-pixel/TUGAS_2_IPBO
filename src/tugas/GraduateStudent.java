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
public class GraduateStudent extends Student {
    private String thesisTopic;

    public GraduateStudent(int studentId, String name, String email, String thesisTopic) {
        super(studentId, name, email);
        this.thesisTopic = thesisTopic;
    }

    public String getThesisTopic() {
        return thesisTopic;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Thesis Topic: " + thesisTopic);
    }
}
