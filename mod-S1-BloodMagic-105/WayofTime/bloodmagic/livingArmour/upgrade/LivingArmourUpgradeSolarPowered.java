// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeSolarPowered extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final int[] regenCooldown;
    public static final int[] fireResistCooldown;
    public static final int[] fireResistTime;
    public static final double[] protectionLevel;
    public int counter;
    
    public LivingArmourUpgradeSolarPowered(final int level) {
        super(level);
        this.counter = 0;
    }
    
    @Override
    public double getArmourProtection(final EntityLivingBase wearer, final DamageSource source) {
        if (wearer.func_130014_f_().func_175678_i(wearer.func_180425_c()) && wearer.func_130014_f_().field_73011_w.isDaytime()) {
            return LivingArmourUpgradeSolarPowered.protectionLevel[this.level];
        }
        return 0.0;
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        ++this.counter;
        if (world.func_175678_i(player.func_180425_c()) && world.field_73011_w.isDaytime()) {
            if (this.counter % LivingArmourUpgradeSolarPowered.regenCooldown[this.level] == 0 && player.func_110143_aJ() < player.func_110138_aP()) {
                player.func_70691_i(1.0f);
            }
            if (LivingArmourUpgradeSolarPowered.fireResistTime[this.level] != 0 && this.counter % LivingArmourUpgradeSolarPowered.fireResistCooldown[this.level] == 0) {
                player.func_70690_d(new PotionEffect(MobEffects.field_76426_n, LivingArmourUpgradeSolarPowered.fireResistTime[this.level], 0, false, false));
            }
        }
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.solarPowered";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeSolarPowered.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.solarPowered", this.counter);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.counter = tag.func_74762_e("bloodmagic.tracker.solarPowered");
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeSolarPowered.tooltipBase + "solarPowered";
    }
    
    static {
        costs = new int[] { 5, 12, 20, 35, 49, 78, 110, 160, 215, 320 };
        regenCooldown = new int[] { 200, 180, 160, 120, 100, 80, 40, 20, 10, 10 };
        fireResistCooldown = new int[] { 1, 1, 3600, 3000, 2400, 2100, 1800, 1500, 1200, 600 };
        fireResistTime = new int[] { 0, 0, 900, 1200, 1800, 2100, 2400, 3000, 3600, 6000 };
        protectionLevel = new double[] { 0.02, 0.04, 0.06, 0.08, 0.1, 0.13, 0.16, 0.19, 0.22, 0.25 };
    }
}
