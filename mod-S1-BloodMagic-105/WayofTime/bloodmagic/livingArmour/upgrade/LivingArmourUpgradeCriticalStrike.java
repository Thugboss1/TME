// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeCriticalStrike extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] damageBoost;
    
    public LivingArmourUpgradeCriticalStrike(final int level) {
        super(level);
    }
    
    @Override
    public double getAdditionalDamageOnHit(final double damage, final EntityPlayer wearer, final EntityLivingBase hitEntity, final ItemStack weapon) {
        final boolean flag = wearer.field_70143_R > 0.0f && !wearer.field_70122_E && !wearer.func_70617_f_() && !wearer.func_70090_H() && !wearer.func_70644_a(MobEffects.field_76440_q) && !wearer.func_184218_aH() && !wearer.func_70051_ag();
        if (flag) {
            return this.getDamageModifier() * damage;
        }
        return 0.0;
    }
    
    public double getDamageModifier() {
        return LivingArmourUpgradeCriticalStrike.damageBoost[this.level];
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.criticalStrike";
    }
    
    @Override
    public int getMaxTier() {
        return 5;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeCriticalStrike.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeCriticalStrike.tooltipBase + "criticalStrike";
    }
    
    static {
        costs = new int[] { 5, 12, 22, 35, 49 };
        damageBoost = new double[] { 0.1, 0.2, 0.3, 0.4, 0.5 };
    }
}
