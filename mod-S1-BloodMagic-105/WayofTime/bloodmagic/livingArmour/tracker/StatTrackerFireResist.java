// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeFireResist;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerFireResist extends StatTracker
{
    public static int[] fireTicksRequired;
    public int totalFireTicks;
    
    public StatTrackerFireResist() {
        this.totalFireTicks = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.fire";
    }
    
    @Override
    public void resetTracker() {
        this.totalFireTicks = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalFireTicks = tag.func_74762_e("bloodmagic.tracker.fire");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.fire", this.totalFireTicks);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (player.func_70027_ad()) {
            ++this.totalFireTicks;
            this.markDirty();
            return true;
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 5; ++i) {
            if (this.totalFireTicks >= StatTrackerFireResist.fireTicksRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeFireResist(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalFireTicks, StatTrackerFireResist.fireTicksRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.fireResist");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeFireResist) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerFireResist.fireTicksRequired.length) {
                this.totalFireTicks = Math.max(this.totalFireTicks, StatTrackerFireResist.fireTicksRequired[level]);
                this.markDirty();
            }
        }
    }
    
    static {
        StatTrackerFireResist.fireTicksRequired = new int[] { 1200, 3600, 12000, 24000, 30000 };
    }
}
