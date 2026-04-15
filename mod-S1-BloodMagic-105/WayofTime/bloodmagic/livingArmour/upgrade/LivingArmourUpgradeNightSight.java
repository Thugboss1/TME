// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeNightSight extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] meleeDamage;
    public boolean isActive;
    
    public LivingArmourUpgradeNightSight(final int level) {
        super(level);
        this.isActive = false;
    }
    
    @Override
    public double getAdditionalDamageOnHit(final double damage, final EntityPlayer wearer, final EntityLivingBase hitEntity, final ItemStack weapon) {
        return this.isActive ? LivingArmourUpgradeNightSight.meleeDamage[this.level] : 0.0;
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (world.func_175721_c(player.func_180425_c(), false) <= 9) {
            this.isActive = true;
            if (player.func_70644_a(MobEffects.field_76439_r)) {
                return;
            }
            player.func_70690_d(new PotionEffect(MobEffects.field_76439_r, Integer.MAX_VALUE, 0, false, false));
        }
        else if (this.isActive) {
            this.isActive = false;
            player.func_184589_d(MobEffects.field_76439_r);
        }
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.nightSight";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeNightSight.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeNightSight.tooltipBase + "nightSight";
    }
    
    static {
        costs = new int[] { 5, 8, 15, 20, 34, 45, 70, 100, 150, 200 };
        meleeDamage = new double[] { 0.0, 0.5, 1.0, 1.5, 2.0, 2.5, 3.0, 4.0, 5.0, 6.0 };
    }
}
