// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeNightSight;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerNightSight extends StatTracker
{
    public static HashMap<LivingArmour, Double> changeMap;
    public static int[] damageRequired;
    public static int neededNightVision;
    public double totalDamageDealt;
    public int totalNightVision;
    
    public StatTrackerNightSight() {
        this.totalDamageDealt = 0.0;
        this.totalNightVision = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.nightSight";
    }
    
    @Override
    public void resetTracker() {
        this.totalDamageDealt = 0.0;
        this.totalNightVision = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalDamageDealt = tag.func_74769_h("bloodmagic.tracker.nightSight");
        this.totalNightVision = tag.func_74762_e("bloodmagic.tracker.nightSightVision");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("bloodmagic.tracker.nightSight", this.totalDamageDealt);
        tag.func_74768_a("bloodmagic.tracker.nightSightVision", this.totalNightVision);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        boolean test = false;
        if (StatTrackerNightSight.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerNightSight.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalDamageDealt += Math.abs(StatTrackerNightSight.changeMap.get(livingArmour));
                StatTrackerNightSight.changeMap.put(livingArmour, 0.0);
                test = true;
            }
        }
        if (world.func_175699_k(player.func_180425_c()) <= 9 && player.func_70644_a(MobEffects.field_76439_r)) {
            ++this.totalNightVision;
            test = true;
        }
        if (test) {
            this.markDirty();
        }
        return test;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerNightSight.changeMap.containsKey(livingArmour)) {
            StatTrackerNightSight.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        if (this.totalNightVision < StatTrackerNightSight.neededNightVision) {
            return upgradeList;
        }
        for (int i = 0; i < 10; ++i) {
            if (this.totalDamageDealt >= StatTrackerNightSight.damageRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeNightSight(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalDamageDealt, StatTrackerNightSight.damageRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.nightSight");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeNightSight) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerNightSight.damageRequired.length) {
                this.totalDamageDealt = Math.max(this.totalDamageDealt, StatTrackerNightSight.damageRequired[level]);
                this.totalNightVision = StatTrackerNightSight.neededNightVision;
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final double damage) {
        StatTrackerNightSight.changeMap.put(armour, StatTrackerNightSight.changeMap.containsKey(armour) ? (StatTrackerNightSight.changeMap.get(armour) + damage) : damage);
    }
    
    static {
        StatTrackerNightSight.changeMap = new HashMap<LivingArmour, Double>();
        StatTrackerNightSight.damageRequired = new int[] { 0, 200, 800, 1300, 2500, 3800, 5000, 7000, 9200, 11500 };
        StatTrackerNightSight.neededNightVision = 3600;
    }
}
