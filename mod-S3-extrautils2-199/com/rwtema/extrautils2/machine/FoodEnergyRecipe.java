// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import java.util.function.Predicate;
import java.util.Collection;
import net.minecraft.init.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.api.machine.XUMachineGenerators;

class FoodEnergyRecipe extends EnergyBaseRecipe
{
    public FoodEnergyRecipe() {
        super(XUMachineGenerators.INPUT_ITEM);
    }
    
    public static int nerfLevels(double energy, final double maxLevel) {
        if (energy < maxLevel) {
            return (int)Math.ceil(energy);
        }
        double f = 1.0;
        double totalEnergy = 0.0;
        while (energy > maxLevel) {
            totalEnergy += maxLevel / f;
            energy -= maxLevel;
            ++f;
        }
        totalEnergy += energy / f;
        return (int)Math.ceil(totalEnergy);
    }
    
    @Override
    public int getEnergyOutput(@Nonnull final ItemStack itemStack) {
        final Item item = itemStack.func_77973_b();
        if (!(item instanceof ItemFood)) {
            return 0;
        }
        final ItemFood food = (ItemFood)item;
        if (!this.isValid(food)) {
            return 0;
        }
        final int healAmount = this.getHealAmount(itemStack, food);
        return nerfLevels(healAmount * this.getSaturationModifier(itemStack, food) * 8000.0f, 64000.0);
    }
    
    private float getSaturationModifier(@Nonnull final ItemStack itemStack, final ItemFood food) {
        float saturationModifier = food.func_150906_h(itemStack);
        final PotionEffect potionId = food.field_77851_ca;
        if (potionId != null) {
            final Potion potion = potionId.func_188419_a();
            if (potion == MobEffects.field_76443_y) {
                saturationModifier = Math.max(1.0f, saturationModifier);
            }
        }
        return saturationModifier;
    }
    
    private int getHealAmount(@Nonnull final ItemStack itemStack, final ItemFood food) {
        float healAmount = (float)food.func_150905_g(itemStack);
        final PotionEffect potionId = food.field_77851_ca;
        if (potionId != null) {
            final Potion potion = potionId.func_188419_a();
            if (potion == MobEffects.field_76432_h) {
                healAmount += Math.min(4 << potionId.func_76458_c(), 20);
            }
            else if (potion == MobEffects.field_76443_y) {
                healAmount += (potionId.func_76458_c() + 1) / 2.0f;
            }
            else if (potion == MobEffects.field_76428_l) {
                healAmount += potionId.func_76459_b() / (float)(50 >> potionId.func_76458_c()) / 4.0f;
            }
            else if (potion == MobEffects.field_76444_x) {
                healAmount += (potionId.func_76458_c() + 1) / 2.0f;
            }
            else {
                ++healAmount;
            }
        }
        if (food == Items.field_151153_ao) {
            if (itemStack.func_77960_j() > 0) {
                healAmount += 12.0f;
            }
            else {
                healAmount += 3.0f;
            }
        }
        return (int)(healAmount + 0.5f);
    }
    
    @Override
    protected float getEnergyRate(@Nonnull final ItemStack stack) {
        final Item item = stack.func_77973_b();
        if (!(item instanceof ItemFood)) {
            return 0.0f;
        }
        final ItemFood food = (ItemFood)item;
        final int healAmount = this.getHealAmount(stack, food);
        return (float)Math.max(nerfLevels(healAmount * 8, 64.0), 1);
    }
    
    public boolean isValid(final ItemFood food) {
        return food.field_77851_ca == null || !food.field_77851_ca.func_188419_a().func_76398_f();
    }
    
    @Nonnull
    @Override
    public Collection<ItemStack> getInputValues() {
        return EnergyBaseRecipe.getCreativeStacks(null, item -> item instanceof ItemFood && this.isValid((ItemFood)item));
    }
}
