// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.block;

import thaumicenergistics.init.ModGlobals;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public abstract class BlockBase extends Block
{
    public BlockBase(final String id) {
        this(id, Material.field_151573_f);
    }
    
    public BlockBase(final String id, final Material material) {
        super(material);
        this.setRegistryName(id);
        this.func_149663_c("thaumicenergistics." + id);
        this.func_149647_a(ModGlobals.CREATIVE_TAB);
        this.func_149711_c(1.0f);
    }
    
    public void registerTileEntity() {
    }
}
