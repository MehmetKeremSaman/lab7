public  class Student{
        String name;
        int age;
        String major;

    public Student() {
        name = "Varsayılan";
        age = 0;
        major="Student";

        }
 public Student(String n,int a,String m){

     name=n;
     age=a;
     major=m;
 }
        public void printStudentInfo(){
            System.out.println("Student name:  " + name );
            System.out.println("Student age: " + age);
           System.out.println("Student major: " + major);
        }

    }

