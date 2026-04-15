// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import net.minecraft.util.math.MathHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.soul.IDiscreteDemonWill;
import WayofTime.bloodmagic.soul.EnumDemonWillType;

public class ItemDemonCrystal extends Variant<EnumDemonWillType> implements IDiscreteDemonWill
{
    public ItemDemonCrystal() {
        super(EnumDemonWillType.class, "demonCrystal");
        this.func_77627_a(true);
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    @Override
    public double getWill(final ItemStack willStack) {
        return this.getDiscretization(willStack) * willStack.func_190916_E();
    }
    
    @Override
    public double drainWill(final ItemStack willStack, final double drainAmount) {
        final double discretization = this.getDiscretization(willStack);
        final int drainedNumber = (int)Math.floor(Math.min(willStack.func_190916_E() * discretization, drainAmount) / discretization);
        if (drainedNumber > 0) {
            willStack.func_190918_g(drainedNumber);
            return drainedNumber * discretization;
        }
        return 0.0;
    }
    
    @Override
    public double getDiscretization(final ItemStack willStack) {
        return 50.0;
    }
    
    @Override
    public EnumDemonWillType getType(final ItemStack willStack) {
        return EnumDemonWillType.values()[MathHelper.func_76125_a(willStack.func_77960_j(), 0, EnumDemonWillType.values().length - 1)];
    }
}
