
    abstract class Employee
    {
        int employeeID;
        String employeeName;
        double employeeSalary;
        String employeeDesignation;
       public abstract void netSalary(int employeeID, String employeeName,double employeeSalary,String employeeDesignation);
        public void show() {
            System.out.println(employeeID + ":"+ employeeName+":"+employeeDesignation+":"+employeeSalary);
        }
    }
    class Driver extends Employee
    {
        @Override
        public void netSalary(int employeeID, String employeeName, double employeeSalary, String employeeDesignation) {
            this.employeeSalary = 5.5 * employeeSalary;
            this.employeeID = employeeID;
            this.employeeName = employeeName;
            this.employeeDesignation = employeeDesignation;
        }
        @Override
        public void show() {
            System.out.println(employeeID + ":"+ employeeName+":"+employeeDesignation+":"+employeeSalary);
        }
    }
    class Clerk extends Employee
    {

        @Override
        public void netSalary(int employeeID, String employeeName, double employeeSalary, String employeeDesignation) {
        this.employeeSalary = 3.5 * employeeSalary;
            this.employeeID = employeeID;
            this.employeeName = employeeName;
            this.employeeDesignation = employeeDesignation;
        }
    @Override
        public void show() {
            System.out.println(employeeID + ":"+ employeeName+":"+employeeDesignation+":"+employeeSalary);
        }
    }
    class Number_3 {
    public static void main(String[] args)
    {
       Driver d = new Driver();
       Clerk c = new Clerk();
       d.netSalary(1,"Supraja K",300.50,"Associate Engineer");
       c.netSalary(2,"SK",300.75,"Associate Architect");
       d.show();
       c.show();
    }
}
