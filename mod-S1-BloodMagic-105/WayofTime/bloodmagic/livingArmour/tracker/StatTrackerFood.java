// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.tracker;

import java.util.HashMap;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeKnockbackResist;
import java.util.ArrayList;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import java.util.List;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import WayofTime.bloodmagic.livingArmour.StatTracker;

public class StatTrackerFood extends StatTracker
{
    public static Map<EntityPlayer, Integer> lastFoodEatenMap;
    public static int[] foodRequired;
    public int foodEaten;
    
    public StatTrackerFood() {
        this.foodEaten = 0;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.tracker.foodEaten";
    }
    
    @Override
    public void resetTracker() {
        this.foodEaten = 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.foodEaten = tag.func_74762_e("bloodmagic.tracker.foodEaten");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.foodEaten", this.foodEaten);
    }
    
    @Override
    public boolean onTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (!StatTrackerFood.lastFoodEatenMap.containsKey(player)) {
            StatTrackerFood.lastFoodEatenMap.put(player, 20);
            return false;
        }
        final int currentFood = player.func_71024_bL().func_75116_a();
        final int prevFood = StatTrackerFood.lastFoodEatenMap.get(player);
        StatTrackerFood.lastFoodEatenMap.put(player, currentFood);
        if (currentFood > prevFood) {
            this.foodEaten += currentFood - prevFood;
            this.markDirty();
            return true;
        }
        return false;
    }
    
    @Override
    public void onDeactivatedTick(final World world, final EntityPlayer player, final LivingArmour livingArmour) {
        if (StatTrackerFood.lastFoodEatenMap.containsKey(player)) {
            StatTrackerFood.lastFoodEatenMap.remove(player);
        }
    }
    
    @Override
    public List<LivingArmourUpgrade> getUpgrades() {
        final List<LivingArmourUpgrade> upgradeList = new ArrayList<LivingArmourUpgrade>();
        for (int i = 0; i < StatTrackerFood.foodRequired.length; ++i) {
            if (this.foodEaten >= StatTrackerFood.foodRequired[i]) {
                upgradeList.add(new LivingArmourUpgradeKnockbackResist(i));
            }
        }
        return upgradeList;
    }
    
    @Override
    public double getProgress(final LivingArmour livingArmour, final int currentLevel) {
        return Utils.calculateStandardProgress(this.foodEaten, StatTrackerFood.foodRequired, currentLevel);
    }
    
    @Override
    public boolean providesUpgrade(final String key) {
        return key.equals("bloodmagic.upgrade.knockback");
    }
    
    @Override
    public void onArmourUpgradeAdded(final LivingArmourUpgrade upgrade) {
        if (upgrade instanceof LivingArmourUpgradeKnockbackResist) {
            final int level = upgrade.getUpgradeLevel();
            if (level < StatTrackerFood.foodRequired.length) {
                this.foodEaten = Math.max(this.foodEaten, StatTrackerFood.foodRequired[level]);
                this.markDirty();
            }
        }
    }
    
    static {
        StatTrackerFood.lastFoodEatenMap = new HashMap<EntityPlayer, Integer>();
        StatTrackerFood.foodRequired = new int[] { 100, 200, 300, 500, 1000 };
    }
}
