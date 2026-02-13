package entity;

public class Patient extends Person{

    private String bloodGroup;
    private String medicalHistory;
    private String allergies;

    public Patient(String firstName, String lastName, int age, Gender gender, String phoneNumber, String address,Type type, String bloodGroup, String medicalHistory, String allergies) {
        super(firstName, lastName, age, gender, phoneNumber,address,type);
        this.bloodGroup = bloodGroup;
        this.medicalHistory = medicalHistory;
        this.allergies = allergies;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "Person{" +
                "id=" + super.getId()+
                "firstName='" + super.getFirstName() + '\'' +
                ", lastName='" + super.getLastName() + '\'' +
                ", age=" + super.getAge() +
                ", gender=" + super.getGender() +
                ", phoneNumber='" + super.getPhoneNumber() + '\'' +
                ", address='" + super.getAddress() + '\'' + '}'+
                ", bloodGroup='" + bloodGroup + '\'' +
                ", medicalHistory='" + medicalHistory + '\'' +
                ", allergies='" + allergies + '\'' + '}';
    }
}
