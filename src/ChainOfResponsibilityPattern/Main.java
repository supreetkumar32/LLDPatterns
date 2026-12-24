package ChainOfResponsibilityPattern;

public class Main {
    public static void main(String[] args) {
        LeaveApprover teamLead = new TeamLead();
        LeaveApprover manager = new Manager();
        LeaveApprover director = new Director();

        teamLead.setNextApprover(manager);
        manager.setNextApprover(director);

        teamLead.approveLeave(1);
        teamLead.approveLeave(4);
        teamLead.approveLeave(8);
        teamLead.approveLeave(15);
    }
}
