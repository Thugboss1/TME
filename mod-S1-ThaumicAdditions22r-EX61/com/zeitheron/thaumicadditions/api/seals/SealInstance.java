// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.seals;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zeitheron.thaumicadditions.tiles.TileSeal;

public class SealInstance
{
    public final TileSeal seal;
    
    public SealInstance(final TileSeal seal) {
        this.seal = seal;
    }
    
    public String getUnlocalizedDescription() {
        return "seal.thaumadditions.unknown";
    }
    
    public void onEntityCollisionWithSeal(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
    }
    
    public boolean onSealActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return false;
    }
    
    public void onSealBreak() {
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
    }
    
    public void tick() {
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        return nbt;
    }
}
