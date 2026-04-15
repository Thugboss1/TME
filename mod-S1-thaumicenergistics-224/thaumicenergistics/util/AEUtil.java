// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.util;

import appeng.api.implementations.items.IAEWrench;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.storage.channels.IItemStorageChannel;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.client.Minecraft;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.IStorageChannel;
import appeng.api.AEApi;
import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import thaumicenergistics.integration.appeng.AEEssentiaStack;
import thaumicenergistics.api.EssentiaStack;
import thaumcraft.api.aspects.Aspect;
import appeng.api.config.PowerMultiplier;
import com.google.common.base.Preconditions;
import appeng.api.networking.energy.IEnergySource;
import appeng.api.config.Actionable;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.IMEInventory;
import appeng.api.storage.data.IAEStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.entity.item.EntityItem;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.item.ItemStack;
import net.minecraft.client.settings.KeyBinding;

public class AEUtil
{
    private static KeyBinding focusKeyBinding;
    
    public static String getDisplayName(final Object o) {
        if (o instanceof ItemStack) {
            return ((ItemStack)o).func_82833_r();
        }
        if (o instanceof IAEItemStack) {
            return ((IAEItemStack)o).getDefinition().func_82833_r();
        }
        if (o instanceof IAEFluidStack) {
            return ((IAEFluidStack)o).getFluidStack().getLocalizedName();
        }
        if (o instanceof IAEEssentiaStack) {
            return ((IAEEssentiaStack)o).getAspect().getName();
        }
        return "NAMENOTFOUND";
    }
    
    public static String getModID(final Object o) {
        ResourceLocation rl = null;
        if (o instanceof ItemStack) {
            return getModID(((ItemStack)o).func_77973_b());
        }
        if (o instanceof EntityItem) {
            return getModID(((EntityItem)o).func_92059_d());
        }
        if (o instanceof Item) {
            rl = ((Item)o).getRegistryName();
        }
        else if (o instanceof Block) {
            rl = ((Block)o).getRegistryName();
        }
        else if (o instanceof IAEItemStack) {
            rl = ((IAEItemStack)o).getDefinition().func_77973_b().getRegistryName();
        }
        else {
            if (o instanceof IAEFluidStack) {
                return FluidRegistry.getModId(((IAEFluidStack)o).getFluidStack());
            }
            if (o instanceof IAEEssentiaStack) {
                return "Thaumcraft";
            }
        }
        return (rl != null) ? rl.func_110624_b() : "MODIDNOTFOUND";
    }
    
    public static long getStackSize(final Object o) {
        if (o instanceof ItemStack) {
            return ((ItemStack)o).func_190916_E();
        }
        if (o instanceof IAEStack) {
            return ((IAEStack)o).getStackSize();
        }
        return 0L;
    }
    
    public static <T extends IAEStack<T>> T inventoryInsert(final T input, final IMEInventory<T> inv, final IActionSource src) {
        return inventoryInsert(input, inv, src, null, Actionable.MODULATE);
    }
    
    public static <T extends IAEStack<T>> T inventoryInsert(final T input, final IMEInventory<T> inv, final IActionSource src, final Actionable mode) {
        return inventoryInsert(input, inv, src, null, mode);
    }
    
    public static <T extends IAEStack<T>> T inventoryInsert(final T input, final IMEInventory<T> inv, final IActionSource src, final IEnergySource energy) {
        return inventoryInsert(input, inv, src, energy, Actionable.MODULATE);
    }
    
    public static <T extends IAEStack<T>> T inventoryInsert(final T input, final IMEInventory<T> inv, final IActionSource src, final IEnergySource energy, final Actionable mode) {
        Preconditions.checkNotNull((Object)input);
        Preconditions.checkNotNull((Object)inv);
        Preconditions.checkNotNull((Object)src);
        Preconditions.checkNotNull((Object)mode);
        final T notAdded = (T)inv.injectItems(input.copy(), Actionable.SIMULATE, src);
        long toAdd = input.getStackSize();
        if (notAdded != null) {
            toAdd -= notAdded.getStackSize();
        }
        double energyFactor = 0.0;
        if (energy != null) {
            energyFactor = Math.max(1.0, inv.getChannel().transferFactor());
            final double availablePower = energy.extractAEPower(toAdd / energyFactor, Actionable.SIMULATE, PowerMultiplier.CONFIG);
            toAdd = Math.min((long)(availablePower * energyFactor + 0.9), toAdd);
        }
        if (toAdd < 1L) {
            return input;
        }
        if (mode == Actionable.SIMULATE) {
            final T s = (T)input.copy().setStackSize(input.getStackSize() - toAdd);
            return (T)((s != null && s.getStackSize() > 0L) ? s : null);
        }
        if (energy != null) {
            energy.extractAEPower(toAdd / energyFactor, Actionable.MODULATE, PowerMultiplier.CONFIG);
        }
        if (input.getStackSize() == toAdd) {
            return (T)inv.injectItems((IAEStack)input, Actionable.MODULATE, src);
        }
        final T split = (T)input.copy();
        input.setStackSize(toAdd);
        split.decStackSize(toAdd);
        split.add(inv.injectItems((IAEStack)input, Actionable.MODULATE, src));
        return (T)((split.getStackSize() > 0L) ? split : null);
    }
    
    public static <T extends IAEStack<T>> T inventoryExtract(final T input, final IMEInventory<T> inv, final IActionSource src) {
        return inventoryExtract(input, inv, src, null, Actionable.MODULATE);
    }
    
    public static <T extends IAEStack<T>> T inventoryExtract(final T input, final IMEInventory<T> inv, final IActionSource src, final Actionable mode) {
        return inventoryExtract(input, inv, src, null, mode);
    }
    
    public static <T extends IAEStack<T>> T inventoryExtract(final T input, final IMEInventory<T> inv, final IActionSource src, final IEnergySource energy) {
        return inventoryExtract(input, inv, src, energy, Actionable.MODULATE);
    }
    
    public static <T extends IAEStack<T>> T inventoryExtract(final T input, final IMEInventory<T> inv, final IActionSource src, final IEnergySource energy, final Actionable mode) {
        Preconditions.checkNotNull((Object)input);
        Preconditions.checkNotNull((Object)inv);
        Preconditions.checkNotNull((Object)src);
        Preconditions.checkNotNull((Object)mode);
        final T canExtract = (T)inv.extractItems(input.copy(), Actionable.SIMULATE, src);
        if (canExtract == null) {
            return null;
        }
        long toExtract = canExtract.getStackSize();
        double energyFactor = 0.0;
        if (energy != null) {
            energyFactor = Math.max(1.0, inv.getChannel().transferFactor());
            final double availablePower = energy.extractAEPower(toExtract / energyFactor, Actionable.SIMULATE, PowerMultiplier.CONFIG);
            toExtract = Math.min((long)(availablePower * energyFactor + 0.9), toExtract);
        }
        if (toExtract < 1L) {
            return null;
        }
        if (mode == Actionable.SIMULATE) {
            return (T)canExtract.setStackSize(toExtract);
        }
        if (energy != null) {
            energy.extractAEPower(toExtract / energyFactor, Actionable.MODULATE, PowerMultiplier.CONFIG);
        }
        canExtract.setStackSize(toExtract);
        return (T)inv.extractItems((IAEStack)canExtract, Actionable.MODULATE, src);
    }
    
    public static boolean doesStorageContain(final IMEInventory inv, final IAEStack stack) {
        return inv.getAvailableItems(inv.getChannel().createList()).findPrecise(stack) != null;
    }
    
    public static boolean doesStorageContain(final IMEInventory inv, final Aspect aspect) {
        return doesStorageContain(inv, (IAEStack)AEEssentiaStack.fromEssentiaStack(new EssentiaStack(aspect, 1)));
    }
    
    public static IAEEssentiaStack getAEStackFromAspect(final Aspect aspect, final int amount) {
        return (IAEEssentiaStack)((IEssentiaStorageChannel)AEApi.instance().storage().getStorageChannel((Class)IEssentiaStorageChannel.class)).createStack((Object)new EssentiaStack(aspect, amount));
    }
    
    public static IAEEssentiaStack getAEStackFromAspect(final Aspect aspect) {
        return getAEStackFromAspect(aspect, Integer.MAX_VALUE);
    }
    
    public static <T extends IAEStack<T>, C extends IStorageChannel<T>> C getStorageChannel(final Class<C> clazz) {
        return (C)AEApi.instance().storage().getStorageChannel((Class)clazz);
    }
    
    public static <T extends IAEStack<T>> IItemList<T> getList(final IStorageChannel<T> channel) {
        return (IItemList<T>)channel.createList();
    }
    
    public static <T extends IAEStack<T>, C extends IStorageChannel<T>> IItemList<T> getList(final Class<C> clazz) {
        return getList((appeng.api.storage.IStorageChannel<T>)getStorageChannel((Class<IStorageChannel<T>>)clazz));
    }
    
    public static KeyBinding getFocusKeyBinding() {
        if (AEUtil.focusKeyBinding == null) {
            for (final KeyBinding key : Minecraft.func_71410_x().field_71474_y.field_74324_K) {
                if (key.func_151466_e().equalsIgnoreCase("key.appliedenergistics2.category") && key.func_151464_g().equalsIgnoreCase("key.toggle_focus.desc")) {
                    AEUtil.focusKeyBinding = key;
                    break;
                }
            }
        }
        return AEUtil.focusKeyBinding;
    }
    
    public static boolean clearIntoMEInventory(final IItemHandler handler, final IMEInventory<IAEItemStack> inv, final IActionSource src) {
        Preconditions.checkNotNull((Object)handler);
        Preconditions.checkNotNull((Object)inv);
        Preconditions.checkNotNull((Object)src);
        if (handler.getSlots() < 1) {
            return true;
        }
        for (int slot = 0; slot < handler.getSlots(); ++slot) {
            final ItemStack stack = handler.getStackInSlot(slot).func_77946_l();
            if (!stack.func_190926_b()) {
                final IAEItemStack aeStack = (IAEItemStack)getStorageChannel(IItemStorageChannel.class).createStack((Object)stack);
                if (aeStack == null || aeStack.getStackSize() != stack.func_190916_E()) {
                    ThELog.warn("Failed to create IAEItemStack for {}, report to developer!", stack.toString());
                    return false;
                }
                final IAEItemStack returned = inventoryInsert(aeStack, inv, src);
                if (returned != null && returned.getStackSize() > 0L) {
                    handler.extractItem(slot, Math.toIntExact(stack.func_190916_E() - returned.getStackSize()), false);
                    return false;
                }
                handler.extractItem(slot, stack.func_190916_E(), false);
            }
        }
        return true;
    }
    
    public static boolean isWrench(final ItemStack stack, final EntityPlayer player, final BlockPos pos) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof IAEWrench && ((IAEWrench)stack.func_77973_b()).canWrench(stack, player, pos);
    }
}
