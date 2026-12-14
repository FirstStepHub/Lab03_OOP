//680610771 Pennueng Tasurin

public class Main {
    public static void main(String[] args){
        Patient jaiD = new Patient(1,"JaiD Jung",2006,3215,3255);
        System.out.println(jaiD.getDetails(2026) + "\n");

        int currentYear = 2026;

        // Test valid patient 5 chain
        Patient validPt = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
        System.out.println(validPt.getDetails(currentYear) + "\n");

        // Test invalid patient
        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
        System.out.println(invalidPt.getDetails(currentYear) + "\n");

        // Test invalid currentYear
        currentYear = 1026;
        System.out.println(validPt.getDetails(currentYear) + "\n");

        // Test valid patient 7 chain
        currentYear = 2026;
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(patient.getDetails(currentYear)+ "\n");
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());

        // Test invalid bloodGroup & empty phoneNumber
        Patient invalidExtraPt = new Patient(1003, "Jane Doe", 1995, 165.0, 55.0, "X", "   ");
        System.out.println("\n" + invalidExtraPt.getDetails(currentYear) + "\n");
    }

}
