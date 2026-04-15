// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.fluids;

import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModItems;
import de.teamlapen.vampirism.config.Configs;
import net.minecraft.entity.player.EntityPlayer;
import java.util.function.Consumer;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.init.Items;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.FluidStack;
import de.teamlapen.vampirism.core.ModFluids;
import net.minecraftforge.fluids.FluidUtil;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.InventoryPlayer;

public class BloodHelper
{
    public static ItemStack getBloodContainerInHotbar(final InventoryPlayer inventory) {
        for (int hotbarSize = InventoryPlayer.func_70451_h(), i = 0; i < hotbarSize; ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (!stack.func_190926_b() && canStoreBlood(stack)) {
                return stack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean canStoreBlood(@Nonnull final ItemStack stack) {
        final IFluidHandlerItem handler = FluidUtil.getFluidHandler(stack);
        return handler != null && handler.fill(new FluidStack(ModFluids.blood, 1000), false) > 0;
    }
    
    public static ItemStack getGlassBottleInHotbar(final InventoryPlayer inventory) {
        for (int hotbarSize = InventoryPlayer.func_70451_h(), i = 0; i < hotbarSize; ++i) {
            final ItemStack itemStack = inventory.func_70301_a(i);
            if (!itemStack.func_190926_b() && itemStack.func_77973_b().equals(Items.field_151069_bo)) {
                return itemStack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static int getBlood(@Nonnull final ItemStack stack) {
        final FluidStack stack2 = FluidUtil.getFluidContained(stack);
        return (stack2 == null) ? 0 : stack2.amount;
    }
    
    public static int getBlood(@Nonnull final IFluidHandler cap) {
        final FluidStack stack = cap.drain(new FluidStack(ModFluids.blood, Integer.MAX_VALUE), false);
        return (stack == null) ? 0 : stack.amount;
    }
    
    public static int drain(@Nonnull final ItemStack stack, final int amount, final boolean doDrain, final boolean exact, final Consumer<ItemStack> updateContainer) {
        if (exact && doDrain && drain(stack, amount, false, false, updateContainer) != amount) {
            return 0;
        }
        final IFluidHandlerItem handler = FluidUtil.getFluidHandler(stack);
        if (handler != null) {
            final FluidStack fluidStack = handler.drain(amount, doDrain);
            updateContainer.accept(handler.getContainer());
            return (fluidStack == null) ? 0 : fluidStack.amount;
        }
        return 0;
    }
    
    public static int fill(@Nonnull final ItemStack stack, final int amount, final boolean doFill) {
        final IFluidHandlerItem handler = FluidUtil.getFluidHandler(stack);
        if (handler != null) {
            return handler.fill(new FluidStack(ModFluids.blood, amount), doFill);
        }
        return 0;
    }
    
    public static int fillBloodIntoInventory(final EntityPlayer player, final int amt) {
        if (amt <= 0) {
            return 0;
        }
        final ItemStack stack = getBloodContainerInHotbar(player.field_71071_by);
        if (!stack.func_190926_b()) {
            final int filled = fill(stack, amt, true);
            if (filled > 0) {
                if (filled < amt) {
                    return fillBloodIntoInventory(player, amt - filled);
                }
                return 0;
            }
        }
        final ItemStack glas = getGlassBottleInHotbar(player.field_71071_by);
        if (!glas.func_190926_b() && Configs.autoConvertGlasBottles) {
            final ItemStack bloodBottle = new ItemStack((Item)ModItems.blood_bottle, 1, 0);
            final int filled2 = fill(bloodBottle, amt, true);
            if (filled2 == 0) {
                VampirismMod.log.w("BloodHelper", "Failed to fill blood bottle with blood", new Object[0]);
            }
            glas.func_190918_g(1);
            if (glas.func_190926_b()) {
                player.field_71071_by.func_184437_d(glas);
            }
            if (!player.field_71071_by.func_70441_a(bloodBottle)) {
                player.func_71019_a(bloodBottle, false);
            }
            return fillBloodIntoInventory(player, amt - filled2);
        }
        return amt;
    }
}
