// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeHealthboost;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerHealthboost extends StatTracker
{
    public static HashMap<LivingArmour, Double> changeMap;
    public static int[] healthedRequired;
    public double totalHealthGenned;
    
    public StatTrackerHealthboost() {
        this.totalHealthGenned = 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.health";
    }
    
    @Override
    public void resetTracker() {
        this.totalHealthGenned = 0.0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalHealthGenned = tag.func_74769_h("bloodmagic.tracker.health");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("bloodmagic.tracker.health", this.totalHealthGenned);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerHealthboost.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerHealthboost.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalHealthGenned += Math.abs(StatTrackerHealthboost.changeMap.get(livingArmour));
                StatTrackerHealthboost.changeMap.put(livingArmour, 0.0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerHealthboost.changeMap.containsKey(livingArmour)) {
            StatTrackerHealthboost.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalHealthGenned >= StatTrackerHealthboost.healthedRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeHealthboost(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalHealthGenned, StatTrackerHealthboost.healthedRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.health");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeHealthboost) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerHealthboost.healthedRequired.length) {
                this.totalHealthGenned = Math.max(this.totalHealthGenned, StatTrackerHealthboost.healthedRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final double health) {
        StatTrackerHealthboost.changeMap.put(armour, StatTrackerHealthboost.changeMap.containsKey(armour) ? (StatTrackerHealthboost.changeMap.get(armour) + health) : health);
    }
    
    static {
        StatTrackerHealthboost.changeMap = new HashMap<LivingArmour, Double>();
        StatTrackerHealthboost.healthedRequired = new int[] { 80, 200, 340, 540, 800, 1600, 2800, 5000, 7600, 10000 };
    }
}
