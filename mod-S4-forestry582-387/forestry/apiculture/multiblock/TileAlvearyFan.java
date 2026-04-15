// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

public class TileAlvearyFan extends TileAlvearyClimatiser
{
    private static final FanDefinition definition;
    
    public TileAlvearyFan() {
        super(TileAlvearyFan.definition);
    }
    
    static {
        definition = new FanDefinition();
    }
    
    private static class FanDefinition implements IClimitiserDefinition
    {
        @Override
        public float getChangePerTransfer() {
            return -0.01f;
        }
        
        @Override
        public float getBoundaryUp() {
            return 2.5f;
        }
        
        @Override
        public float getBoundaryDown() {
            return 0.05f;
        }
    }
}
