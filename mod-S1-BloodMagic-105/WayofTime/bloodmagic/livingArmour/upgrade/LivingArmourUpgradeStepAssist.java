// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeStepAssist extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final float[] assist;
    
    public LivingArmourUpgradeStepAssist(final int level) {
        super(level);
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.stepAssist";
    }
    
    @Override
    public int getMaxTier() {
        return 1;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeStepAssist.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeStepAssist.tooltipBase + "stepAssist";
    }
    
    public float getStepAssist() {
        return LivingArmourUpgradeStepAssist.assist[this.level];
    }
    
    static {
        costs = new int[] { 20 };
        assist = new float[] { 1.0031416f };
    }
}
