// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.gadgets.block;

import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.SoundType;
import net.minecraft.block.BlockRail;

public class BlockWoodRail extends BlockRail
{
    public BlockWoodRail() {
        this.func_149711_c(0.2f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabGadgets);
    }
}
