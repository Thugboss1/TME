// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.soul;

import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public class PlayerDemonWillHandler
{
    public static double getTotalDemonWill(final EnumDemonWillType type, final EntityPlayer player) {
        final NonNullList<ItemStack> inventory = (NonNullList<ItemStack>)player.field_71071_by.field_70462_a;
        double souls = 0.0;
        for (final ItemStack stack : inventory) {
            if (stack.func_77973_b() instanceof IDemonWill && ((IDemonWill)stack.func_77973_b()).getType(stack) == type) {
                souls += ((IDemonWill)stack.func_77973_b()).getWill(type, stack);
            }
            else {
                if (!(stack.func_77973_b() instanceof IDemonWillGem)) {
                    continue;
                }
                souls += ((IDemonWillGem)stack.func_77973_b()).getWill(type, stack);
            }
        }
        return souls;
    }
    
    public static EnumDemonWillType getLargestWillType(final EntityPlayer player) {
        EnumDemonWillType type = EnumDemonWillType.DEFAULT;
        final double max = getTotalDemonWill(type, player);
        for (final EnumDemonWillType testType : EnumDemonWillType.values()) {
            final double value = getTotalDemonWill(testType, player);
            if (value > max) {
                type = testType;
            }
        }
        return type;
    }
    
    public static boolean isDemonWillFull(final EnumDemonWillType type, final EntityPlayer player) {
        final NonNullList<ItemStack> inventory = (NonNullList<ItemStack>)player.field_71071_by.field_70462_a;
        boolean hasGem = false;
        for (final ItemStack stack : inventory) {
            if (stack.func_77973_b() instanceof IDemonWillGem) {
                hasGem = true;
                if (((IDemonWillGem)stack.func_77973_b()).getWill(type, stack) < ((IDemonWillGem)stack.func_77973_b()).getMaxWill(type, stack)) {
                    return false;
                }
                continue;
            }
        }
        return hasGem;
    }
    
    public static double consumeDemonWill(final EnumDemonWillType type, final EntityPlayer player, final double amount) {
        double consumed = 0.0;
        final NonNullList<ItemStack> inventory = (NonNullList<ItemStack>)player.field_71071_by.field_70462_a;
        for (int i = 0; i < inventory.size(); ++i) {
            if (consumed >= amount) {
                return consumed;
            }
            final ItemStack stack = (ItemStack)inventory.get(i);
            if (stack.func_77973_b() instanceof IDemonWill && ((IDemonWill)stack.func_77973_b()).getType(stack) == type) {
                consumed += ((IDemonWill)stack.func_77973_b()).drainWill(type, stack, amount - consumed);
                if (((IDemonWill)stack.func_77973_b()).getWill(type, stack) <= 0.0) {
                    inventory.set(i, (Object)ItemStack.field_190927_a);
                }
            }
            else if (stack.func_77973_b() instanceof IDemonWillGem) {
                consumed += ((IDemonWillGem)stack.func_77973_b()).drainWill(type, stack, amount - consumed, true);
            }
        }
        return consumed;
    }
    
    public static ItemStack addDemonWill(final EntityPlayer player, final ItemStack willStack) {
        if (willStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final NonNullList<ItemStack> inventory = (NonNullList<ItemStack>)player.field_71071_by.field_70462_a;
        for (final ItemStack stack : inventory) {
            if (stack.func_77973_b() instanceof IDemonWillGem) {
                final ItemStack newStack = ((IDemonWillGem)stack.func_77973_b()).fillDemonWillGem(stack, willStack);
                if (newStack.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                continue;
            }
        }
        return willStack;
    }
    
    public static double addDemonWill(final EnumDemonWillType type, final EntityPlayer player, final double amount) {
        final NonNullList<ItemStack> inventory = (NonNullList<ItemStack>)player.field_71071_by.field_70462_a;
        double remaining = amount;
        for (final ItemStack stack : inventory) {
            if (stack.func_77973_b() instanceof IDemonWillGem) {
                remaining -= ((IDemonWillGem)stack.func_77973_b()).fillWill(type, stack, remaining, true);
                if (remaining <= 0.0) {
                    break;
                }
                continue;
            }
        }
        return amount - remaining;
    }
    
    public static double addDemonWill(final EnumDemonWillType type, final EntityPlayer player, final double amount, final ItemStack ignored) {
        final NonNullList<ItemStack> inventory = (NonNullList<ItemStack>)player.field_71071_by.field_70462_a;
        double remaining = amount;
        for (final ItemStack stack : inventory) {
            if (!stack.equals(ignored) && stack.func_77973_b() instanceof IDemonWillGem) {
                remaining -= ((IDemonWillGem)stack.func_77973_b()).fillWill(type, stack, remaining, true);
                if (remaining <= 0.0) {
                    break;
                }
                continue;
            }
        }
        return amount - remaining;
    }
}
