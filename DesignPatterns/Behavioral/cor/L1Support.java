package DesignPatterns.Behavioral.cor;

public class L1Support extends SupportHandler {
    @Override
    public void handle(int level, String issue){
        if(level == 1){
            System.out.println("[L1 Support] Resolved: " + issue);
        } else if(next != null){
            System.out.println("[L1 Support] Escalating to L2...");
            next.handle(level, issue);
        }
    }
}
