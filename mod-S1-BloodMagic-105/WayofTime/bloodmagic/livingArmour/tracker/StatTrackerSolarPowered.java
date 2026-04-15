// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeSolarPowered;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerSolarPowered extends StatTracker
{
    public static HashMap<LivingArmour, Double> changeMap;
    public static int[] healthedRequired;
    public double totalHealthGenned;
    
    public StatTrackerSolarPowered() {
        this.totalHealthGenned = 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.solarPowered";
    }
    
    @Override
    public void resetTracker() {
        this.totalHealthGenned = 0.0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalHealthGenned = tag.func_74769_h("bloodmagic.tracker.solarPowered");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("bloodmagic.tracker.solarPowered", this.totalHealthGenned);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerSolarPowered.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerSolarPowered.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalHealthGenned += Math.abs(StatTrackerSolarPowered.changeMap.get(livingArmour));
                StatTrackerSolarPowered.changeMap.put(livingArmour, 0.0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerSolarPowered.changeMap.containsKey(livingArmour)) {
            StatTrackerSolarPowered.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalHealthGenned >= StatTrackerSolarPowered.healthedRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeSolarPowered(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalHealthGenned, StatTrackerSolarPowered.healthedRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.solarPowered");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeSolarPowered) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerSolarPowered.healthedRequired.length) {
                this.totalHealthGenned = Math.max(this.totalHealthGenned, StatTrackerSolarPowered.healthedRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final double health) {
        StatTrackerSolarPowered.changeMap.put(armour, StatTrackerSolarPowered.changeMap.containsKey(armour) ? (StatTrackerSolarPowered.changeMap.get(armour) + health) : health);
    }
    
    static {
        StatTrackerSolarPowered.changeMap = new HashMap<LivingArmour, Double>();
        StatTrackerSolarPowered.healthedRequired = new int[] { 70, 150, 300, 500, 700, 1400, 2400, 4000, 7000, 9000 };
    }
}
