// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.DefaultBeeModifier;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.multiblock.IAlvearyComponent;

public class TileAlvearyStabiliser extends TileAlveary implements IAlvearyComponent.BeeModifier
{
    private static final IBeeModifier beeModifier;
    
    @Override
    public IBeeModifier getBeeModifier() {
        return TileAlvearyStabiliser.beeModifier;
    }
    
    static {
        beeModifier = new AlvearyStabiliserBeeModifier();
    }
    
    private static class AlvearyStabiliserBeeModifier extends DefaultBeeModifier
    {
        @Override
        public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
            return 0.0f;
        }
    }
}
