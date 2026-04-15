// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockContainer;

public abstract class BlockInterface extends BlockContainer
{
    protected BlockInterface(final Material materialIn) {
        super(materialIn);
    }
    
    public Block func_149663_c(final String name) {
        this.setRegistryName("customnpcs", name);
        return super.func_149663_c(name);
    }
}
