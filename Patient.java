//680610771 Pennueng Tasurin

        public class Patient {
        private int id;        // patient's ID
        private String name;   // patient's full name
        private int birthYear; // patient's year of birth (CE)
        private double height; // patient's height in centimeters
        private double weight; // patient's weight in kilograms
        private String bloodGroup; // patient's bloodGroup in ABO + Rh
        private String phoneNumber; // patient's phoneNumber


    private boolean validateNameLength(String name){
            return (name != null && name.length() <=30); // less than 30 car and make sure name != null.
        }

    private boolean validateBloodGroup(String bloodGroup) {
        if (bloodGroup == null) return false;
        String bloodGroupType = bloodGroup.trim().toUpperCase();
            return  bloodGroupType.equals("A+") || bloodGroupType.equals("A-") || //RH Type
                    bloodGroupType.equals("B+") || bloodGroupType.equals("B-") || //RH Type
                    bloodGroupType.equals("AB+") || bloodGroupType.equals("AB-") || //RH Type
                    bloodGroupType.equals("O+") || bloodGroupType.equals("O-") || //RH Type
                    bloodGroupType.equals("A") || bloodGroupType.equals("B") || bloodGroupType.equals("AB") || bloodGroupType.equals("O"); //ABO Type
        }


        public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
            this.id = id;
            if (validateNameLength(name))
                this.name = name;
            else
                this.name = "Unknown";
            if (birthYear >= 1900 && birthYear <= 2026) // this year 2026
                this.birthYear = birthYear;
            else
                this.birthYear = 2000;
            if (30 <= height && height <= 300 ) // Thai range 30-300 cm
                this.height = height;
            else
                this.height = 160; // average Thai
            if (0.5 <= weight && weight <= 500 ) // Thai range 0.5-500 kg
                this.weight = weight;
            else
                this.weight = 60; // average Thai
            if (validateBloodGroup(bloodGroup))
                this.bloodGroup = bloodGroup.trim().toUpperCase(); // Trim space and turn to uppercase
            else
                this.bloodGroup = "Unknown";

            if (phoneNumber != null && !phoneNumber.trim().isEmpty())
                this.phoneNumber = phoneNumber.trim(); // Trim space and accepts phone numbers of any length
            else
                this.phoneNumber = "Unknown";
        }

        public Patient(int id, String name, int birthYear, double height, double weight) {
            this(id, name, birthYear, height, weight, "Unknown", "Unknown");
        }

        public Patient(){
            this(999,"Unknown",2026,160,60);
        }

        public int getId() {
            return id;
        }
        public String getName() {
            return name;

        }
        public int getBirthYear() {
            return birthYear;
        }
        public double getHeight() {
            return height;
        }
        public double getWeight() {
            return weight;
        }
        public String getBloodGroup() {
            return bloodGroup;
        }
        public String getPhoneNumber() {
            return phoneNumber;
        }

        public int getAge(int currentYear){
            if (currentYear >= this.birthYear)
                return currentYear - this.birthYear;
            return -1; // for future and marked for "high attention"
        }

        public double getBMI() {
            double heightInMeters = this.height / 100.0; // convert cm to m
            return this.weight / (heightInMeters * heightInMeters); // Calculate BMI
    }

        public String getDetails(int currentYear) {
            return "Patient Name: " + name + "\n" +
                    "Patient Age: " + getAge(currentYear) + "\n" +
                    "Patient Height (cm): " + height + "\n" +
                    "Patient Weight (kg): " + weight + "\n" +
                    "Patient Blood Group: " + bloodGroup + "\n" +
                    "Patient Phone Number: " + phoneNumber + "\n" +
                    "Patient BMI: " + String.format("%.2f", getBMI());
        }

    }