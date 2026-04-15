// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.tile;

import java.util.List;
import com.google.common.base.Predicates;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.spark.ISparkEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.block.tile.mana.TileSpreader;
import net.minecraftforge.fluids.FluidStack;
import com.meteor.extrabotany.common.block.fluid.ModFluid;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import vazkii.botania.api.mana.IManaReceiver;
import net.minecraft.util.ITickable;
import vazkii.botania.common.block.tile.TileMod;

public class TileManaLiquefaction extends TileMod implements ITickable, IManaReceiver, ISparkAttachable
{
    private static final String TAG_MANA = "mana";
    private static final String TAG_ENERGY = "energy";
    int mana;
    public int energy;
    private static final int MAX_ENERGY = 16000;
    
    public TileManaLiquefaction() {
        this.energy = 0;
    }
    
    public void func_73660_a() {
        if (!ConfigHandler.DISABLE_MANALIQUEFICATION) {
            return;
        }
        int redstoneSignal = 0;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            final int redstoneSide = this.func_145831_w().func_175651_c(this.func_174877_v().func_177972_a(dir), dir);
            redstoneSignal = Math.max(redstoneSignal, redstoneSide);
        }
        for (final EnumFacing e : EnumFacing.field_82609_l) {
            final BlockPos neighbor = this.func_174877_v().func_177972_a(e);
            if (this.field_145850_b.func_175667_e(neighbor)) {
                final TileEntity te = this.field_145850_b.func_175625_s(neighbor);
                if (te != null) {
                    IFluidHandler storage = null;
                    if (te.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, e.func_176734_d())) {
                        storage = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, e.func_176734_d());
                    }
                    else if (te.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
                        storage = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
                    }
                    if (storage != null) {
                        if (redstoneSignal == 0) {
                            if (!this.isFull() && storage.drain(new FluidStack(ModFluid.fluidMana, 1), true) != null) {
                                ++this.energy;
                            }
                        }
                        else if (this.energy >= 25) {
                            this.energy -= storage.fill(new FluidStack(ModFluid.fluidMana, 25), true);
                        }
                    }
                    final int speed = ConfigHandler.MG_TRANSFERSPEED;
                    if (te instanceof TileSpreader && redstoneSignal == 0) {
                        final TileSpreader p = (TileSpreader)te;
                        if (this.getCurrentMana() >= speed && p.getCurrentMana() < p.getMaxMana()) {
                            final int current = Math.min(speed, p.getMaxMana() - p.getCurrentMana());
                            p.recieveMana(current);
                            this.recieveMana(-current);
                        }
                    }
                }
            }
        }
        if (redstoneSignal == 0) {
            if (this.energy > 0 && this.getCurrentMana() <= 998000) {
                this.recieveMana(2000);
                this.energy -= 2;
            }
        }
        else if (this.getCurrentMana() >= 2000) {
            this.recieveMana(-2000);
            this.energy += 2;
        }
    }
    
    public boolean canRecieveManaFromBursts() {
        return true;
    }
    
    public boolean isFull() {
        return this.mana >= 1000000;
    }
    
    public void recieveMana(final int mana) {
        this.mana = Math.min(1000000, this.mana + mana);
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("mana", this.mana);
        cmp.func_74768_a("energy", this.energy);
    }
    
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.mana = cmp.func_74762_e("mana");
        this.energy = cmp.func_74762_e("energy");
    }
    
    public boolean areIncomingTranfersDone() {
        return false;
    }
    
    public void attachSpark(final ISparkEntity arg0) {
    }
    
    public boolean canAttachSpark(final ItemStack arg0) {
        return true;
    }
    
    public ISparkEntity getAttachedSpark() {
        final List sparks = this.field_145850_b.func_175647_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c.func_177984_a(), this.field_174879_c.func_177984_a().func_177982_a(1, 1, 1)), Predicates.instanceOf((Class)ISparkEntity.class));
        if (sparks.size() == 1) {
            final Entity e = sparks.get(0);
            return (ISparkEntity)e;
        }
        return null;
    }
    
    public int getAvailableSpaceForMana() {
        final int space = Math.max(0, 1000000 - this.getCurrentMana());
        if (space > 0) {
            return space;
        }
        return 0;
    }
}
