// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.fluids;

public class FakeTankUpdateHandler implements ITankUpdateHandler
{
    public static final FakeTankUpdateHandler instance;
    
    private FakeTankUpdateHandler() {
    }
    
    @Override
    public void updateTankLevels(final StandardTank tank) {
    }
    
    static {
        instance = new FakeTankUpdateHandler();
    }
}
