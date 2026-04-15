// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import net.minecraft.tileentity.TileEntityFurnace;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import codechicken.lib.vec.Vector3;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.item.Item;
import java.util.function.Predicate;
import net.minecraft.entity.EntityLivingBase;

public class ItemUtils
{
    public static boolean isPlayerHolding(final EntityLivingBase entity, final Predicate<Item> predicate) {
        for (final EnumHand hand : EnumHand.values()) {
            final ItemStack stack = entity.func_184586_b(hand);
            if (!stack.func_190926_b() && predicate.test(stack.func_77973_b())) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isPlayerHoldingSomething(final EntityPlayer player) {
        return !player.func_184614_ca().func_190926_b() || !player.func_184592_cb().func_190926_b();
    }
    
    @Nonnull
    public static ItemStack getHeldStack(final EntityPlayer player) {
        ItemStack stack = player.func_184614_ca();
        if (stack.func_190926_b()) {
            stack = player.func_184592_cb();
        }
        return stack;
    }
    
    public static void dropItem(final ItemStack stack, final World world, final Vector3 dropLocation) {
        final EntityItem item = new EntityItem(world, dropLocation.x, dropLocation.y, dropLocation.z, stack);
        item.field_70159_w = world.field_73012_v.nextGaussian() * 0.05;
        item.field_70181_x = world.field_73012_v.nextGaussian() * 0.05 + 0.20000000298023224;
        item.field_70179_y = world.field_73012_v.nextGaussian() * 0.05;
        world.func_72838_d((Entity)item);
    }
    
    public static void dropItem(final World world, final BlockPos pos, @Nonnull final ItemStack stack, final double velocity) {
        final double xVelocity = world.field_73012_v.nextFloat() * velocity + (1.0 - velocity) * 0.5;
        final double yVelocity = world.field_73012_v.nextFloat() * velocity + (1.0 - velocity) * 0.5;
        final double zVelocity = world.field_73012_v.nextFloat() * velocity + (1.0 - velocity) * 0.5;
        final EntityItem entityItem = new EntityItem(world, pos.func_177958_n() + xVelocity, pos.func_177956_o() + yVelocity, pos.func_177952_p() + zVelocity, stack);
        entityItem.func_174867_a(10);
        world.func_72838_d((Entity)entityItem);
    }
    
    public static void dropItem(final World world, final BlockPos pos, @Nonnull final ItemStack stack) {
        dropItem(world, pos, stack, 0.7);
    }
    
    public static void dropInventory(final World world, final BlockPos pos, final IInventory inventory) {
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_190916_E() > 0) {
                dropItem(world, pos, stack);
            }
        }
    }
    
    public static ItemStack copyStack(@Nonnull ItemStack stack, final int quantity) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        stack = stack.func_77946_l();
        stack.func_190920_e(quantity);
        return stack;
    }
    
    public static void ejectItem(final World world, final BlockPos pos, @Nonnull final ItemStack stack, final EnumFacing dir) {
        pos.func_177972_a(dir);
        final EntityItem entity = new EntityItem(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, stack);
        entity.field_70159_w = 0.0;
        entity.field_70181_x = 0.0;
        entity.field_70179_y = 0.0;
        switch (dir) {
            case DOWN: {
                entity.field_70181_x = -0.3;
                break;
            }
            case UP: {
                entity.field_70181_x = 0.3;
                break;
            }
            case NORTH: {
                entity.field_70179_y = -0.3;
                break;
            }
            case SOUTH: {
                entity.field_70179_y = 0.3;
                break;
            }
            case WEST: {
                entity.field_70159_w = -0.3;
                break;
            }
            case EAST: {
                entity.field_70159_w = 0.3;
                break;
            }
        }
        entity.func_174867_a(10);
        world.func_72838_d((Entity)entity);
    }
    
    public static void ejectItems(final World world, final BlockPos pos, final List<ItemStack> stacks, final EnumFacing dir) {
        for (final ItemStack stack : stacks) {
            ejectItem(world, pos, stack, dir);
        }
    }
    
    public static int getBurnTime(@Nonnull final ItemStack itemStack) {
        return TileEntityFurnace.func_145952_a(itemStack);
    }
    
    public static int compareItemStack(@Nonnull final ItemStack stack1, @Nonnull final ItemStack stack2) {
        final int itemStack1ID = Item.func_150891_b(stack1.func_77973_b());
        final int itemStack2ID = Item.func_150891_b(stack1.func_77973_b());
        return (itemStack1ID != itemStack2ID) ? (itemStack1ID - itemStack2ID) : ((stack1.func_77952_i() == stack2.func_77952_i()) ? 0 : (stack1.func_77973_b().func_77614_k() ? (stack1.func_77952_i() - stack2.func_77952_i()) : 0));
    }
    
    public static boolean areStacksSameType(@Nonnull final ItemStack stack1, @Nonnull final ItemStack stack2) {
        return !stack1.func_190926_b() && !stack2.func_190926_b() && stack1.func_77973_b() == stack2.func_77973_b() && (!stack2.func_77981_g() || stack2.func_77952_i() == stack1.func_77952_i()) && ItemStack.func_77970_a(stack2, stack1);
    }
    
    public static boolean areStacksSameTypeCrafting(@Nonnull final ItemStack stack1, @Nonnull final ItemStack stack2) {
        return !stack1.func_190926_b() && !stack2.func_190926_b() && stack1.func_77973_b() == stack2.func_77973_b() && (stack1.func_77952_i() == stack2.func_77952_i() || stack1.func_77952_i() == 32767 || stack2.func_77952_i() == 32767 || stack1.func_77973_b().func_77645_m());
    }
}
