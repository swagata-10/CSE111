public class StudentTester{
  public static void main (String args[]){
    CSEStudent.details();
    System.out.println("1--------------");
    CSEStudent s1 =  new CSEStudent("Bob", 23);
    s1.info();
    System.out.println("2--------------");
    CSEStudent s2 =  new CSEStudent("Don", 33);
    s2.info();
    System.out.println("3--------------");
    s1.addLabBasedCourse("CSE220");
    s1.addLabBasedCourse("CSE221");
    System.out.println("4--------------");
    s1.info();
    System.out.println("5--------------");
    CSEStudent.details();
    System.out.println("6--------------");
    s1.addLabBasedCourse("CSE230");
    System.out.println("7--------------");
    s1.info();
    System.out.println("8--------------");
    s2.addLabBasedCourse("CSE110");
    s2.info();
  }
}

class CSEStudent extends Student {
    static String lab[] = {"CSE110", "CSE111", "CSE220", "CSE221"};
    int addedCount = 0;
    static int count = 0;

    CSEStudent(String name, int id) {
        super(name, id);
        count++;
    }

    void addLabBasedCourse(String c) {
        boolean flag = false;
        for (int i = 0; i < lab.length; i++) {
            if (lab[i].equals(c)) {
                flag = true;
                courses += c + " ";
                break;
            } 
        }
        if (!flag) {
            System.out.println("It is not a lab based course!");
        }
    }

    static void details() {
        System.out.println("Total CSE Students: " + count + "\nAvailable Lab Based Courses:");
        for (int i = 0; i < lab.length; i++) {
            System.out.print(lab[i] + " ");
        }
        System.out.println();
    }


}

class Student{
  public String name;
  public int id;
  public String courses = "";
  
  public Student(String n, int i){
    name = n;
    id = i;
  }
  
  public void info(){
    System.out.println("Name: "+name);
    System.out.println("ID: "+id);
    System.out.println("Courses: "+courses);
  }
}
