public class ExpenseAppMain 
{ 
    public static void main(String[] args) 
    { 
        Employee e1 = new Employee(209, "Shebha", "IT", "shebha@company.com"); 
        Employee e2 = new Employee(230, "Varnika", "Finance", "varnika@company.com"); 
        Manager m1 = new Manager(257, "Gowri", "IT", "gowri@company.com", 5000); 
 
        ExpenseService service = new ExpenseService(10); 
 
        Expense ex1 = new Expense(1, "Travel", 3000, e1); 
        Expense ex2 = new Expense(2, "Meals", 6000, e2); 
        ex1.submit(); 
        ex2.submit("CC-101"); 
 
        service.submission(ex1); 
        service.submission(ex2); 
 
        service.approval(m1, ex1); 
        service.approval(m1, ex2); 
 
        service.reimbursement(ex1); 
        service.reimbursement(ex2); 
         
        service.listByStatus("APPROVED"); 
        service.listByStatus("REJECTED"); 
        service.listByStatus("REIMBURSED"); 
 
        System.out.println("\nTotal reimbursed for " + e1.getName() + ": " + 
service.calculateTotal(e1)); 
        System.out.println("Total reimbursed for " + e2.getName() + ": " + 
service.calculateTotal(e2)); 
    } 
} 

