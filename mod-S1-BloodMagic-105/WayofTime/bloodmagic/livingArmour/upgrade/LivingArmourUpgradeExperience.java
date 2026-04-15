// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeExperience extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] experienceModifier;
    
    public LivingArmourUpgradeExperience(final int level) {
        super(level);
    }
    
    public double getExperienceModifier() {
        return LivingArmourUpgradeExperience.experienceModifier[this.level];
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.experienced";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeExperience.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeExperience.tooltipBase + "experienced";
    }
    
    static {
        costs = new int[] { 7, 13, 22, 40, 65, 90, 130, 180, 250, 350 };
        experienceModifier = new double[] { 0.15, 0.3, 0.45, 0.6, 0.75, 0.9, 1.05, 1.2, 1.35, 1.5 };
    }
}
