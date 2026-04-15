// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeExperience;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerExperience extends StatTracker
{
    public static HashMap<LivingArmour, Integer> changeMap;
    public static int[] experienceRequired;
    public double totalExperienceGained;
    
    public StatTrackerExperience() {
        this.totalExperienceGained = 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.experienced";
    }
    
    @Override
    public void resetTracker() {
        this.totalExperienceGained = 0.0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalExperienceGained = tag.func_74769_h("bloodmagic.tracker.experienced");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("bloodmagic.tracker.experienced", this.totalExperienceGained);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerExperience.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerExperience.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalExperienceGained += Math.abs(StatTrackerExperience.changeMap.get(livingArmour));
                StatTrackerExperience.changeMap.put(livingArmour, 0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerExperience.changeMap.containsKey(livingArmour)) {
            StatTrackerExperience.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalExperienceGained >= StatTrackerExperience.experienceRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeExperience(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalExperienceGained, StatTrackerExperience.experienceRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.experienced");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeExperience) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerExperience.experienceRequired.length) {
                this.totalExperienceGained = Math.max(this.totalExperienceGained, StatTrackerExperience.experienceRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final int exp) {
        StatTrackerExperience.changeMap.put(armour, StatTrackerExperience.changeMap.containsKey(armour) ? (StatTrackerExperience.changeMap.get(armour) + exp) : exp);
    }
    
    static {
        StatTrackerExperience.changeMap = new HashMap<LivingArmour, Integer>();
        StatTrackerExperience.experienceRequired = new int[] { 100, 400, 1000, 1600, 3200, 5000, 7000, 9200, 11500, 140000 };
    }
}
