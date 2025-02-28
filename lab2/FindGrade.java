public class FindGrade {
    public static void main(String[] args) {
        int grade = Integer.parseInt(args[0]);
        if(grade > 100 || grade < 0){
            System.out.println("Invalid Score");
        } else if(grade >= 90){
            System.out.println("grade is A");
        } else if (grade >= 80) {
            System.out.println("grade is B");
        } else if (grade >= 70) {
            System.out.println("grade is C");
        } else if (grade >= 60) {
            System.out.println("grade is D");
        } else {
            System.out.println("grade is F");
        }
    }
}
