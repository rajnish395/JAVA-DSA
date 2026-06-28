class student {
    int rollno;
    String name;

    student(int r, String n) {
        rollno = r;
        name = n;
    }
    student() {
        rollno = 1;
        name = "Rajnish";
    }

    void display() {
        System.out.println(rollno + " " + name);
    }

    public static void main(String[] args) {
        student s1 = new student(2, "Rajnish");
        student s2 = new student();
        s1.display();
        s2.display();
        }
    }
