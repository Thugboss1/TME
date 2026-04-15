// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradePhysicalProtect extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] protectionLevel;
    
    public LivingArmourUpgradePhysicalProtect(final int level) {
        super(level);
    }
    
    @Override
    public double getArmourProtection(final EntityLivingBase wearer, final DamageSource source) {
        if (source.func_76346_g() != null && !source.func_82725_o() && !source.func_76352_a()) {
            return LivingArmourUpgradePhysicalProtect.protectionLevel[this.level];
        }
        return 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.physicalProtect";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradePhysicalProtect.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradePhysicalProtect.tooltipBase + "physicalProtect";
    }
    
    static {
        costs = new int[] { 5, 10, 18, 35, 65, 100, 140, 190, 250, 300 };
        protectionLevel = new double[] { 0.1, 0.3, 0.4, 0.5, 0.6, 0.7, 0.75, 0.77, 0.8, 0.83 };
    }
}
