package DesignPatterns.Behavioral.template;

abstract class VehicleManufacturing {

    // TEMPLATE METHOD - skeleton, final so subclasses can't change order
    public final void manufacture(){
        gatherMaterials();  // fixed step
        buildFrame();       // subclass decides
        installEngine();    // subclass decides
        addFeatures();      // subclass decides
        qualityCheck();     // fixed step
    }

    // fixed steps - same for all vehicles
    private void gatherMaterials(){
        System.out.println("Gathering raw materials");
    }

    private void qualityCheck(){
        System.out.println("Quality check passed - vehicle ready!");
    }

    // abstract steps - subclasses must override
    protected abstract void buildFrame();
    protected abstract void installEngine();
    protected abstract void addFeatures();
}
