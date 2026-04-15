// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeMeleeDamage;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerMeleeDamage extends StatTracker
{
    public static HashMap<LivingArmour, Double> changeMap;
    public static int[] damageRequired;
    public double totalDamageDealt;
    
    public StatTrackerMeleeDamage() {
        this.totalDamageDealt = 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.meleeDamage";
    }
    
    @Override
    public void resetTracker() {
        this.totalDamageDealt = 0.0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalDamageDealt = tag.func_74769_h("bloodmagic.tracker.meleeDamage");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("bloodmagic.tracker.meleeDamage", this.totalDamageDealt);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerMeleeDamage.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerMeleeDamage.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalDamageDealt += Math.abs(StatTrackerMeleeDamage.changeMap.get(livingArmour));
                StatTrackerMeleeDamage.changeMap.put(livingArmour, 0.0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerMeleeDamage.changeMap.containsKey(livingArmour)) {
            StatTrackerMeleeDamage.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalDamageDealt >= StatTrackerMeleeDamage.damageRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeMeleeDamage(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalDamageDealt, StatTrackerMeleeDamage.damageRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.meleeDamage");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeMeleeDamage) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerMeleeDamage.damageRequired.length) {
                this.totalDamageDealt = Math.max(this.totalDamageDealt, StatTrackerMeleeDamage.damageRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final double damage) {
        StatTrackerMeleeDamage.changeMap.put(armour, StatTrackerMeleeDamage.changeMap.containsKey(armour) ? (StatTrackerMeleeDamage.changeMap.get(armour) + damage) : damage);
    }
    
    static {
        StatTrackerMeleeDamage.changeMap = new HashMap<LivingArmour, Double>();
        StatTrackerMeleeDamage.damageRequired = new int[] { 200, 800, 1300, 2500, 3800, 5000, 7000, 9200, 11500, 140000 };
    }
}
