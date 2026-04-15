// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeSprintAttack;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerSprintAttack extends StatTracker
{
    public static HashMap<LivingArmour, Double> changeMap;
    public static int[] damageRequired;
    public double totalDamageDealt;
    
    public StatTrackerSprintAttack() {
        this.totalDamageDealt = 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.sprintAttack";
    }
    
    @Override
    public void resetTracker() {
        this.totalDamageDealt = 0.0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalDamageDealt = tag.func_74769_h("bloodmagic.tracker.sprintAttack");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("bloodmagic.tracker.sprintAttack", this.totalDamageDealt);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerSprintAttack.changeMap.containsKey(livingArmour)) {
            final double change = Math.abs(StatTrackerSprintAttack.changeMap.get(livingArmour));
            if (change > 0.0) {
                this.totalDamageDealt += Math.abs(StatTrackerSprintAttack.changeMap.get(livingArmour));
                StatTrackerSprintAttack.changeMap.put(livingArmour, 0.0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerSprintAttack.changeMap.containsKey(livingArmour)) {
            StatTrackerSprintAttack.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 5; ++i) {
            if (this.totalDamageDealt >= StatTrackerSprintAttack.damageRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeSprintAttack(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalDamageDealt, StatTrackerSprintAttack.damageRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.sprintAttack");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeSprintAttack) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerSprintAttack.damageRequired.length) {
                this.totalDamageDealt = Math.max(this.totalDamageDealt, StatTrackerSprintAttack.damageRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final double damage) {
        StatTrackerSprintAttack.changeMap.put(armour, StatTrackerSprintAttack.changeMap.containsKey(armour) ? (StatTrackerSprintAttack.changeMap.get(armour) + damage) : damage);
    }
    
    static {
        StatTrackerSprintAttack.changeMap = new HashMap<LivingArmour, Double>();
        StatTrackerSprintAttack.damageRequired = new int[] { 200, 800, 1300, 2500, 3800 };
    }
}
