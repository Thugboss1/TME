// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.core.Tabs;
import net.minecraft.block.material.Material;
import forestry.core.blocks.BlockBase;

public class BlockArboriculture extends BlockBase<BlockTypeArboricultureTesr>
{
    public BlockArboriculture(final BlockTypeArboricultureTesr type) {
        super(type, Material.field_151575_d);
        this.func_149647_a(Tabs.tabArboriculture);
        this.setHarvestLevel("axe", 0);
    }
}
