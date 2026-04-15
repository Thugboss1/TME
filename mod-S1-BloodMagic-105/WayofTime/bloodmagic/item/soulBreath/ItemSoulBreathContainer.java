// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.soulBreath;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.soul.ISoulBreathContainer;
import net.minecraft.item.Item;

public abstract class ItemSoulBreathContainer extends Item implements ISoulBreathContainer
{
    public double getBreath(final ItemStack stack) {
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("breath");
    }
    
    public void setBreath(final ItemStack stack, final double amount) {
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("breath", amount);
    }
    
    public double drainBreath(final ItemStack stack, final double drainAmount, final boolean doDrain) {
        final double breath = this.getBreath(stack);
        final double breathDrained = Math.min(drainAmount, breath);
        if (doDrain) {
            this.setBreath(stack, breath - breathDrained);
        }
        return breathDrained;
    }
    
    public double fillBreath(final ItemStack stack, final double fillAmount, final boolean doFill) {
        final double current = this.getBreath(stack);
        final double maxBreath = this.getMaxBreath(stack);
        final double filled = Math.min(fillAmount, maxBreath - current);
        if (doFill) {
            this.setBreath(stack, filled + current);
        }
        return filled;
    }
    
    public boolean showDurabilityBar(final ItemStack stack) {
        return true;
    }
    
    public double getDurabilityForDisplay(final ItemStack stack) {
        final double maxWill = this.getMaxBreath(stack);
        if (maxWill <= 0.0) {
            return 1.0;
        }
        return 1.0 - this.getBreath(stack) / maxWill;
    }
}
