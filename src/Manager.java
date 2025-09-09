class Manager extends Employee 
{ 
    private double approvalLimit; 
    public Manager(int empId, String name, String dept, String email, double approvalLimit) 
{ 
        super(empId, name, dept, email); 
        this.approvalLimit = approvalLimit; 
    } 
    public double getApprovalLimit() { return approvalLimit; } 
    public boolean approve(Expense exp) 
{ 
        if (exp.getAmount() <= approvalLimit) 
       { 
            exp.setStatus("APPROVED"); 
            return true; 
        } 
          else 
          { 
            exp.setStatus("REJECTED"); 
            return false; 
        } 
    } 
} 
 
