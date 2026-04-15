// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeDigging extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final int[] digSpeedTime;
    public static final int[] digSpeedLevel;
    public static final double[] digSpeedModifier;
    public static HashMap<ILivingArmour, Boolean> changeMap;
    
    public LivingArmourUpgradeDigging(final int level) {
        super(level);
    }
    
    @Override
    public double getMiningSpeedModifier(final EntityPlayer player) {
        return LivingArmourUpgradeDigging.digSpeedModifier[this.level];
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (LivingArmourUpgradeDigging.changeMap.containsKey(livingArmour) && LivingArmourUpgradeDigging.changeMap.get(livingArmour)) {
            LivingArmourUpgradeDigging.changeMap.put(livingArmour, false);
            if (LivingArmourUpgradeDigging.digSpeedTime[this.level] > 0) {
                player.func_70690_d(new PotionEffect(MobEffects.field_76424_c, LivingArmourUpgradeDigging.digSpeedTime[this.level], LivingArmourUpgradeDigging.digSpeedLevel[this.level], false, false));
            }
        }
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.digging";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeDigging.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeDigging.tooltipBase + "digging";
    }
    
    public static void hasDug(final LivingArmour armour) {
        LivingArmourUpgradeDigging.changeMap.put(armour, true);
    }
    
    static {
        costs = new int[] { 5, 10, 18, 32, 60, 90, 140, 180, 240, 300 };
        digSpeedTime = new int[] { 0, 50, 60, 100, 100, 100, 100, 150, 150, 150 };
        digSpeedLevel = new int[] { 0, 0, 0, 1, 1, 1, 1, 1, 2, 2 };
        digSpeedModifier = new double[] { 1.1, 1.2, 1.3, 1.4, 1.5, 1.6, 1.8, 2.0, 2.2, 2.5 };
        LivingArmourUpgradeDigging.changeMap = new HashMap<ILivingArmour, Boolean>();
    }
}
