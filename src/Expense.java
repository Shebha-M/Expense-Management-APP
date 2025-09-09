class Expense 
{ 
    private int expenseId; 
    private String type; // Travel / Meals etc. 
    private double amount; 
    private String status; 
    private Employee requester; 
 
    public Expense(int expenseId, String type, double amount, Employee requester) { 
        this.expenseId = expenseId; 
        this.type = type; 
        this.amount = amount; 
        this.requester = requester; 
        this.status = "SUBMITTED"; 
    } 
 
     
    public void submit()
    { 
        this.status = "SUBMITTED"; 
    } 
 
     
public void submit(String costCenter) 
   { 
        this.status = "SUBMITTED (CostCenter: " + costCenter + ")"; 
    } 
 
public int getExpenseId() { return expenseId; } 
    public String getType() { return type; } 
    public double getAmount() { return amount; } 
    public String getStatus() { return status; } 
    public Employee getRequester() { return requester; } 
 
    public void setStatus(String status) { this.status = status; } 
 
    @Override 
    public String toString() 
   { 
        return "Expense[ID=" + expenseId + ", Type=" + type + ", Amount=" + amount + 
                ", Status=" + status + ", Requester=" + requester.getName() + "]"; 
    } 
} 
