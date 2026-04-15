// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.gadgets.block;

import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.SoundType;
import net.minecraft.block.BlockLadder;

public class BlockStoneLadder extends BlockLadder
{
    public BlockStoneLadder() {
        this.func_149711_c(0.1f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabGadgets);
    }
}
