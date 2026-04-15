// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.power;

import net.minecraft.item.Item;
import scala.Predef$;
import scala.runtime.RichFloat$;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.Misc$;
import net.minecraft.item.ItemStack;

public abstract class ItemPoweredBase$class
{
    public static int getCharge(final ItemPoweredBase $this, final ItemStack stack) {
        if (!stack.func_77942_o()) {
            $this.setCharge(stack, 0);
        }
        return BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(stack.func_77978_p().func_74762_e("charge")), BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger($this.maxCharge()), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$));
    }
    
    public static void useCharge(final ItemPoweredBase $this, final ItemStack stack, final int uses, final EntityLivingBase player) {
        $this.setCharge(stack, BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger($this.getCharge(stack) - uses * $this.mjPerCharge()), BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger($this.maxCharge()), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$)));
    }
    
    public static int useCharge$default$2(final ItemPoweredBase $this) {
        return 1;
    }
    
    public static boolean hasCharges(final ItemPoweredBase $this, final ItemStack stack) {
        return $this.getCharge(stack) >= $this.mjPerCharge();
    }
    
    public static void setCharge(final ItemPoweredBase $this, final ItemStack stack, final int charge) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74768_a("charge", charge);
        $this.updateDamage(stack);
    }
    
    public static void updateDamage(final ItemPoweredBase $this, final ItemStack stack) {
        $this.setDamage(stack, BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(100 * (1 - $this.getCharge(stack) / (float)$this.maxCharge())))), BoxesRunTime.boxToInteger(1), BoxesRunTime.boxToInteger(100), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$)));
    }
    
    public static ItemStack stackWithCharge(final ItemPoweredBase $this, final int charge) {
        final ItemStack n = new ItemStack((Item)$this);
        $this.setCharge(n, charge);
        return n;
    }
    
    public static void setDamage(final ItemPoweredBase $this, final ItemStack stack, final int damage) {
        $this.net$bdew$lib$power$ItemPoweredBase$$super$setDamage(stack, BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(damage), BoxesRunTime.boxToInteger(1), BoxesRunTime.boxToInteger(100), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$)));
    }
    
    public static void $init$(final ItemPoweredBase $this) {
    }
}
