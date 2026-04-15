// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour;

import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public abstract class LivingArmourUpgrade
{
    public static String chatBase;
    public static String tooltipBase;
    protected int level;
    
    public LivingArmourUpgrade(final int level) {
        this.level = 0;
        this.level = Math.min(level, this.getMaxTier() - 1);
    }
    
    public double getAdditionalDamageOnHit(final double damage, final EntityPlayer wearer, final EntityLivingBase hitEntity, final ItemStack weapon) {
        return 0.0;
    }
    
    public double getKnockbackOnHit(final EntityPlayer wearer, final EntityLivingBase hitEntity, final ItemStack weapon) {
        return 0.0;
    }
    
    public double getArmourProtection(final EntityLivingBase wearer, final DamageSource source) {
        return 0.0;
    }
    
    public int getUpgradeLevel() {
        return this.level;
    }
    
    public abstract String getUniqueIdentifier();
    
    public abstract String getTranslationKey();
    
    public abstract int getMaxTier();
    
    public abstract int getCostOfUpgrade();
    
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers() {
        return (Multimap<String, AttributeModifier>)HashMultimap.create();
    }
    
    public double getMiningSpeedModifier(final EntityPlayer player) {
        return 1.0;
    }
    
    public abstract void writeToNBT(final NBTTagCompound p0);
    
    public abstract void readFromNBT(final NBTTagCompound p0);
    
    public int getRunicShielding() {
        return 0;
    }
    
    public boolean runOnClient() {
        return false;
    }
    
    public boolean isDowngrade() {
        return false;
    }
    
    static {
        LivingArmourUpgrade.chatBase = "chat.bloodmagic.livingArmour.upgrade.";
        LivingArmourUpgrade.tooltipBase = "tooltip.bloodmagic.livingArmour.upgrade.";
    }
}
