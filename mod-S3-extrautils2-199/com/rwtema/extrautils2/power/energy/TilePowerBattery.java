// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.energy;

import com.rwtema.extrautils2.network.SpecialChat;
import net.minecraft.util.text.ITextComponent;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import java.util.Collection;
import com.rwtema.extrautils2.power.PowerManager;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.IEnergyStorage;
import com.rwtema.extrautils2.power.IPowerSubType;
import com.rwtema.extrautils2.tile.TilePower;

public class TilePowerBattery extends TilePower implements IPowerSubType
{
    public static final int ENERGY_REQUIREMENT = 4;
    public static final int ENERGY_CAPACITY = 3200;
    public XUEnergyStorage energy;
    PublicEnergyWrapper.Receive receive;
    
    public TilePowerBattery() {
        this.energy = this.registerNBT("energy", new XUEnergyStorage(3200));
        this.receive = new PublicEnergyWrapper.Receive((IEnergyStorage)this.energy) {
            @Override
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return TilePowerBattery.this.gridReceivesEnergy(maxReceive, simulate);
            }
        };
    }
    
    @Nullable
    @Override
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        return (IEnergyStorage)this.receive;
    }
    
    private int gridReceivesEnergy(final int maxReceive, final boolean simulate) {
        int received = this.energy.receiveEnergy(maxReceive, simulate);
        if (received < maxReceive) {
            final PowerManager.PowerFreq freq = PowerManager.instance.getPowerFreq(this.frequency);
            final Collection<TilePowerBattery> batteries = freq.getSubTypes(EnergyTransfer.ENERGY_SYSTEM_STORAGE_KEY);
            if (batteries != null) {
                for (final TilePowerBattery battery : batteries) {
                    if (battery != this && (simulate || battery.isLoaded())) {
                        received += battery.energy.receiveEnergy(maxReceive - received, simulate);
                        if (received == maxReceive) {
                            return received;
                        }
                        continue;
                    }
                }
            }
        }
        return received;
    }
    
    @Override
    public float getPower() {
        return 4.0f;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    @Override
    public Collection<ResourceLocation> getTypes() {
        return EnergyTransfer.ENERGY_SYSTEM_STORAGE;
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            ITextComponent chat = (ITextComponent)Lang.chat("Stored Energy (Battery): %s / %s RF", this.energy.getEnergyStored(), 3200);
            final PowerManager.PowerFreq freq = PowerManager.instance.getPowerFreq(this.frequency);
            final Collection<TilePowerBattery> batteries = freq.getSubTypes(EnergyTransfer.ENERGY_SYSTEM_STORAGE_KEY);
            if (batteries != null) {
                int t = 0;
                for (final TilePowerBattery battery : batteries) {
                    t += battery.energy.getEnergyStored();
                }
                chat = chat.func_150258_a("\n").func_150257_a((ITextComponent)Lang.chat("Stored Energy (Total): %s / %s RF", t, batteries.size() * 3200));
            }
            SpecialChat.sendChat(playerIn, chat);
        }
        return true;
    }
}
