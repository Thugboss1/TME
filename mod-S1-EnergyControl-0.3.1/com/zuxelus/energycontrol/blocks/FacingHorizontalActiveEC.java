// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.blocks;

import com.zuxelus.energycontrol.crossmod.CrossModLoader;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.zuxelus.zlib.blocks.FacingHorizontalActive;

public abstract class FacingHorizontalActiveEC extends FacingHorizontalActive
{
    public FacingHorizontalActiveEC() {
        super(Material.field_151573_f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149711_c(6.0f);
        this.func_149647_a((CreativeTabs)EnergyControl.creativeTab);
    }
    
    protected abstract int getBlockGuiId();
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (CrossModLoader.getCrossMod("ic2").isWrench(player.func_184586_b(hand))) {
            return true;
        }
        if (!world.field_72995_K) {
            player.openGui((Object)EnergyControl.instance, this.getBlockGuiId(), world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
}
