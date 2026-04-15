// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeSpeed extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] speedModifier;
    public static final int[] sprintSpeedTime;
    public static final int[] sprintSpeedLevel;
    public static final int[] healthModifier;
    public static final int[] sprintRegenTime;
    
    public LivingArmourUpgradeSpeed(final int level) {
        super(level);
    }
    
    public double getSpeedModifier() {
        return LivingArmourUpgradeSpeed.speedModifier[this.level];
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (player.func_70051_ag()) {
            if (LivingArmourUpgradeSpeed.sprintSpeedTime[this.level] > 0) {
                player.func_70690_d(new PotionEffect(MobEffects.field_76424_c, LivingArmourUpgradeSpeed.sprintSpeedTime[this.level], LivingArmourUpgradeSpeed.sprintSpeedLevel[this.level], false, false));
            }
            if (LivingArmourUpgradeSpeed.sprintRegenTime[this.level] > 0 && !player.func_70644_a(MobEffects.field_76428_l)) {
                player.func_70690_d(new PotionEffect(MobEffects.field_76428_l, LivingArmourUpgradeSpeed.sprintRegenTime[this.level], 0, false, false));
            }
        }
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers() {
        final Multimap<String, AttributeModifier> modifierMap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        return modifierMap;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.movement";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeSpeed.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeSpeed.tooltipBase + "speed";
    }
    
    static {
        costs = new int[] { 3, 7, 13, 26, 42, 60, 90, 130, 180, 250 };
        speedModifier = new double[] { 0.1, 0.2, 0.3, 0.4, 0.5, 0.7, 0.9, 1.1, 1.3, 1.5 };
        sprintSpeedTime = new int[] { 0, 0, 0, 0, 0, 20, 60, 60, 100, 200 };
        sprintSpeedLevel = new int[] { 0, 0, 0, 0, 0, 0, 0, 1, 1, 2 };
        healthModifier = new int[] { 0, 0, 0, 0, 0, 0, 0, 4, 10, 20 };
        sprintRegenTime = new int[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 25 };
    }
}
