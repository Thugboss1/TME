// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.downgrade;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeDisoriented extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] chance;
    
    public LivingArmourUpgradeDisoriented(final int level) {
        super(level);
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (world.field_72995_K && player.field_70173_aa % 20 == 0 && world.field_73012_v.nextDouble() <= LivingArmourUpgradeDisoriented.chance[this.level]) {
            player.field_70177_z = world.field_73012_v.nextFloat() * 360.0f;
            player.field_70125_A = world.field_73012_v.nextFloat() * 180.0f - 90.0f;
        }
    }
    
    @Override
    public boolean runOnClient() {
        return true;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.disoriented";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeDisoriented.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeDisoriented.tooltipBase + "disoriented";
    }
    
    @Override
    public boolean isDowngrade() {
        return true;
    }
    
    static {
        costs = new int[] { -10, -20, -30, -40, -70, -80, -100, -140, -180, -220 };
        chance = new double[] { 0.001, 0.002, 0.003, 0.004, 0.005, 0.006, 0.008, 0.01, 0.012, 0.014 };
    }
}
