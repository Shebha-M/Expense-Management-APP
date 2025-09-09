
class ExpenseService 
   { 
    private Expense[] expenses; 
    private int count; 
 
    public ExpenseService(int size)
   { 
        expenses = new Expense[size]; 
        count = 0; 
    } 
 
    public void submission(Expense exp) 
   { 
        if (count < expenses.length)
       { 
            expenses[count++] = exp; 
            System.out.println("Expense submitted: " + exp); 
        } 
        else 
       { 
            System.out.println("Cannot add more expenses. Limit reached."); 
        } 
    } 
 
    public void approval(Manager mgr, Expense exp) 
   { 
        boolean result = mgr.approve(exp); // Overriding in action 
        System.out.println("Manager " + mgr.getName() + " approval: " + (result ? 
"APPROVED" : "REJECTED")); 
    } 
 
    public void reimbursement(Expense exp) 
   { 
        if ("APPROVED".equals(exp.getStatus())) 
        { 
            exp.setStatus("REIMBURSED"); 
            System.out.println("Expense reimbursed: " + exp); 
        } 
      else 
      { 
            System.out.println("Expense cannot be reimbursed (Not Approved): " + exp); 
        } 
    } 
 
    public void listByStatus(String status) 
    { 
        System.out.println("\nExpenses with status: " + status); 
        for (int i = 0; i < count; i++) 
        { 
            if (expenses[i].getStatus().contains(status)) 
            { 
                System.out.println(expenses[i]); 
            } 
        } 
    } 
 
    public double calculateTotal(Employee emp) 
      { 
        double total = 0; 
        for (int i = 0; i < count; i++) { 
            if (expenses[i].getRequester().equals(emp) && 
                expenses[i].getStatus().equals("REIMBURSED")) 
          { 
                total += expenses[i].getAmount(); 
            } 
        } 
        return total; 
    } 
} 
 
