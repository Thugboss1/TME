// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeArrowProtect extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] protectionLevel;
    
    public LivingArmourUpgradeArrowProtect(final int level) {
        super(level);
    }
    
    @Override
    public double getArmourProtection(final EntityLivingBase wearer, final DamageSource source) {
        if (source.func_76352_a()) {
            return LivingArmourUpgradeArrowProtect.protectionLevel[this.level];
        }
        return 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.arrowProtect";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeArrowProtect.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeArrowProtect.tooltipBase + "arrowProtect";
    }
    
    static {
        costs = new int[] { 4, 9, 16, 30, 60, 90, 125, 165, 210, 250 };
        protectionLevel = new double[] { 0.1, 0.3, 0.4, 0.5, 0.6, 0.7, 0.75, 0.77, 0.8, 0.83 };
    }
}
