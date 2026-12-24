package ChainOfResponsibilityPattern;

abstract class LeaveApprover {
    protected LeaveApprover nextApprover;

    public void setNextApprover(LeaveApprover next) {
        this.nextApprover = next;
    }

    public abstract void approveLeave(int days);
}
