// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradePoisonResist extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final int[] poisonCooldownTime;
    public static final int[] poisonMaxCure;
    public int poisonCooldown;
    
    public LivingArmourUpgradePoisonResist(final int level) {
        super(level);
        this.poisonCooldown = 0;
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
        if (player.func_70644_a(MobEffects.field_76436_u) && this.poisonCooldown <= 0) {
            final PotionEffect eff = player.func_70660_b(MobEffects.field_76436_u);
            if (eff.func_76458_c() <= LivingArmourUpgradePoisonResist.poisonMaxCure[this.level]) {
                player.func_184589_d(MobEffects.field_76436_u);
                this.poisonCooldown = LivingArmourUpgradePoisonResist.poisonCooldownTime[this.level];
                player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localize(LivingArmourUpgradePoisonResist.chatBase + "poisonRemove", new Object[0])), true);
            }
        }
        else if (this.poisonCooldown > 0) {
            --this.poisonCooldown;
        }
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.poisonResist";
    }
    
    @Override
    public int getMaxTier() {
        return 5;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradePoisonResist.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74768_a("poisonTimer", this.poisonCooldown);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.poisonCooldown = tag.func_74762_e("poisonTimer");
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradePoisonResist.tooltipBase + "poisonResist";
    }
    
    static {
        costs = new int[] { 2, 6, 14, 25, 40 };
        poisonCooldownTime = new int[] { 1200, 800, 600, 300, 100 };
        poisonMaxCure = new int[] { 0, 1, 2, 2, 3 };
    }
}
