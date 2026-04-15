// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeFireResist extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final int[] fireCooldownTime;
    public static final int[] fireResistDuration;
    public int fireCooldown;
    
    public LivingArmourUpgradeFireResist(final int level) {
        super(level);
        this.fireCooldown = 0;
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (player.func_70027_ad() && this.fireCooldown <= 0) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76426_n, LivingArmourUpgradeFireResist.fireResistDuration[this.level]));
            this.fireCooldown = LivingArmourUpgradeFireResist.fireCooldownTime[this.level];
            player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localizeEffect(LivingArmourUpgradeFireResist.chatBase + "fireRemove", new Object[0])), true);
        }
        else if (this.fireCooldown > 0) {
            --this.fireCooldown;
        }
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.fireResist";
    }
    
    @Override
    public int getMaxTier() {
        return 5;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeFireResist.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("fireTimer", this.fireCooldown);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.fireCooldown = tag.func_74762_e("fireTimer");
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeFireResist.tooltipBase + "fireResist";
    }
    
    static {
        costs = new int[] { 2, 6, 14, 25, 40 };
        fireCooldownTime = new int[] { 6000, 6000, 4800, 3600, 2400 };
        fireResistDuration = new int[] { 600, 600, 800, 1000, 1200 };
    }
}
