// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradePoisonResist;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerPoison extends StatTracker
{
    public static int[] poisonTicksRequired;
    public int totalPoisonTicks;
    
    public StatTrackerPoison() {
        this.totalPoisonTicks = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.poison";
    }
    
    @Override
    public void resetTracker() {
        this.totalPoisonTicks = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalPoisonTicks = tag.func_74762_e("bloodmagic.tracker.poison");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.poison", this.totalPoisonTicks);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (player.func_70644_a(MobEffects.field_76436_u)) {
            ++this.totalPoisonTicks;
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
            if (this.totalPoisonTicks >= StatTrackerPoison.poisonTicksRequired[i]) {
                upgradeList.add(new LivingArmourUpgradePoisonResist(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalPoisonTicks, StatTrackerPoison.poisonTicksRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.poisonResist");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradePoisonResist) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerPoison.poisonTicksRequired.length) {
                this.totalPoisonTicks = Math.max(this.totalPoisonTicks, StatTrackerPoison.poisonTicksRequired[level]);
                this.markDirty();
            }
        }
    }
    
    static {
        StatTrackerPoison.poisonTicksRequired = new int[] { 1200, 3600, 12000, 24000, 30000 };
    }
}
