// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.addon;

import net.minecraftforge.energy.EnergyStorage;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import com.buuz135.industrial.utils.RecipeUtils;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import com.buuz135.industrial.tile.block.EnergyFieldProviderBlock;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.MathHelper;
import java.awt.Color;
import net.minecraft.util.math.BlockPos;
import java.text.DecimalFormat;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import com.buuz135.industrial.tile.world.EnergyFieldProviderTile;
import com.buuz135.industrial.tile.CustomElectricMachine;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;

public class EnergyFieldAddon extends CustomAddon
{
    private int maxPower;
    private int transfer;
    
    public EnergyFieldAddon() {
        super("energy_field_addon");
        this.maxPower = 100000;
        this.transfer = 1600;
        this.func_77625_d(1);
    }
    
    public boolean canBeAddedTo(final SidedTileEntity machine) {
        return machine instanceof CustomElectricMachine && ((CustomElectricMachine)machine).canAcceptEnergyFieldAddon() && !(machine instanceof EnergyFieldProviderTile);
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new EnergyCapabilityProvider(stack, this);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        if (stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final IEnergyStorage storage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            tooltip.add(new TextComponentTranslation("text.industrialforegoing.tooltip.energy_field_charge", new Object[0]).func_150261_e() + " " + new DecimalFormat().format(storage.getEnergyStored()) + " / " + new DecimalFormat().format(storage.getMaxEnergyStored()));
            if (this.getLinkedBlockPos(stack) != null) {
                final BlockPos pos = this.getLinkedBlockPos(stack);
                tooltip.add(new TextComponentTranslation("text.industrialforegoing.tooltip.energy_field_linked", new Object[0]).func_150261_e() + " x=" + pos.func_177958_n() + " y=" + pos.func_177956_o() + " z=" + pos.func_177952_p());
            }
            else {
                tooltip.add(new TextComponentTranslation("text.industrialforegoing.tooltip.energy_field_right_click", new Object[0]).func_150261_e());
            }
        }
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        if (stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final IEnergyStorage storage = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (storage != null) {
                return (storage.getMaxEnergyStored() - storage.getEnergyStored()) / (double)storage.getMaxEnergyStored();
            }
        }
        return 0.0;
    }
    
    public int getRGBDurabilityForDisplay(final ItemStack stack) {
        final Color color = new Color(52428);
        return MathHelper.func_180183_b(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f);
    }
    
    public BlockPos getLinkedBlockPos(final ItemStack stack) {
        if (stack.func_77942_o()) {
            return BlockPos.func_177969_a(stack.func_77978_p().func_74763_f("BlockPos"));
        }
        return null;
    }
    
    public void setLinkedPos(final BlockPos pos, final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74772_a("BlockPos", pos.func_177986_g());
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.func_180495_p(pos).func_177230_c() instanceof EnergyFieldProviderBlock) {
            this.setLinkedPos(pos, player.func_184586_b(hand));
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Item)this), "rpr", "pup", "rpr", 'r', Items.field_151137_ax, 'p', ItemRegistry.pinkSlimeIngot, 'u', new ItemStack((Item)ItemRegistry.rangeAddonItem, 1, 9));
    }
    
    public int getMaxPower() {
        return this.maxPower;
    }
    
    public int getTransfer() {
        return this.transfer;
    }
    
    private static class EnergyCapabilityProvider implements ICapabilityProvider
    {
        private CustomEnergyStorage storage;
        
        public EnergyCapabilityProvider(final ItemStack stack, final EnergyFieldAddon addon) {
            this.storage = new CustomEnergyStorage(addon.maxPower, addon.transfer, addon.transfer) {
                public int getEnergyStored() {
                    if (stack.func_77942_o()) {
                        return stack.func_77978_p().func_74762_e("Energy");
                    }
                    return 0;
                }
                
                @Override
                public void setEnergyStored(final int energy) {
                    if (!stack.func_77942_o()) {
                        stack.func_77982_d(new NBTTagCompound());
                    }
                    stack.func_77978_p().func_74768_a("Energy", energy);
                }
            };
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return this.getCapability(capability, facing) != null;
        }
        
        @Nullable
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            if (capability == CapabilityEnergy.ENERGY) {
                return (T)this.storage;
            }
            return null;
        }
    }
    
    public static class CustomEnergyStorage extends EnergyStorage
    {
        public CustomEnergyStorage(final int capacity, final int maxReceive, final int maxExtract) {
            super(capacity, maxReceive, maxExtract);
        }
        
        public int extractEnergyInternal(final int maxExtract, final boolean simulate) {
            final int before = this.maxExtract;
            this.maxExtract = Integer.MAX_VALUE;
            final int toReturn = this.extractEnergy(maxExtract, simulate);
            this.maxExtract = before;
            return toReturn;
        }
        
        public int receiveEnergyInternal(final int maxReceive, final boolean simulate) {
            final int before = this.maxReceive;
            this.maxReceive = Integer.MAX_VALUE;
            final int toReturn = this.receiveEnergy(maxReceive, simulate);
            this.maxReceive = before;
            return toReturn;
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            if (!this.canReceive()) {
                return 0;
            }
            final int energy = this.getEnergyStored();
            final int energyReceived = Math.min(this.getMaxEnergyStored() - energy, Math.min(this.maxReceive, maxReceive));
            if (!simulate) {
                this.setEnergyStored(energy + energyReceived);
            }
            return energyReceived;
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            if (!this.canExtract()) {
                return 0;
            }
            final int energy = this.getEnergyStored();
            final int energyExtracted = Math.min(energy, Math.min(this.maxExtract, maxExtract));
            if (!simulate) {
                this.setEnergyStored(energy - energyExtracted);
            }
            return energyExtracted;
        }
        
        public void readFromNBT(final NBTTagCompound compound) {
            this.setEnergyStored(compound.func_74762_e("Energy"));
        }
        
        public void writeToNBT(final NBTTagCompound compound) {
            compound.func_74768_a("Energy", this.getEnergyStored());
        }
        
        public void setEnergyStored(final int energy) {
            this.energy = energy;
        }
    }
}
