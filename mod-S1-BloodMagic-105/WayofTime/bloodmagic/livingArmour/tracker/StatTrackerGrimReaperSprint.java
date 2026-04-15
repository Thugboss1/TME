// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.BMLog;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeGrimReaperSprint;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerGrimReaperSprint extends StatTracker
{
    public static HashMap<LivingArmour, Integer> changeMap;
    public static int[] deathsRequired;
    public int totalDeaths;
    
    public StatTrackerGrimReaperSprint() {
        this.totalDeaths = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.grimReaper";
    }
    
    @Override
    public void resetTracker() {
        this.totalDeaths = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalDeaths = tag.func_74762_e("bloodmagic.tracker.grimReaper");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.grimReaper", this.totalDeaths);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerGrimReaperSprint.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerGrimReaperSprint.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalDeaths += Math.abs(StatTrackerGrimReaperSprint.changeMap.get(livingArmour));
                StatTrackerGrimReaperSprint.changeMap.put(livingArmour, 0);
                this.markDirty();
                return true;
            }
        }
        return true;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerGrimReaperSprint.changeMap.containsKey(livingArmour)) {
            StatTrackerGrimReaperSprint.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalDeaths >= StatTrackerGrimReaperSprint.deathsRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeGrimReaperSprint(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalDeaths, StatTrackerGrimReaperSprint.deathsRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.grimReaper");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeGrimReaperSprint) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerGrimReaperSprint.deathsRequired.length) {
                this.totalDeaths = Math.max(this.totalDeaths, StatTrackerGrimReaperSprint.deathsRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour) {
        final StatTracker tracker = armour.getTracker("bloodmagic.tracker.grimReaper");
        if (tracker instanceof StatTrackerGrimReaperSprint) {
            final StatTrackerGrimReaperSprint statTrackerGrimReaperSprint = (StatTrackerGrimReaperSprint)tracker;
            ++statTrackerGrimReaperSprint.totalDeaths;
            BMLog.DEBUG.info(String.valueOf(((StatTrackerGrimReaperSprint)tracker).totalDeaths), new Object[0]);
            tracker.markDirty();
        }
    }
    
    static {
        StatTrackerGrimReaperSprint.changeMap = new HashMap<LivingArmour, Integer>();
        StatTrackerGrimReaperSprint.deathsRequired = new int[] { 6, 10, 15, 25, 50, 70, 90, 120, 150, 200 };
    }
}
