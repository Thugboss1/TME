// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.downgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeSlippery extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final int[] slipperyDuration;
    
    public LivingArmourUpgradeSlippery(final int level) {
        super(level);
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (world.field_72995_K && player.field_70122_E) {
            float f6 = 0.91f;
            final BlockPos.PooledMutableBlockPos blockpos$pooledmutableblockpos = BlockPos.PooledMutableBlockPos.func_185345_c(player.field_70165_t, player.func_174813_aQ().field_72338_b - 1.0, player.field_70161_v);
            if (player.field_70122_E) {
                f6 = world.func_180495_p((BlockPos)blockpos$pooledmutableblockpos).func_177230_c().field_149765_K * 0.91f;
            }
            player.field_70159_w /= f6 / 0.91;
            player.field_70179_y /= f6 / 0.91;
            final float f7 = 0.16277136f / (f6 * f6 * f6);
            float f8;
            if (player.field_70122_E) {
                f8 = player.func_70689_ay() * f7;
            }
            else {
                f8 = player.field_70747_aH;
            }
            player.func_191958_b(-player.field_70702_br, -player.field_191988_bg, f8, 0.02f);
            player.func_191958_b(player.field_70702_br, player.field_191988_bg, f8 / 10.0f, 0.02f);
            player.field_70159_w *= 0.9;
            player.field_70181_x *= 0.9;
        }
    }
    
    @Override
    public boolean runOnClient() {
        return true;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.slippery";
    }
    
    @Override
    public int getMaxTier() {
        return 1;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeSlippery.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeSlippery.tooltipBase + "slippery";
    }
    
    @Override
    public boolean isDowngrade() {
        return true;
    }
    
    static {
        costs = new int[] { -50 };
        slipperyDuration = new int[] { 600 };
    }
}
