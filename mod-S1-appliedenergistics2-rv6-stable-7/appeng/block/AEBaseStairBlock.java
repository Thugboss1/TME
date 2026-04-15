// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block;

import com.google.common.base.Preconditions;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStairs;

public abstract class AEBaseStairBlock extends BlockStairs
{
    protected AEBaseStairBlock(final Block block, final String type) {
        super(block.func_176223_P());
        Preconditions.checkNotNull((Object)block);
        Preconditions.checkNotNull((Object)block.func_149739_a());
        Preconditions.checkArgument(block.func_149739_a().length() > 0);
        this.func_149663_c("stair." + type);
        this.func_149713_g(0);
    }
    
    public String toString() {
        final String regName = (this.getRegistryName() != null) ? this.getRegistryName().func_110623_a() : "unregistered";
        return this.getClass().getSimpleName() + "[" + regName + "]";
    }
}
