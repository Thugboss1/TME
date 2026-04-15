// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeGraveDigger extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] damageBoost;
    
    public LivingArmourUpgradeGraveDigger(final int level) {
        super(level);
    }
    
    @Override
    public double getAdditionalDamageOnHit(final double damage, final EntityPlayer wearer, final EntityLivingBase hitEntity, final ItemStack weapon) {
        if (!weapon.func_190926_b() && weapon.func_77973_b() instanceof ItemSpade) {
            return this.getDamageModifier();
        }
        return 0.0;
    }
    
    public double getDamageModifier() {
        return LivingArmourUpgradeGraveDigger.damageBoost[this.level];
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.graveDigger";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeGraveDigger.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeGraveDigger.tooltipBase + "graveDigger";
    }
    
    static {
        costs = new int[] { 5, 12, 20, 35, 49, 78, 110, 160, 215, 320 };
        damageBoost = new double[] { 1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0, 8.0, 9.0, 10.0 };
    }
}
