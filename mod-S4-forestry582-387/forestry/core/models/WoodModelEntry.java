// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models;

import forestry.arboriculture.IWoodTyped;
import net.minecraft.block.Block;

public class WoodModelEntry<T extends Block & IWoodTyped>
{
    public final T woodTyped;
    public final boolean withVariants;
    
    public WoodModelEntry(final T woodTyped, final boolean withVariants) {
        this.woodTyped = woodTyped;
        this.withVariants = withVariants;
    }
}
