// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeArrowShot extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final int[] extraArrow;
    
    public LivingArmourUpgradeArrowShot(final int level) {
        super(level);
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.arrowShot";
    }
    
    @Override
    public int getMaxTier() {
        return 5;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeArrowShot.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeArrowShot.tooltipBase + "arrowShot";
    }
    
    public int getExtraArrows() {
        return LivingArmourUpgradeArrowShot.extraArrow[this.level];
    }
    
    static {
        costs = new int[] { 20, 50, 90, 160, 290 };
        extraArrow = new int[] { 1, 2, 3, 4, 5 };
    }
}
