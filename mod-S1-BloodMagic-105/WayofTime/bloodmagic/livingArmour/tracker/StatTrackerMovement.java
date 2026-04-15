// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import java.util.HashMap;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeSpeed;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerMovement extends StatTracker
{
    public static Map<EntityPlayer, Double> lastPosX;
    public static Map<EntityPlayer, Double> lastPosZ;
    public static int[] blocksRequired;
    public double totalMovement;
    
    public StatTrackerMovement() {
        this.totalMovement = 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.movement";
    }
    
    @Override
    public void resetTracker() {
        this.totalMovement = 0.0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalMovement = tag.func_74769_h("bloodmagic.tracker.movement");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("bloodmagic.tracker.movement", this.totalMovement);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (!StatTrackerMovement.lastPosX.containsKey(player)) {
            StatTrackerMovement.lastPosX.put(player, player.field_70165_t);
            StatTrackerMovement.lastPosZ.put(player, player.field_70161_v);
            return false;
        }
        if (!player.field_70122_E) {
            return false;
        }
        final double distanceTravelled = Math.sqrt(Math.pow(StatTrackerMovement.lastPosX.get(player) - player.field_70165_t, 2.0) + Math.pow(StatTrackerMovement.lastPosZ.get(player) - player.field_70161_v, 2.0));
        if (distanceTravelled > 1.0E-4 && distanceTravelled < 2.0) {
            this.totalMovement += distanceTravelled;
            StatTrackerMovement.lastPosX.put(player, player.field_70165_t);
            StatTrackerMovement.lastPosZ.put(player, player.field_70161_v);
            this.markDirty();
            return true;
        }
        StatTrackerMovement.lastPosX.put(player, player.field_70165_t);
        StatTrackerMovement.lastPosZ.put(player, player.field_70161_v);
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < 10; ++i) {
            if (this.totalMovement >= StatTrackerMovement.blocksRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeSpeed(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.totalMovement, StatTrackerMovement.blocksRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.movement");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeSpeed) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerMovement.blocksRequired.length) {
                this.totalMovement = Math.max(this.totalMovement, StatTrackerMovement.blocksRequired[level]);
                this.markDirty();
            }
        }
    }
    
    static {
        StatTrackerMovement.lastPosX = new HashMap<EntityPlayer, Double>();
        StatTrackerMovement.lastPosZ = new HashMap<EntityPlayer, Double>();
        StatTrackerMovement.blocksRequired = new int[] { 200, 1000, 2000, 4000, 7000, 15000, 25000, 35000, 50000, 70000 };
    }
}
