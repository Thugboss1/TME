// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeSprintAttack extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] damageBoost;
    public static final double[] knockbackModifier;
    
    public LivingArmourUpgradeSprintAttack(final int level) {
        super(level);
    }
    
    @Override
    public double getAdditionalDamageOnHit(final double damage, final EntityPlayer wearer, final EntityLivingBase hitEntity, final ItemStack weapon) {
        if (wearer.func_70051_ag()) {
            return this.getDamageModifier();
        }
        return 0.0;
    }
    
    @Override
    public double getKnockbackOnHit(final EntityPlayer wearer, final EntityLivingBase hitEntity, final ItemStack weapon) {
        if (wearer.func_70051_ag()) {
            return this.getKnockbackModifier();
        }
        return 0.0;
    }
    
    public double getDamageModifier() {
        return LivingArmourUpgradeSprintAttack.damageBoost[this.level];
    }
    
    public double getKnockbackModifier() {
        return LivingArmourUpgradeSprintAttack.knockbackModifier[this.level];
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.sprintAttack";
    }
    
    @Override
    public int getMaxTier() {
        return 5;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeSprintAttack.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeSprintAttack.tooltipBase + "sprintAttack";
    }
    
    static {
        costs = new int[] { 3, 7, 15, 25, 40 };
        damageBoost = new double[] { 0.5, 0.75, 1.0, 1.25, 1.5 };
        knockbackModifier = new double[] { 1.0, 2.0, 3.0, 4.0, 5.0 };
    }
}
