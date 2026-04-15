// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.downgrade;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeCrippledArm extends LivingArmourUpgrade
{
    public static final int[] costs;
    
    public LivingArmourUpgradeCrippledArm(final int level) {
        super(level);
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.crippledArm";
    }
    
    @Override
    public int getMaxTier() {
        return 1;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeCrippledArm.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeCrippledArm.tooltipBase + "crippledArm";
    }
    
    @Override
    public boolean isDowngrade() {
        return true;
    }
    
    static {
        costs = new int[] { -150 };
    }
}
