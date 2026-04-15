// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeGrimReaperSprint extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final int[] rebirthDelay;
    public static final int[] strengthDuration;
    public static final int[] strengthValue;
    public static final int[] resistanceDuration;
    public static final int[] resistanceValue;
    public static final float[] healthOnRevive;
    public int deathTimer;
    
    public LivingArmourUpgradeGrimReaperSprint(final int level) {
        super(level);
        this.deathTimer = 0;
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (this.deathTimer > 0) {
            --this.deathTimer;
        }
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.grimReaper";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeGrimReaperSprint.costs[this.level];
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.deathTimer = tag.func_74762_e("bloodmagic.tracker.grimReaper");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("bloodmagic.tracker.grimReaper", this.deathTimer);
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeGrimReaperSprint.tooltipBase + "grimReaper";
    }
    
    public void applyEffectOnRebirth(final EntityPlayer player) {
        player.func_70606_j(player.func_110138_aP() * LivingArmourUpgradeGrimReaperSprint.healthOnRevive[this.level]);
        final int strDur = LivingArmourUpgradeGrimReaperSprint.strengthDuration[this.level];
        if (strDur > 0) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76420_g, strDur, LivingArmourUpgradeGrimReaperSprint.strengthValue[this.level]));
        }
        final int resDur = LivingArmourUpgradeGrimReaperSprint.resistanceDuration[this.level];
        if (resDur > 0) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76429_m, resDur, LivingArmourUpgradeGrimReaperSprint.resistanceValue[this.level]));
        }
        this.deathTimer = LivingArmourUpgradeGrimReaperSprint.rebirthDelay[this.level];
        player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localizeEffect(LivingArmourUpgradeGrimReaperSprint.chatBase + "grimReaper", new Object[0])), true);
    }
    
    public boolean canSavePlayer(final EntityPlayer player) {
        return this.deathTimer <= 0;
    }
    
    static {
        costs = new int[] { 20, 50, 130, 270, 450, 580, 700, 800, 900, 1000 };
        rebirthDelay = new int[] { 72000, 60000, 54000, 48000, 36000, 30000, 18000, 12000, 6000, 1200 };
        strengthDuration = new int[] { 0, 0, 100, 100, 200, 200, 200, 300, 300, 400 };
        strengthValue = new int[] { 0, 0, 0, 0, 0, 1, 1, 2, 2, 3 };
        resistanceDuration = new int[] { 100, 100, 100, 100, 100, 100, 100, 100, 100, 100 };
        resistanceValue = new int[] { 0, 0, 0, 0, 0, 1, 1, 2, 2, 3 };
        healthOnRevive = new float[] { 0.2f, 0.2f, 0.3f, 0.3f, 0.4f, 0.4f, 0.5f, 0.6f, 0.7f, 0.8f };
    }
}
