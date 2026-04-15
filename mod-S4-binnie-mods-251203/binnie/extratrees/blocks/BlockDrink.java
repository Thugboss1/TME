// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks;

import binnie.extratrees.tiles.TileEntityDrink;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockContainer;

public class BlockDrink extends BlockContainer
{
    public BlockDrink() {
        super(Material.field_151592_s);
        this.setRegistryName("drink");
        this.func_149647_a(CreativeTabs.field_78040_i);
    }
    
    public TileEntity func_149915_a(final World p_149915_1_, final int p_149915_2_) {
        return new TileEntityDrink();
    }
}
