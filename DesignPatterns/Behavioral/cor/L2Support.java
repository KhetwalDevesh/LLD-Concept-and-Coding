package DesignPatterns.Behavioral.cor;

public class L2Support extends SupportHandler {
    @Override
    public void handle(int level, String issue){
        if(level == 2){
            System.out.println("[L2 Support] Resolved: " + issue);
        } else if(next != null){
            System.out.println("[L2 Support] Escalating to L2...");
            next.handle(level, issue);
        }
    }
}
