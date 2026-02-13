package entity;

public class Doctor extends Person{
    private Specialization specialization;
    private double consultationFee;
    private int yearsOfExperience;

    public Doctor(String firstName, String lastName, int age, Gender gender, String phoneNumber, String address, Type type, Specialization specialization, double consultationFee, int yearsOfExperience) {
        super(firstName, lastName, age, gender, phoneNumber,address,type);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.yearsOfExperience = yearsOfExperience;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "Person{" +
                "id=" + super.getId()+
                "firstName='" + super.getFirstName() + '\'' +
                ", lastName='" + super.getLastName() + '\'' +
                ", age=" + super.getAge() +
                ", gender=" + super.getGender() +
                ", phoneNumber='" + super.getPhoneNumber() + '\'' +
                ", address='" + super.getAddress() + '\'' + '}'+
                ", specialization='" + specialization + '\'' +
                ", consultationFee=" + consultationFee +
                ", yearsOfExperience=" + yearsOfExperience +
                '}';
    }
}
