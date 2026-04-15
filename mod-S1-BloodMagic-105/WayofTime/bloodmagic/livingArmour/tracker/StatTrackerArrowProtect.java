// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeArrowProtect;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerArrowProtect extends StatTracker
{
    public static HashMap<LivingArmour, Double> changeMap;
    public static int[] damageRequired;
    public int totalDamage;
    
    public StatTrackerArrowProtect() {
        this.totalDamage = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.arrowProtect";
    }
    
    @Override
    public void resetTracker() {
        this.totalDamage = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalDamage = tag.func_74762_e("bloodmagic.tracker.arrowProtect");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.arrowProtect", this.totalDamage);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerArrowProtect.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerArrowProtect.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalDamage += (int)Math.abs(StatTrackerArrowProtect.changeMap.get(livingArmour));
                StatTrackerArrowProtect.changeMap.put(livingArmour, 0.0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerArrowProtect.changeMap.containsKey(livingArmour)) {
            StatTrackerArrowProtect.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalDamage >= StatTrackerArrowProtect.damageRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeArrowProtect(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalDamage, StatTrackerArrowProtect.damageRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.arrowProtect");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeArrowProtect) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerArrowProtect.damageRequired.length) {
                this.totalDamage = Math.max(this.totalDamage, StatTrackerArrowProtect.damageRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final double damage) {
        StatTrackerArrowProtect.changeMap.put(armour, StatTrackerArrowProtect.changeMap.containsKey(armour) ? (StatTrackerArrowProtect.changeMap.get(armour) + damage) : damage);
    }
    
    static {
        StatTrackerArrowProtect.changeMap = new HashMap<LivingArmour, Double>();
        StatTrackerArrowProtect.damageRequired = new int[] { 30, 200, 400, 800, 1500, 2500, 3500, 5000, 7000, 15000 };
    }
}
