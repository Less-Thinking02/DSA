// Question: Non-Static Inner Class – Student & Address

// Create a class Student with the following:

// Fields: name, rollNo.

// An inner class Address with fields: city, state.

// Student should have a method setAddress(city, state) that creates an Address object for the student.

// A method showDetails() should print the student’s name, roll number, and address.

// 👉 Example Output:
// Name: Aniket
// Roll No: 101
// Address: Pune, Maharashtra



class Program1{

    public static void main(String[] args) {
        Student student = new Student("Aniket", 2);
        student.setAddress("Noida", "UP");
        student.showDetails();
    }

}

class Student {
    private String name;
    private int rollNo;
    private Address address;

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void setAddress(String city, String state){ 
        this.address = new Address(city,state);
    }

    void showDetails(){
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Address: " + address.city + ", " + address.state);
    }

    class Address{
        private String city;
        private String state;

        Address(String city, String state){
            this.city = city;
            this.state = state;
        }

    }

}

