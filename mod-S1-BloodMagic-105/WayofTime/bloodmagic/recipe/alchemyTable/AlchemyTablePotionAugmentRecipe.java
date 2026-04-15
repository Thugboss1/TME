// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.recipe.alchemyTable;

import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import java.util.Iterator;
import WayofTime.bloodmagic.potion.BMPotionUtils;
import net.minecraft.potion.PotionUtils;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.potion.PotionEffect;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.potion.Potion;

public class AlchemyTablePotionAugmentRecipe extends AlchemyTablePotionRecipe
{
    protected double lengthAugment;
    protected int powerAugment;
    protected Potion wantedPotion;
    
    public AlchemyTablePotionAugmentRecipe(final int lpDrained, final int ticksRequired, final int tierRequired, final List<ItemStack> inputItems, final PotionEffect baseEffect, final double lengthAugment, final int powerAugment) {
        super(lpDrained, ticksRequired, tierRequired, inputItems, baseEffect);
        this.lengthAugment = 0.0;
        this.powerAugment = 0;
        final ArrayList<Object> recipe = new ArrayList<Object>();
        recipe.addAll(inputItems);
        recipe.add(getAugmentedPotionFlask(baseEffect));
        this.input = recipe;
        this.wantedPotion = baseEffect.func_188419_a();
        this.lengthAugment = lengthAugment;
        this.powerAugment = powerAugment;
    }
    
    public AlchemyTablePotionAugmentRecipe(final int lpDrained, final int ticksRequired, final int tierRequired, final ItemStack inputItem, final PotionEffect baseEffect, final double lengthAugment, final int powerAugment) {
        this(lpDrained, ticksRequired, tierRequired, Collections.singletonList(inputItem), baseEffect, lengthAugment, powerAugment);
    }
    
    @Override
    public boolean isPotionFlaskValidInput(final ItemStack stack) {
        final List<PotionEffect> effectList = PotionUtils.func_185189_a(stack);
        for (final PotionEffect eff : effectList) {
            if (eff.func_188419_a() == this.wantedPotion) {
                final double currentAugment = BMPotionUtils.getLengthAugment(stack, this.wantedPotion);
                return currentAugment < this.lengthAugment || eff.func_76458_c() < this.powerAugment;
            }
        }
        return false;
    }
    
    @Override
    public ItemStack getModifiedFlaskForInput(final ItemStack inputStack) {
        if (inputStack.func_190926_b()) {
            final ItemStack outputStack = new ItemStack(RegistrarBloodMagicItems.POTION_FLASK);
            final List<PotionEffect> effectList = new ArrayList<PotionEffect>();
            final int potionLength = this.wantedPotion.func_76403_b() ? 1 : BMPotionUtils.getAugmentedLength(this.baseEffect.func_76459_b(), this.lengthAugment, this.powerAugment - this.baseEffect.func_76458_c());
            effectList.add(new PotionEffect(this.wantedPotion, potionLength, this.powerAugment - this.baseEffect.func_76458_c()));
            BMPotionUtils.setEffects(outputStack, effectList);
            return outputStack;
        }
        final ItemStack outputStack = inputStack.func_77946_l();
        final List<PotionEffect> effectList = PotionUtils.func_185189_a(outputStack);
        final List<PotionEffect> newEffectList = new ArrayList<PotionEffect>();
        for (final PotionEffect effect : effectList) {
            if (effect.func_188419_a() == this.wantedPotion) {
                final double currentLengthAugment = Math.max(this.lengthAugment, BMPotionUtils.getLengthAugment(outputStack, this.wantedPotion));
                final int currentPowerAugment = Math.max(this.powerAugment, effect.func_76458_c());
                final int potionLength2 = this.wantedPotion.func_76403_b() ? 1 : BMPotionUtils.getAugmentedLength(this.baseEffect.func_76459_b(), currentLengthAugment, currentPowerAugment);
                newEffectList.add(new PotionEffect(this.wantedPotion, potionLength2, currentPowerAugment));
                BMPotionUtils.setLengthAugment(outputStack, this.wantedPotion, currentLengthAugment);
            }
            else {
                newEffectList.add(effect);
            }
        }
        BMPotionUtils.setEffects(outputStack, newEffectList);
        return outputStack;
    }
    
    public static ItemStack getAugmentedPotionFlask(final PotionEffect baseEffect) {
        final ItemStack outputStack = new ItemStack(RegistrarBloodMagicItems.POTION_FLASK);
        final List<PotionEffect> effectList = new ArrayList<PotionEffect>();
        effectList.add(baseEffect);
        BMPotionUtils.setEffects(outputStack, effectList);
        return outputStack;
    }
}
