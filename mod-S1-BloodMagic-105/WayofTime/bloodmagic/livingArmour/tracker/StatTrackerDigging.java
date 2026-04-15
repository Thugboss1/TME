// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeDigging;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerDigging extends StatTracker
{
    public static HashMap<LivingArmour, Integer> changeMap;
    public static int[] blocksRequired;
    public int totalBlocksDug;
    
    public StatTrackerDigging() {
        this.totalBlocksDug = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.digging";
    }
    
    @Override
    public void resetTracker() {
        this.totalBlocksDug = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalBlocksDug = tag.func_74762_e("bloodmagic.tracker.digging");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.digging", this.totalBlocksDug);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerDigging.changeMap.containsKey(livingArmour)) {
            final int change = Math.abs(StatTrackerDigging.changeMap.get(livingArmour));
            if (change > 0) {
                this.totalBlocksDug += Math.abs(StatTrackerDigging.changeMap.get(livingArmour));
                StatTrackerDigging.changeMap.put(livingArmour, 0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerDigging.changeMap.containsKey(livingArmour)) {
            StatTrackerDigging.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalBlocksDug >= StatTrackerDigging.blocksRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeDigging(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalBlocksDug, StatTrackerDigging.blocksRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.digging");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeDigging) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerDigging.blocksRequired.length) {
                this.totalBlocksDug = Math.max(this.totalBlocksDug, StatTrackerDigging.blocksRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour) {
        StatTrackerDigging.changeMap.put(armour, StatTrackerDigging.changeMap.containsKey(armour) ? (StatTrackerDigging.changeMap.get(armour) + 1) : 1);
    }
    
    static {
        StatTrackerDigging.changeMap = new HashMap<LivingArmour, Integer>();
        StatTrackerDigging.blocksRequired = new int[] { 128, 512, 1024, 2048, 8192, 16000, 32000, 50000, 80000, 150000 };
    }
}
