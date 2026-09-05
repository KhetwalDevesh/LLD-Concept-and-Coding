package DesignPatterns.Behavioral.cor;

public class L3Support extends SupportHandler {
    @Override
    public void handle(int level, String issue){
        if(level == 3){
            System.out.println("[L3 Support] Resolved: " + issue);
        } else {
            System.out.println("[L3 Support] Cannot resolve: " + issue);
        }
    }
}
