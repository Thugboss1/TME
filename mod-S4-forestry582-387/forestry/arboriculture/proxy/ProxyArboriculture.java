// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.proxy;

import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.Block;

public class ProxyArboriculture
{
    public void initializeModels() {
    }
    
    public int getFoliageColorBasic() {
        return 4764952;
    }
    
    public int getFoliageColorBirch() {
        return 8431445;
    }
    
    public int getFoliageColorPine() {
        return 6396257;
    }
    
    public <T extends Block & IWoodTyped> void registerWoodModel(final T woodTyped, final boolean withVariants) {
    }
}
