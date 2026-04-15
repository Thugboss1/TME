// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradePhysicalProtect;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerPhysicalProtect extends StatTracker
{
    public static HashMap<LivingArmour, Double> changeMap;
    public static int[] damageRequired;
    public int totalDamage;
    
    public StatTrackerPhysicalProtect() {
        this.totalDamage = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.physicalProtect";
    }
    
    @Override
    public void resetTracker() {
        this.totalDamage = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalDamage = tag.func_74762_e("bloodmagic.tracker.physicalProtect");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.physicalProtect", this.totalDamage);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerPhysicalProtect.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerPhysicalProtect.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalDamage += (int)Math.abs(StatTrackerPhysicalProtect.changeMap.get(livingArmour));
                StatTrackerPhysicalProtect.changeMap.put(livingArmour, 0.0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerPhysicalProtect.changeMap.containsKey(livingArmour)) {
            StatTrackerPhysicalProtect.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalDamage >= StatTrackerPhysicalProtect.damageRequired[i]) {
                upgradeList.add(new LivingArmourUpgradePhysicalProtect(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalDamage, StatTrackerPhysicalProtect.damageRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.physicalProtect");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradePhysicalProtect) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerPhysicalProtect.damageRequired.length) {
                this.totalDamage = Math.max(this.totalDamage, StatTrackerPhysicalProtect.damageRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final double damage) {
        StatTrackerPhysicalProtect.changeMap.put(armour, StatTrackerPhysicalProtect.changeMap.containsKey(armour) ? (StatTrackerPhysicalProtect.changeMap.get(armour) + damage) : damage);
    }
    
    static {
        StatTrackerPhysicalProtect.changeMap = new HashMap<LivingArmour, Double>();
        StatTrackerPhysicalProtect.damageRequired = new int[] { 30, 50, 80, 140, 200, 300, 400, 500, 650, 800 };
    }
}
