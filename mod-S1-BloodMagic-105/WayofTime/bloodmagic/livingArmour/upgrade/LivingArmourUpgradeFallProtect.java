// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeFallProtect extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final float[] protectionLevel;
    
    public LivingArmourUpgradeFallProtect(final int level) {
        super(level);
    }
    
    public float getDamageMultiplier() {
        return 1.0f - LivingArmourUpgradeFallProtect.protectionLevel[this.level];
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.fallProtect";
    }
    
    @Override
    public int getMaxTier() {
        return 5;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeFallProtect.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeFallProtect.tooltipBase + "fallProtect";
    }
    
    static {
        costs = new int[] { 2, 5, 9, 15, 25 };
        protectionLevel = new float[] { 0.2f, 0.4f, 0.6f, 0.8f, 1.0f };
    }
}
