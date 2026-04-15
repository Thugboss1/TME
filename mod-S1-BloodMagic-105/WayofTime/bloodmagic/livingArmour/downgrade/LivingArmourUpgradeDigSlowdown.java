// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.downgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import java.util.HashMap;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeDigSlowdown extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] digSpeedModifier;
    public static HashMap<ILivingArmour, Boolean> changeMap;
    
    public LivingArmourUpgradeDigSlowdown(final int level) {
        super(level);
    }
    
    @Override
    public double getMiningSpeedModifier(final EntityPlayer player) {
        return LivingArmourUpgradeDigSlowdown.digSpeedModifier[this.level];
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.digSlowdown";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeDigSlowdown.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeDigSlowdown.tooltipBase + "digSlowdown";
    }
    
    @Override
    public boolean isDowngrade() {
        return true;
    }
    
    static {
        costs = new int[] { -10, -17, -28, -42, -60, -80, -100, -125, -160, -200 };
        digSpeedModifier = new double[] { 0.9, 0.8, 0.7, 0.6, 0.55, 0.5, 0.4, 0.35, 0.3, 0.2 };
        LivingArmourUpgradeDigSlowdown.changeMap = new HashMap<ILivingArmour, Boolean>();
    }
}
