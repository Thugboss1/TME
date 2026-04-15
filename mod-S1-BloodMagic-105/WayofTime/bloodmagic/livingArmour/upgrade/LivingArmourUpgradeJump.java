// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeJump extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] jumpModifier;
    public static final double[] fallModifier;
    
    public LivingArmourUpgradeJump(final int level) {
        super(level);
    }
    
    public double getJumpModifier() {
        return LivingArmourUpgradeJump.jumpModifier[this.level];
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.jump";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (!world.field_72995_K) {
            final double motionY = player.field_70181_x;
            if (motionY < 0.0) {
                player.field_70143_R = (float)Math.max(0.0, player.field_70143_R + motionY * LivingArmourUpgradeJump.fallModifier[this.level]);
            }
        }
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeJump.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeJump.tooltipBase + "jump";
    }
    
    static {
        costs = new int[] { 3, 6, 11, 23, 37, 50, 70, 100, 140, 200 };
        jumpModifier = new double[] { 0.1, 0.2, 0.3, 0.4, 0.5, 0.7, 0.9, 1.1, 1.3, 1.5 };
        fallModifier = new double[] { 0.1, 0.2, 0.3, 0.4, 0.5, 0.6, 0.7, 0.75, 0.8, 0.85 };
    }
}
