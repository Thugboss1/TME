// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.capability.WardAuthenticatorKey;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityWardAuthenticator;
import thecodex6824.thaumicaugmentation.api.item.IWardAuthenticator;
import thecodex6824.thaumicaugmentation.common.item.ItemKey;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class AuthorizedKeyCreationRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        boolean hasIronKey = false;
        boolean hasBrassKey = false;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!(stack.func_77973_b() instanceof ItemKey)) {
                    return false;
                }
                if (stack.func_77960_j() == 0 && !hasIronKey) {
                    final IWardAuthenticator key = (IWardAuthenticator)stack.getCapability((Capability)CapabilityWardAuthenticator.WARD_AUTHENTICATOR, (EnumFacing)null);
                    if (key instanceof WardAuthenticatorKey && !((WardAuthenticatorKey)key).hasOwner()) {
                        hasIronKey = true;
                    }
                }
                else {
                    if (stack.func_77960_j() != 1 || hasBrassKey) {
                        return false;
                    }
                    final IWardAuthenticator key = (IWardAuthenticator)stack.getCapability((Capability)CapabilityWardAuthenticator.WARD_AUTHENTICATOR, (EnumFacing)null);
                    if (key instanceof WardAuthenticatorKey && ((WardAuthenticatorKey)key).hasOwner()) {
                        hasBrassKey = true;
                    }
                }
            }
        }
        return hasIronKey && hasBrassKey;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack ironKey = ItemStack.field_190927_a;
        ItemStack brassKey = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                if (!(stack.func_77973_b() instanceof ItemKey)) {
                    return ItemStack.field_190927_a;
                }
                if (stack.func_77960_j() == 0 && ironKey.func_190926_b()) {
                    final IWardAuthenticator key = (IWardAuthenticator)stack.getCapability((Capability)CapabilityWardAuthenticator.WARD_AUTHENTICATOR, (EnumFacing)null);
                    if (key instanceof WardAuthenticatorKey && !((WardAuthenticatorKey)key).hasOwner()) {
                        ironKey = stack;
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
        if (!ironKey.func_190926_b() && !brassKey.func_190926_b()) {
            final ItemStack output = brassKey.func_77946_l();
            output.func_77964_b(0);
            return output;
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
