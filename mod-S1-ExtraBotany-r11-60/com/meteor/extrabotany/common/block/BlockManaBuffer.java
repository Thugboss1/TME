// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block;

import com.meteor.extrabotany.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.common.block.tile.TileManaBuffer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockManaBuffer extends BlockMod implements ILexiconable
{
    public BlockManaBuffer() {
        super(Material.field_151576_e, "manabarrel");
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileManaBuffer pool = (TileManaBuffer)world.func_175625_s(pos);
        return TileManaBuffer.calculateComparatorLevel(pool.getCurrentMana(), pool.manaCap);
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return (TileEntity)new TileManaBuffer();
    }
    
    public LexiconEntry getEntry(final World arg0, final BlockPos arg1, final EntityPlayer arg2, final ItemStack arg3) {
        return LexiconData.manabarrel;
    }
}
