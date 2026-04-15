// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import thecodex6824.thaumicaugmentation.common.capability.WardAuthenticatorKey;
import thecodex6824.thaumicaugmentation.api.item.IWardAuthenticator;
import thecodex6824.thaumicaugmentation.common.item.ItemKey;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityWardAuthenticator;
import thecodex6824.thaumicaugmentation.common.capability.WardAuthenticatorThaumiumKey;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class ThaumiumKeyCopyRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 3;
    }
    
    protected boolean isThaumiumKeyValid(final ItemStack key) {
        return key.getCapability((Capability)CapabilityWardAuthenticator.WARD_AUTHENTICATOR, (EnumFacing)null) instanceof WardAuthenticatorThaumiumKey;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        boolean hasEmptyThaumiumKey = false;
        ItemStack thaumiumKey = ItemStack.field_190927_a;
        ItemStack brassKey = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!(stack.func_77973_b() instanceof ItemKey)) {
                    return false;
                }
                if (stack.func_77960_j() == 2) {
                    if (!stack.func_77942_o() && !hasEmptyThaumiumKey) {
                        hasEmptyThaumiumKey = true;
                    }
                    else {
                        if (!this.isThaumiumKeyValid(stack) || !thaumiumKey.func_190926_b()) {
                            return false;
                        }
                        thaumiumKey = stack;
                    }
                }
                else {
                    if (stack.func_77960_j() != 1 || !brassKey.func_190926_b()) {
                        return false;
                    }
                    final IWardAuthenticator key = (IWardAuthenticator)stack.getCapability((Capability)CapabilityWardAuthenticator.WARD_AUTHENTICATOR, (EnumFacing)null);
                    if (key instanceof WardAuthenticatorKey && ((WardAuthenticatorKey)key).hasOwner()) {
                        brassKey = stack;
                    }
                }
            }
        }
        if (hasEmptyThaumiumKey && !thaumiumKey.func_190926_b() && !brassKey.func_190926_b()) {
            final WardAuthenticatorKey brass = (WardAuthenticatorKey)brassKey.getCapability((Capability)CapabilityWardAuthenticator.WARD_AUTHENTICATOR, (EnumFacing)null);
            final WardAuthenticatorKey thaum = (WardAuthenticatorKey)thaumiumKey.getCapability((Capability)CapabilityWardAuthenticator.WARD_AUTHENTICATOR, (EnumFacing)null);
            return brass.getOwner().equals(thaum.getOwner());
        }
        return false;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack emptyThaumiumKey = ItemStack.field_190927_a;
        ItemStack thaumiumKey = ItemStack.field_190927_a;
        ItemStack brassKey = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!(stack.func_77973_b() instanceof ItemKey)) {
                    return ItemStack.field_190927_a;
                }
                if (stack.func_77960_j() == 2) {
                    if (!stack.func_77942_o() && emptyThaumiumKey.func_190926_b()) {
                        emptyThaumiumKey = stack;
                    }
                    else {
                        if (!this.isThaumiumKeyValid(stack) || !thaumiumKey.func_190926_b()) {
                            return ItemStack.field_190927_a;
                        }
                        thaumiumKey = stack;
                    }
                }
                else {
                    if (stack.func_77960_j() != 1 || !brassKey.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    final IWardAuthenticator key = (IWardAuthenticator)stack.getCapability((Capability)CapabilityWardAuthenticator.WARD_AUTHENTICATOR, (EnumFacing)null);
                    if (key instanceof WardAuthenticatorKey && ((WardAuthenticatorKey)key).hasOwner()) {
                        brassKey = stack;
                    }
                }
            }
        }
        if (!emptyThaumiumKey.func_190926_b() && !thaumiumKey.func_190926_b() && !brassKey.func_190926_b()) {
            return thaumiumKey.func_77946_l();
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
