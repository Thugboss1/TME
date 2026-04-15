// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.blocks;

import forestry.api.core.Tabs;
import net.minecraft.block.material.Material;
import forestry.core.blocks.BlockBase;

public class BlockLepidopterology extends BlockBase<BlockTypeLepidopterologyTesr>
{
    public BlockLepidopterology(final BlockTypeLepidopterologyTesr type) {
        super(type, Material.field_151575_d);
        this.func_149647_a(Tabs.tabLepidopterology);
        this.setHarvestLevel("axe", 0);
    }
}
