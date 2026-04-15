// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.rwtema.extrautils2.power.Freq;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.power.PowerManager;
import com.rwtema.extrautils2.power.IWorldPowerMultiplier;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.power.IPower;

public abstract class GrocketPower extends Grocket implements IPower
{
    public static final String NBT_FREQUENCY = "Frequency";
    public static final String NBT_ACTIVE = "Active";
    public int frequency;
    public boolean active;
    
    @Override
    public void writeToNBT(final NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.func_74768_a("Frequency", this.frequency);
        compound.func_74757_a("Active", this.active);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.frequency = tag.func_74762_e("Frequency");
        this.active = tag.func_74767_n("Active");
    }
    
    @Nonnull
    @Override
    public String getName() {
        return this.getType().createStack().func_82833_r();
    }
    
    @Nullable
    @Override
    public World world() {
        return this.holder.func_145831_w();
    }
    
    @Override
    public int frequency() {
        return this.frequency;
    }
    
    @Override
    public void powerChanged(final boolean powered) {
        if (this.active != powered) {
            this.active = powered;
            this.holder.func_70296_d();
            this.onPowerChanged();
        }
    }
    
    @Override
    public IWorldPowerMultiplier getMultiplier() {
        return IWorldPowerMultiplier.CONSTANT;
    }
    
    public void onPowerChanged() {
    }
    
    @Override
    public void validate() {
        super.validate();
        if (!this.holder.func_145831_w().field_72995_K) {
            PowerManager.instance.addPowerHandler(this);
        }
    }
    
    @Override
    public void invalidate() {
        super.invalidate();
        if (!this.holder.func_145831_w().field_72995_K) {
            PowerManager.instance.removePowerHandler(this);
        }
    }
    
    @Override
    public void onPlaced(final EntityPlayer placer) {
        if (!this.holder.func_145831_w().field_72995_K && placer instanceof EntityPlayerMP) {
            this.frequency = Freq.getBasePlayerFreq((EntityPlayerMP)placer);
        }
    }
    
    public boolean isValidPlayer(final EntityPlayer playerIn) {
        return PowerManager.canUse(playerIn, this);
    }
}
