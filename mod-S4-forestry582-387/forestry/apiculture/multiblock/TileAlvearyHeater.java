// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

public class TileAlvearyHeater extends TileAlvearyClimatiser
{
    private static final HeaterDefinition definition;
    
    public TileAlvearyHeater() {
        super(TileAlvearyHeater.definition);
    }
    
    static {
        definition = new HeaterDefinition();
    }
    
    private static class HeaterDefinition implements IClimitiserDefinition
    {
        @Override
        public float getChangePerTransfer() {
            return 0.01f;
        }
        
        @Override
        public float getBoundaryUp() {
            return 2.5f;
        }
        
        @Override
        public float getBoundaryDown() {
            return 0.0f;
        }
    }
}
