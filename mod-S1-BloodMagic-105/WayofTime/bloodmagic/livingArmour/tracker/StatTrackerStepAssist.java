// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeStepAssist;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerStepAssist extends StatTracker
{
    public static Map<EntityPlayer, Double> lastPosX;
    public static Map<EntityPlayer, Double> lastPosZ;
    public static int blocksRequired;
    public double totalMovement;
    
    public StatTrackerStepAssist() {
        this.totalMovement = 0.0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.stepAssist";
    }
    
    @Override
    public void resetTracker() {
        this.totalMovement = 0.0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.totalMovement = tag.func_74769_h("bloodmagic.tracker.stepAssist");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("bloodmagic.tracker.stepAssist", this.totalMovement);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (!StatTrackerStepAssist.lastPosX.containsKey(player)) {
            StatTrackerStepAssist.lastPosX.put(player, player.field_70165_t);
            StatTrackerStepAssist.lastPosZ.put(player, player.field_70161_v);
            return false;
        }
        if (!player.field_70122_E || player.field_70138_W < 1.0f) {
            return false;
        }
        final double distanceTravelled = Math.sqrt(Math.pow(StatTrackerStepAssist.lastPosX.get(player) - player.field_70165_t, 2.0) + Math.pow(StatTrackerStepAssist.lastPosZ.get(player) - player.field_70161_v, 2.0));
        if (distanceTravelled > 1.0E-4 && distanceTravelled < 2.0) {
            final double previousMovement = this.totalMovement;
            this.totalMovement += distanceTravelled;
            StatTrackerStepAssist.lastPosX.put(player, player.field_70165_t);
            StatTrackerStepAssist.lastPosZ.put(player, player.field_70161_v);
            this.markDirty();
            return previousMovement < StatTrackerStepAssist.blocksRequired && this.totalMovement >= StatTrackerStepAssist.blocksRequired;
        }
        StatTrackerStepAssist.lastPosX.put(player, player.field_70165_t);
        StatTrackerStepAssist.lastPosZ.put(player, player.field_70161_v);
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        if (this.totalMovement >= StatTrackerStepAssist.blocksRequired) {
            upgradeList.add(new LivingArmourUpgradeStepAssist(0));
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        if (currentLevel == 1) {
            return 1.0;
        }
        return this.totalMovement / StatTrackerStepAssist.blocksRequired;
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.stepAssist");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeStepAssist) {
            this.totalMovement = Math.max(this.totalMovement, StatTrackerStepAssist.blocksRequired);
            this.markDirty();
        }
    }
    
    static {
        StatTrackerStepAssist.lastPosX = new HashMap<EntityPlayer, Double>();
        StatTrackerStepAssist.lastPosZ = new HashMap<EntityPlayer, Double>();
        StatTrackerStepAssist.blocksRequired = 1000;
    }
}
