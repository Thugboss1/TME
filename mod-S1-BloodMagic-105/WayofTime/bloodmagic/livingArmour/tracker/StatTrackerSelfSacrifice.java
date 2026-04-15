// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeSelfSacrifice;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerSelfSacrifice extends StatTracker
{
    public static HashMap<LivingArmour, Integer> changeMap;
    public static int[] sacrificesRequired;
    public int totalSacrifices;
    
    public StatTrackerSelfSacrifice() {
        this.totalSacrifices = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.selfSacrifice";
    }
    
    @Override
    public void resetTracker() {
        this.totalSacrifices = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalSacrifices = tag.func_74762_e("bloodmagic.tracker.selfSacrifice");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.selfSacrifice", this.totalSacrifices);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerSelfSacrifice.changeMap.containsKey(livingArmour)) {
            final int change = Math.abs(StatTrackerSelfSacrifice.changeMap.get(livingArmour));
            if (change > 0) {
                this.totalSacrifices += Math.abs(StatTrackerSelfSacrifice.changeMap.get(livingArmour));
                StatTrackerSelfSacrifice.changeMap.put(livingArmour, 0);
                this.markDirty();
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerSelfSacrifice.changeMap.containsKey(livingArmour)) {
            StatTrackerSelfSacrifice.changeMap.remove(livingArmour);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalSacrifices >= StatTrackerSelfSacrifice.sacrificesRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeSelfSacrifice(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalSacrifices, StatTrackerSelfSacrifice.sacrificesRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.selfSacrifice");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeSelfSacrifice) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerSelfSacrifice.sacrificesRequired.length) {
                this.totalSacrifices = Math.max(this.totalSacrifices, StatTrackerSelfSacrifice.sacrificesRequired[level]);
                this.markDirty();
            }
        }
    }
    
    public static void incrementCounter(final LivingArmour armour, final int hearts) {
        StatTrackerSelfSacrifice.changeMap.put(armour, StatTrackerSelfSacrifice.changeMap.containsKey(armour) ? (StatTrackerSelfSacrifice.changeMap.get(armour) + hearts) : hearts);
    }
    
    static {
        StatTrackerSelfSacrifice.changeMap = new HashMap<LivingArmour, Integer>();
        StatTrackerSelfSacrifice.sacrificesRequired = new int[] { 30, 200, 400, 700, 1100, 1500, 2000, 2800, 3600, 5000 };
    }
}
