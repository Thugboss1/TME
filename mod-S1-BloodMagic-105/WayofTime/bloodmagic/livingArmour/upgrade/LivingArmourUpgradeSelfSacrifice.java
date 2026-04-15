// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeSelfSacrifice extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] sacrificeModifier;
    
    public LivingArmourUpgradeSelfSacrifice(final int level) {
        super(level);
    }
    
    public double getSacrificeModifier() {
        return LivingArmourUpgradeSelfSacrifice.sacrificeModifier[this.level];
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.selfSacrifice";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeSelfSacrifice.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeSelfSacrifice.tooltipBase + "selfSacrifice";
    }
    
    static {
        costs = new int[] { 7, 13, 22, 40, 65, 90, 130, 180, 250, 350 };
        sacrificeModifier = new double[] { 0.15, 0.3, 0.45, 0.6, 0.75, 0.9, 1.05, 1.2, 1.35, 1.5 };
    }
}
