// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeArrowShot;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerArrowShot extends StatTracker
{
    public static HashMap<LivingArmour, Integer> changeMap;
    public static int[] shotsRequired;
    public int totalShots;
    
    public StatTrackerArrowShot() {
        this.totalShots = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.trickShot";
    }
    
    @Override
    public void resetTracker() {
        this.totalShots = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalShots = tag.func_74762_e("bloodmagic.tracker.trickShot");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.trickShot", this.totalShots);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerArrowShot.changeMap.containsKey(livingArmour)) {
            final int change = Math.abs(StatTrackerArrowShot.changeMap.get(livingArmour));
            if (change > 0) {
                this.totalShots += Math.abs(StatTrackerArrowShot.changeMap.get(livingArmour));
                StatTrackerArrowShot.changeMap.put(livingArmour, 0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerArrowShot.changeMap.containsKey(livingArmour)) {
            StatTrackerArrowShot.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 5; ++i) {
            if (this.totalShots >= StatTrackerArrowShot.shotsRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeArrowShot(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalShots, StatTrackerArrowShot.shotsRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.arrowShot");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeArrowShot) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerArrowShot.shotsRequired.length) {
                this.totalShots = Math.max(this.totalShots, StatTrackerArrowShot.shotsRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour) {
        StatTrackerArrowShot.changeMap.put(armour, StatTrackerArrowShot.changeMap.containsKey(armour) ? (StatTrackerArrowShot.changeMap.get(armour) + 1) : 1);
    }
    
    static {
        StatTrackerArrowShot.changeMap = new HashMap<LivingArmour, Integer>();
        StatTrackerArrowShot.shotsRequired = new int[] { 50, 200, 700, 1500, 3000 };
    }
}
