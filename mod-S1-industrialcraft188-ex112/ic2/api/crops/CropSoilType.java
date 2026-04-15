// 
// Decompiled by Procyon v0.6.0
// 

package ic2.api.crops;

import net.minecraft.init.Blocks;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;

public enum CropSoilType
{
    FARMLAND(Blocks.field_150458_ak), 
    MYCELIUM((Block)Blocks.field_150391_bh), 
    SAND((Block)Blocks.field_150354_m), 
    SOULSAND(Blocks.field_150425_aM);
    
    private final Block block;
    
    private CropSoilType(final Block block) {
        this.block = block;
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    public static boolean contais(final Block block) {
        for (final CropSoilType aux : values()) {
            if (aux.getBlock() == block) {
                return true;
            }
        }
        return false;
    }
}
