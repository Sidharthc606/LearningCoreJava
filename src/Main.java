//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Employee employee=new Employee();
        employee.displayEmployeeDetails();


        int i= 9;
        switch (i){
            case 4 :
                System.out.println("Four");
                break;
            case 9 :
                System.out.println("nine");
                break;
            case 10 :
                System.out.println("ten");
                break;
            default:
                System.out.println("does not exists");
                break;

        }

        employee.setName("Sidharth");
        employee.printEmployeeNameNTimes(9);

    }
}