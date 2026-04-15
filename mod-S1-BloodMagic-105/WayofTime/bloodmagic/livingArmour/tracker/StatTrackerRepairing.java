// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeRepairing;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerRepairing extends StatTracker
{
    public static HashMap<LivingArmour, Integer> changeMap;
    public static int[] damageRequired;
    public double totalDamage;
    
    public StatTrackerRepairing() {
        this.totalDamage = 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.repair";
    }
    
    @Override
    public void resetTracker() {
        this.totalDamage = 0.0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalDamage = tag.func_74769_h("bloodmagic.tracker.repair");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("bloodmagic.tracker.repair", this.totalDamage);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerRepairing.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerRepairing.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalDamage += Math.abs(StatTrackerRepairing.changeMap.get(livingArmour));
                StatTrackerRepairing.changeMap.put(livingArmour, 0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerRepairing.changeMap.containsKey(livingArmour)) {
            StatTrackerRepairing.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 1; ++i) {
            if (this.totalDamage >= StatTrackerRepairing.damageRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeRepairing(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalDamage, StatTrackerRepairing.damageRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.repair");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeRepairing) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerRepairing.damageRequired.length) {
                this.totalDamage = Math.max(this.totalDamage, StatTrackerRepairing.damageRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final int receivedDamage) {
        StatTrackerRepairing.changeMap.put(armour, StatTrackerRepairing.changeMap.containsKey(armour) ? (StatTrackerRepairing.changeMap.get(armour) + receivedDamage) : receivedDamage);
    }
    
    static {
        StatTrackerRepairing.changeMap = new HashMap<LivingArmour, Integer>();
        StatTrackerRepairing.damageRequired = new int[] { 500 };
    }
}
