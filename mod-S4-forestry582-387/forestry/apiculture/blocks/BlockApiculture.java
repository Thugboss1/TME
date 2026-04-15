// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import forestry.api.core.Tabs;
import net.minecraft.block.material.Material;
import forestry.core.blocks.BlockBase;

public class BlockApiculture extends BlockBase<BlockTypeApiculture>
{
    public BlockApiculture(final BlockTypeApiculture type) {
        super(type, Material.field_151575_d);
        this.func_149647_a(Tabs.tabApiculture);
        this.setHarvestLevel("axe", 0);
    }
}
