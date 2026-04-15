// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import javax.annotation.Nonnull;
import mekanism.common.MekanismItems;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockSalt extends Block
{
    public BlockSalt() {
        super(Material.field_151595_p);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185855_h);
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, final Random random, final int fortune) {
        return MekanismItems.Salt;
    }
    
    public int func_149745_a(final Random random) {
        return 4;
    }
}
