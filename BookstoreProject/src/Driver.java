class Driver {
    private final String name;
    private final String licenseNumber;
    private final int yearsOfExperience;

    public Driver(String name, String licenseNumber, int yearsOfExperience) {
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.yearsOfExperience = yearsOfExperience;
    }

    public boolean isExperienced() {
        return yearsOfExperience > 5;
    }

    public void displayDriver() {
        System.out.println("Driver: " + name + ", License: " + licenseNumber
                + ", Experience: " + yearsOfExperience + " years, Experienced: " + isExperienced());
    }
}