// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.InventoryUtils;
import mekanism.api.TileNetworkList;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.Mekanism;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import mekanism.common.entity.EntityRobit;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.block.states.BlockStateMachine;
import java.util.Random;
import mekanism.common.tile.prefab.TileEntityEffectsBlock;

public class TileEntityChargepad extends TileEntityEffectsBlock
{
    public boolean isActive;
    public boolean clientActive;
    public Random random;
    
    public TileEntityChargepad() {
        super("machine.chargepad", "Chargepad", BlockStateMachine.MachineType.CHARGEPAD.getStorage());
        this.random = new Random();
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(0, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            this.isActive = false;
            final List<EntityLivingBase> entities = this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), (double)(this.func_174877_v().func_177958_n() + 1), this.func_174877_v().func_177956_o() + 0.2, (double)(this.func_174877_v().func_177952_p() + 1)));
            for (final EntityLivingBase entity : entities) {
                if (entity instanceof EntityPlayer || entity instanceof EntityRobit) {
                    this.isActive = (this.getEnergy() > 0.0);
                }
                if (this.isActive) {
                    if (entity instanceof EntityRobit) {
                        final EntityRobit robit = (EntityRobit)entity;
                        final double canGive = Math.min(this.getEnergy(), 1000.0);
                        final double toGive = Math.min(robit.MAX_ELECTRICITY - robit.getEnergy(), canGive);
                        robit.setEnergy(robit.getEnergy() + toGive);
                        this.setEnergy(this.getEnergy() - toGive);
                    }
                    else {
                        if (!(entity instanceof EntityPlayer)) {
                            continue;
                        }
                        final EntityPlayer player = (EntityPlayer)entity;
                        final double prevEnergy = this.getEnergy();
                        for (final ItemStack itemstack : player.field_71071_by.field_70460_b) {
                            ChargeUtils.charge(itemstack, this);
                            if (prevEnergy != this.getEnergy()) {
                                break;
                            }
                        }
                        for (final ItemStack itemstack : player.field_71071_by.field_70462_a) {
                            ChargeUtils.charge(itemstack, this);
                            if (prevEnergy != this.getEnergy()) {
                                break;
                            }
                        }
                    }
                }
            }
            if (this.clientActive != this.isActive) {
                if (this.isActive) {
                    this.field_145850_b.func_184148_a((EntityPlayer)null, this.func_174877_v().func_177958_n() + 0.5, this.func_174877_v().func_177956_o() + 0.1, this.func_174877_v().func_177952_p() + 0.5, SoundEvents.field_187901_ga, SoundCategory.BLOCKS, 0.3f, 0.8f);
                }
                else {
                    this.field_145850_b.func_184148_a((EntityPlayer)null, this.func_174877_v().func_177958_n() + 0.5, this.func_174877_v().func_177956_o() + 0.1, this.func_174877_v().func_177952_p() + 0.5, SoundEvents.field_187847_fZ, SoundCategory.BLOCKS, 0.3f, 0.7f);
                }
                this.setActive(this.isActive);
            }
        }
        else if (this.isActive) {
            this.field_145850_b.func_175688_a(EnumParticleTypes.REDSTONE, this.func_174877_v().func_177958_n() + this.random.nextDouble(), this.func_174877_v().func_177956_o() + 0.15, this.func_174877_v().func_177952_p() + this.random.nextDouble(), 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return side == EnumFacing.DOWN || side == this.facing.func_176734_d();
    }
    
    @Override
    public boolean getActive() {
        return this.isActive;
    }
    
    @Override
    public void setActive(final boolean active) {
        this.isActive = active;
        if (this.clientActive != active) {
            Mekanism.packetHandler.sendUpdatePacket(this);
        }
        this.clientActive = active;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        final boolean func_74767_n = nbtTags.func_74767_n("isActive");
        this.isActive = func_74767_n;
        this.clientActive = func_74767_n;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74757_a("isActive", this.isActive);
        return nbtTags;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.clientActive = dataStream.readBoolean();
            if (this.clientActive != this.isActive) {
                this.isActive = this.clientActive;
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.isActive);
        return data;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Override
    public boolean renderUpdate() {
        return false;
    }
    
    @Override
    public boolean lightUpdate() {
        return true;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return InventoryUtils.EMPTY;
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.isCapabilityDisabled(capability, side);
    }
}
