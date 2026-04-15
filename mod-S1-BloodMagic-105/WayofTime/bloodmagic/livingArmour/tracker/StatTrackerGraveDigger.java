// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeGraveDigger;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerGraveDigger extends StatTracker
{
    public static HashMap<LivingArmour, Double> changeMap;
    public static int[] damageRequired;
    public double totalDamageDealt;
    
    public StatTrackerGraveDigger() {
        this.totalDamageDealt = 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.graveDigger";
    }
    
    @Override
    public void resetTracker() {
        this.totalDamageDealt = 0.0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalDamageDealt = tag.func_74769_h("bloodmagic.tracker.graveDigger");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("bloodmagic.tracker.graveDigger", this.totalDamageDealt);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerGraveDigger.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerGraveDigger.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalDamageDealt += Math.abs(StatTrackerGraveDigger.changeMap.get(livingArmour));
                StatTrackerGraveDigger.changeMap.put(livingArmour, 0.0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerGraveDigger.changeMap.containsKey(livingArmour)) {
            StatTrackerGraveDigger.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalDamageDealt >= StatTrackerGraveDigger.damageRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeGraveDigger(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalDamageDealt, StatTrackerGraveDigger.damageRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.graveDigger");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeGraveDigger) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerGraveDigger.damageRequired.length) {
                this.totalDamageDealt = Math.max(this.totalDamageDealt, StatTrackerGraveDigger.damageRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final double damage) {
        StatTrackerGraveDigger.changeMap.put(armour, StatTrackerGraveDigger.changeMap.containsKey(armour) ? (StatTrackerGraveDigger.changeMap.get(armour) + damage) : damage);
    }
    
    static {
        StatTrackerGraveDigger.changeMap = new HashMap<LivingArmour, Double>();
        StatTrackerGraveDigger.damageRequired = new int[] { 200, 800, 1300, 2500, 3800, 5000, 7000, 9200, 11500, 140000 };
    }
}
