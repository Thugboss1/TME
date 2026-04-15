// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items;

import java.util.Random;
import scala.collection.immutable.IndexedSeq$;
import scala.package$;
import scala.collection.IterableLike;
import scala.Option;
import scala.Function0;
import net.minecraft.inventory.ISidedInventory;
import net.bdew.lib.Misc$;
import scala.collection.AbstractSeq;
import scala.collection.immutable.Seq;
import net.minecraft.util.EnumFacing;
import scala.Predef$;
import scala.runtime.RichInt$;
import scala.runtime.ObjectRef;
import net.minecraftforge.items.IItemHandler;
import scala.runtime.NonLocalReturnControl;
import scala.Function1;
import scala.collection.Iterable;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ItemUtils$
{
    public static final ItemUtils$ MODULE$;
    
    static {
        new ItemUtils$();
    }
    
    public void throwItemAt(final World world, final BlockPos pos, final ItemStack stack) {
        if (stack.func_190926_b() || world.field_72995_K) {
            return;
        }
        final double dx = world.field_73012_v.nextFloat() * 0.8;
        final double dy = world.field_73012_v.nextFloat() * 0.8;
        final double dz = world.field_73012_v.nextFloat() * 0.8;
        final EntityItem entity = new EntityItem(world, pos.func_177958_n() + dx, pos.func_177956_o() + dy, pos.func_177952_p() + dz, stack);
        ((Entity)entity).field_70159_w = world.field_73012_v.nextGaussian() * 0.05;
        ((Entity)entity).field_70181_x = world.field_73012_v.nextGaussian() * 0.05 + 0.2;
        ((Entity)entity).field_70179_y = world.field_73012_v.nextGaussian() * 0.05;
        world.func_72838_d((Entity)entity);
    }
    
    public void dropItemToPlayer(final World world, final EntityPlayer player, final ItemStack stack) {
        if (stack.func_190926_b() || world.field_72995_K) {
            return;
        }
        world.func_72838_d((Entity)new EntityItem(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, stack));
    }
    
    public boolean isSameItem(final ItemStack stack1, final ItemStack stack2) {
        if (stack1.func_190926_b() || stack2.func_190926_b()) {
            return stack1.func_190926_b() == stack2.func_190926_b();
        }
        final Item func_77973_b = stack1.func_77973_b();
        final Item func_77973_b2 = stack2.func_77973_b();
        if (func_77973_b == null) {
            if (func_77973_b2 != null) {
                return false;
            }
        }
        else if (!func_77973_b.equals(func_77973_b2)) {
            return false;
        }
        return (!stack1.func_77981_g() || stack2.func_77952_i() == stack1.func_77952_i()) && ItemStack.func_77970_a(stack2, stack1);
    }
    
    public ItemStack addStackToSlots(final ItemStack stack, final IInventory inv, final Iterable<Object> slots, final boolean checkValid) {
        final Object o = new Object();
        try {
            if (stack.func_190926_b()) {
                return stack;
            }
            slots.withFilter((Function1)new ItemUtils$$anonfun$addStackToSlots.ItemUtils$$anonfun$addStackToSlots$1(stack, inv, checkValid)).foreach((Function1)new ItemUtils$$anonfun$addStackToSlots.ItemUtils$$anonfun$addStackToSlots$2(stack, inv, o));
            slots.withFilter((Function1)new ItemUtils$$anonfun$addStackToSlots.ItemUtils$$anonfun$addStackToSlots$3(stack, inv, checkValid)).foreach((Function1)new ItemUtils$$anonfun$addStackToSlots.ItemUtils$$anonfun$addStackToSlots$4(stack, inv, o));
            return stack;
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() == o) {
                return (ItemStack)nonLocalReturnControl.value();
            }
            throw nonLocalReturnControl;
        }
    }
    
    public ItemStack addStackToHandler(final ItemStack stack, final IItemHandler inv, final Iterable<Object> slots) {
        final Object o = new Object();
        try {
            if (stack.func_190926_b()) {
                return stack;
            }
            final ObjectRef left = ObjectRef.create((Object)stack.func_77946_l());
            slots.withFilter((Function1)new ItemUtils$$anonfun$addStackToHandler.ItemUtils$$anonfun$addStackToHandler$1(stack, inv)).foreach((Function1)new ItemUtils$$anonfun$addStackToHandler.ItemUtils$$anonfun$addStackToHandler$2(inv, left, o));
            slots.withFilter((Function1)new ItemUtils$$anonfun$addStackToHandler.ItemUtils$$anonfun$addStackToHandler$3(inv)).foreach((Function1)new ItemUtils$$anonfun$addStackToHandler.ItemUtils$$anonfun$addStackToHandler$4(inv, left, o));
            return (ItemStack)left.elem;
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() == o) {
                return (ItemStack)nonLocalReturnControl.value();
            }
            throw nonLocalReturnControl;
        }
    }
    
    public ItemStack addStackToHandler(final ItemStack stack, final IItemHandler inv) {
        return this.addStackToHandler(stack, inv, (Iterable<Object>)RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), inv.getSlots()));
    }
    
    public Seq<Object> getAccessibleSlotsFromSide(final IInventory inv, final EnumFacing side) {
        return (Seq<Object>)Misc$.MODULE$.asInstanceOpt(inv, ISidedInventory.class).map((Function1)new ItemUtils$$anonfun$getAccessibleSlotsFromSide.ItemUtils$$anonfun$getAccessibleSlotsFromSide$1(side)).getOrElse((Function0)new ItemUtils$$anonfun$getAccessibleSlotsFromSide.ItemUtils$$anonfun$getAccessibleSlotsFromSide$2(inv));
    }
    
    public Option<Object> findItemInInventory(final IInventory inv, final Item item) {
        return (Option<Object>)((IterableLike)package$.MODULE$.Range().apply(0, inv.func_70302_i_()).map((Function1)new ItemUtils$$anonfun$findItemInInventory.ItemUtils$$anonfun$findItemInInventory$1(inv), IndexedSeq$.MODULE$.canBuildFrom())).find((Function1)new ItemUtils$$anonfun$findItemInInventory.ItemUtils$$anonfun$findItemInInventory$2(item)).map((Function1)new ItemUtils$$anonfun$findItemInInventory.ItemUtils$$anonfun$findItemInInventory$3());
    }
    
    public ItemStack copyWithRandomSize(final ItemStack template, final int max, final Random rand) {
        final int newSize = rand.nextInt(max);
        final ItemStack newStack = template.func_77946_l();
        newStack.func_190920_e((newSize > newStack.func_77976_d()) ? newStack.func_77976_d() : ((newSize <= 0) ? 1 : newSize));
        return newStack;
    }
    
    private ItemUtils$() {
        MODULE$ = this;
    }
}
