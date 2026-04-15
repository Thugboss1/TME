// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world;

import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import de.teamlapen.vampirism.util.DaySleepHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IWorldEventListener;

public class ModWorldEventListener implements IWorldEventListener
{
    private final int dimension;
    
    public ModWorldEventListener(final int dimension) {
        this.dimension = dimension;
    }
    
    public void func_180440_a(final int soundID, final BlockPos pos, final int data) {
    }
    
    public void func_147585_a(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2) {
    }
    
    public void func_184376_a(final World worldIn, final BlockPos pos, final IBlockState oldState, final IBlockState newState, final int flags) {
    }
    
    public void func_174959_b(final BlockPos pos) {
    }
    
    public void func_72703_a(final Entity entityIn) {
        if (entityIn instanceof EntityPlayer) {
            DaySleepHelper.updateAllPlayersSleeping(entityIn.func_130014_f_());
        }
    }
    
    public void func_72709_b(final Entity entityIn) {
        if (entityIn instanceof EntityPlayer) {
            DaySleepHelper.updateAllPlayersSleeping(entityIn.func_130014_f_());
        }
    }
    
    public void func_180439_a(final EntityPlayer player, final int type, final BlockPos blockPosIn, final int data) {
    }
    
    public void func_184377_a(final SoundEvent soundIn, final BlockPos pos) {
    }
    
    public void func_184375_a(final EntityPlayer player, final SoundEvent soundIn, final SoundCategory category, final double x, final double y, final double z, final float volume, final float pitch) {
    }
    
    public void func_180441_b(final int breakerId, final BlockPos pos, final int progress) {
    }
    
    public void func_180442_a(final int particleID, final boolean ignoreRange, final double xCoord, final double yCoord, final double zCoord, final double xOffset, final double yOffset, final double zOffset, final int... parameters) {
    }
    
    public void func_190570_a(final int p_190570_1_, final boolean p_190570_2_, final boolean p_190570_3_, final double p_190570_4_, final double p_190570_6_, final double p_190570_8_, final double p_190570_10_, final double p_190570_12_, final double p_190570_14_, final int... p_190570_16_) {
    }
}
