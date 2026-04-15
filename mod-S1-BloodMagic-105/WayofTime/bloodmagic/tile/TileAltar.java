// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import WayofTime.bloodmagic.altar.AltarTier;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.altar.BloodAltar;
import net.minecraft.util.ITickable;
import WayofTime.bloodmagic.altar.IBloodAltar;

public class TileAltar extends TileInventory implements IBloodAltar, ITickable
{
    private BloodAltar bloodAltar;
    
    public TileAltar() {
        super(1, "altar");
        this.bloodAltar = new BloodAltar(this);
    }
    
    @Override
    public void deserialize(final NBTTagCompound tagCompound) {
        super.deserialize(tagCompound);
        final NBTTagCompound altarTag = tagCompound.func_74775_l("bloodAltar");
        this.bloodAltar.readFromNBT(altarTag);
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tagCompound) {
        super.serialize(tagCompound);
        final NBTTagCompound altarTag = new NBTTagCompound();
        this.bloodAltar.writeToNBT(altarTag);
        tagCompound.func_74782_a("bloodAltar", (NBTBase)altarTag);
        return tagCompound;
    }
    
    public void func_73660_a() {
        this.bloodAltar.update();
    }
    
    @Override
    public void sacrificialDaggerCall(final int amount, final boolean isSacrifice) {
        this.bloodAltar.sacrificialDaggerCall(amount, isSacrifice);
    }
    
    @Override
    public boolean func_94041_b(final int slot, final ItemStack itemstack) {
        return slot == 0;
    }
    
    @Override
    public int getCapacity() {
        return this.bloodAltar.getCapacity();
    }
    
    @Override
    public int getCurrentBlood() {
        return this.bloodAltar.getCurrentBlood();
    }
    
    @Override
    public AltarTier getTier() {
        return this.bloodAltar.getTier();
    }
    
    @Override
    public int getProgress() {
        return this.bloodAltar.getProgress();
    }
    
    @Override
    public float getSacrificeMultiplier() {
        return this.bloodAltar.getSacrificeMultiplier();
    }
    
    @Override
    public float getSelfSacrificeMultiplier() {
        return this.bloodAltar.getSelfSacrificeMultiplier();
    }
    
    @Override
    public float getOrbMultiplier() {
        return this.bloodAltar.getOrbMultiplier();
    }
    
    @Override
    public float getDislocationMultiplier() {
        return this.bloodAltar.getDislocationMultiplier();
    }
    
    @Override
    public float getConsumptionMultiplier() {
        return this.bloodAltar.getConsumptionMultiplier();
    }
    
    @Override
    public float getConsumptionRate() {
        return this.bloodAltar.getConsumptionRate();
    }
    
    @Override
    public int getLiquidRequired() {
        return this.bloodAltar.getLiquidRequired();
    }
    
    @Override
    public int getBufferCapacity() {
        return this.bloodAltar.getBufferCapacity();
    }
    
    @Override
    public void startCycle() {
        this.bloodAltar.startCycle();
    }
    
    @Override
    public void checkTier() {
        this.bloodAltar.checkTier();
    }
    
    @Override
    public void requestPauseAfterCrafting(final int cooldown) {
        this.bloodAltar.requestPauseAfterCrafting(cooldown);
    }
    
    @Override
    public boolean isActive() {
        return this.bloodAltar.isActive();
    }
    
    @Override
    public int fillMainTank(final int amount) {
        return this.bloodAltar.fillMainTank(amount);
    }
    
    @Override
    public void setActive() {
        this.bloodAltar.setActive();
    }
    
    @Override
    public int getChargingRate() {
        return this.bloodAltar.getChargingRate();
    }
    
    @Override
    public int getTotalCharge() {
        return this.bloodAltar.getTotalCharge();
    }
    
    @Override
    public int getChargingFrequency() {
        return this.bloodAltar.getChargingFrequency();
    }
    
    public AltarTier getCurrentTierDisplayed() {
        return this.bloodAltar.getCurrentTierDisplayed();
    }
    
    public boolean setCurrentTierDisplayed(final AltarTier altarTier) {
        return this.bloodAltar.setCurrentTierDisplayed(altarTier);
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)this.bloodAltar;
        }
        return super.getCapability(capability, facing);
    }
}
