// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items;

import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import org.jetbrains.annotations.NotNull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.mojang.realmsclient.gui.ChatFormatting;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import org.jetbrains.annotations.Nullable;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;
import net.minecraftforge.fml.common.Optional;
import net.ndrei.teslacorelib.annotations.AutoRegisterItem;
import cofh.redstoneflux.api.IEnergyContainerItem;

@AutoRegisterItem(configFlags = { "registerBattery" })
@Optional.Interface(iface = "cofh.redstoneflux.api.IEnergyContainerItem", modid = "redstoneflux", striprefs = true)
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c7\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J6\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0017J\"\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0017J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0017J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u0017\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0017J\u001e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0017J\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\"\u0010!\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0017¨\u0006#" }, d2 = { "Lnet/ndrei/teslacorelib/items/TeslaBattery;", "Lnet/ndrei/teslacorelib/items/CoreItem;", "Lcofh/redstoneflux/api/IEnergyContainerItem;", "()V", "addInformation", "", "stack", "Lnet/minecraft/item/ItemStack;", "worldIn", "Lnet/minecraft/world/World;", "tooltip", "", "", "flagIn", "Lnet/minecraft/client/util/ITooltipFlag;", "extractEnergy", "", "container", "maxExtract", "simulate", "", "getEnergyStored", "getItemStackLimit", "getMaxEnergyStored", "getSubItems", "tab", "Lnet/minecraft/creativetab/CreativeTabs;", "subItems", "Lnet/minecraft/util/NonNullList;", "initCapabilities", "Lnet/minecraftforge/common/capabilities/ICapabilityProvider;", "nbt", "Lnet/minecraft/nbt/NBTTagCompound;", "receiveEnergy", "maxReceive", "tesla-core-lib" })
public final class TeslaBattery extends CoreItem implements IEnergyContainerItem
{
    public static final TeslaBattery INSTANCE;
    
    @Nullable
    public ICapabilityProvider initCapabilities(@Nullable final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return (ICapabilityProvider)new TeslaBattery$initCapabilities.TeslaBattery$initCapabilities$1();
    }
    
    public int getItemStackLimit(@Nullable final ItemStack stack) {
        final IEnergyStorage energy = (stack != null) ? ((IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) : null;
        return (energy == null || energy.getEnergyStored() == 0) ? 16 : 1;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nullable final ItemStack stack, @Nullable final World worldIn, @Nullable final List<String> tooltip, @Nullable final ITooltipFlag flagIn) {
        final IEnergyStorage energy = (stack != null) ? ((IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) : null;
        if (energy != null) {
            if (energy.getEnergyStored() > 0) {
                if (tooltip == null) {
                    Intrinsics.throwNpe();
                }
                tooltip.add(ChatFormatting.AQUA.toString() + "Power: " + energy.getEnergyStored() + ChatFormatting.RESET + " of " + ChatFormatting.AQUA + energy.getMaxEnergyStored());
            }
            else {
                if (tooltip == null) {
                    Intrinsics.throwNpe();
                }
                tooltip.add(ChatFormatting.RED.toString() + "EMPTY!");
            }
        }
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(@NotNull final CreativeTabs tab, @NotNull final NonNullList<ItemStack> subItems) {
        Intrinsics.checkParameterIsNotNull((Object)tab, "tab");
        Intrinsics.checkParameterIsNotNull((Object)subItems, "subItems");
        if (this.func_194125_a(tab)) {
            subItems.add((Object)new ItemStack((Item)this));
            final ItemStack full = new ItemStack((Item)this);
            final IEnergyStorage energy = (IEnergyStorage)full.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (energy != null) {
                int cycle = 0;
                while (energy.canReceive() && energy.getMaxEnergyStored() > energy.getEnergyStored() && cycle++ < 100) {
                    energy.receiveEnergy(energy.getMaxEnergyStored() - energy.getEnergyStored(), false);
                }
            }
            subItems.add((Object)full);
        }
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getMaxEnergyStored(@Nullable final ItemStack container) {
        if (container != null) {
            final IEnergyStorage energyStorage = (IEnergyStorage)container.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (energyStorage != null) {
                final IEnergyStorage energyStorage2;
                final IEnergyStorage energy = energyStorage2 = energyStorage;
                Intrinsics.checkExpressionValueIsNotNull((Object)energyStorage2, "energy");
                return energyStorage2.getMaxEnergyStored();
            }
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getEnergyStored(@Nullable final ItemStack container) {
        if (container != null) {
            final IEnergyStorage energyStorage = (IEnergyStorage)container.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (energyStorage != null) {
                final IEnergyStorage energyStorage2;
                final IEnergyStorage energy = energyStorage2 = energyStorage;
                Intrinsics.checkExpressionValueIsNotNull((Object)energyStorage2, "energy");
                return energyStorage2.getEnergyStored();
            }
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int extractEnergy(@Nullable final ItemStack container, final int maxExtract, final boolean simulate) {
        if (container != null) {
            final IEnergyStorage energyStorage = (IEnergyStorage)container.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (energyStorage != null) {
                final IEnergyStorage energy = energyStorage;
                return energy.extractEnergy(maxExtract, simulate);
            }
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int receiveEnergy(@Nullable final ItemStack container, final int maxReceive, final boolean simulate) {
        if (container != null) {
            final IEnergyStorage energyStorage = (IEnergyStorage)container.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (energyStorage != null) {
                final IEnergyStorage energy = energyStorage;
                return energy.receiveEnergy(maxReceive, simulate);
            }
        }
        return 0;
    }
    
    private TeslaBattery() {
        super("battery");
    }
    
    static {
        (INSTANCE = new TeslaBattery()).func_77627_a(true).func_185043_a(new ResourceLocation("power"), (IItemPropertyGetter)TeslaBattery$1.INSTANCE);
    }
}
