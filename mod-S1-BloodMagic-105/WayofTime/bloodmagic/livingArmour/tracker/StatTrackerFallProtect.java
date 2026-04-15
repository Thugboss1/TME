// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeFallProtect;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerFallProtect extends StatTracker
{
    public static HashMap<LivingArmour, Double> changeMap;
    public static int[] damageRequired;
    public int totalDamage;
    
    public StatTrackerFallProtect() {
        this.totalDamage = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.fallProtect";
    }
    
    @Override
    public void resetTracker() {
        this.totalDamage = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalDamage = tag.func_74762_e("bloodmagic.tracker.fallProtect");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.fallProtect", this.totalDamage);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerFallProtect.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerFallProtect.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalDamage += (int)Math.abs(StatTrackerFallProtect.changeMap.get(livingArmour));
                StatTrackerFallProtect.changeMap.put(livingArmour, 0.0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerFallProtect.changeMap.containsKey(livingArmour)) {
            StatTrackerFallProtect.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 5; ++i) {
            if (this.totalDamage >= StatTrackerFallProtect.damageRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeFallProtect(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalDamage, StatTrackerFallProtect.damageRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.fallProtect");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeFallProtect) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerFallProtect.damageRequired.length) {
                this.totalDamage = Math.max(this.totalDamage, StatTrackerFallProtect.damageRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final double damage) {
        StatTrackerFallProtect.changeMap.put(armour, StatTrackerFallProtect.changeMap.containsKey(armour) ? (StatTrackerFallProtect.changeMap.get(armour) + damage) : damage);
    }
    
    static {
        StatTrackerFallProtect.changeMap = new HashMap<LivingArmour, Double>();
        StatTrackerFallProtect.damageRequired = new int[] { 30, 200, 400, 800, 1500 };
    }
}
