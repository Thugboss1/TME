// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeJump;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerJump extends StatTracker
{
    public static HashMap<LivingArmour, Integer> changeMap;
    public static int[] jumpsRequired;
    public int totalJumps;
    
    public StatTrackerJump() {
        this.totalJumps = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.jump";
    }
    
    @Override
    public void resetTracker() {
        this.totalJumps = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalJumps = tag.func_74762_e("bloodmagic.tracker.jump");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.jump", this.totalJumps);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerJump.changeMap.containsKey(livingArmour)) {
            final int change = Math.abs(StatTrackerJump.changeMap.get(livingArmour));
            if (change > 0) {
                this.totalJumps += Math.abs(StatTrackerJump.changeMap.get(livingArmour));
                StatTrackerJump.changeMap.put(livingArmour, 0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerJump.changeMap.containsKey(livingArmour)) {
            StatTrackerJump.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalJumps >= StatTrackerJump.jumpsRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeJump(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalJumps, StatTrackerJump.jumpsRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.jump");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeJump) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerJump.jumpsRequired.length) {
                this.totalJumps = Math.max(this.totalJumps, StatTrackerJump.jumpsRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour) {
        StatTrackerJump.changeMap.put(armour, StatTrackerJump.changeMap.containsKey(armour) ? (StatTrackerJump.changeMap.get(armour) + 1) : 1);
    }
    
    static {
        StatTrackerJump.changeMap = new HashMap<LivingArmour, Integer>();
        StatTrackerJump.jumpsRequired = new int[] { 30, 200, 400, 700, 1100, 1500, 2000, 2800, 3600, 5000 };
    }
}
