// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thaumcraft.common.blocks.IBlockFacingHorizontal;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileMeteorb;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockDeviceTW;

public class BlockMeteorb extends BlockDeviceTW<TileMeteorb> implements IBlockFacingHorizontal
{
    public BlockMeteorb() {
        super(Material.field_151576_e, TileMeteorb.class, "meteorb");
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Override
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        IBlockState bs = this.func_176223_P();
        bs = bs.func_177226_a((IProperty)IBlockFacingHorizontal.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
        return bs;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            if (worldIn.field_73011_w.func_76569_d()) {
                playerIn.openGui((Object)ThaumicWonders.INSTANCE, 3, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
            else {
                playerIn.func_146105_b((ITextComponent)new TextComponentString(TextFormatting.DARK_PURPLE + I18n.func_135052_a("event.meteorb.offworld", new Object[0])), true);
            }
        }
        return true;
    }
}
