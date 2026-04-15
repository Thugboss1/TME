// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.downgrade;

import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import org.apache.commons.codec.binary.StringUtils;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeMeleeDecrease extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] meleeDamage;
    
    public LivingArmourUpgradeMeleeDecrease(final int level) {
        super(level);
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers() {
        final Multimap<String, AttributeModifier> modifierMap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        final String name = this.getUniqueIdentifier() + "-DamageModifier1";
        modifierMap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(UUID.nameUUIDFromBytes(StringUtils.getBytesUtf8(name)), "DamageModifier1", LivingArmourUpgradeMeleeDecrease.meleeDamage[this.level], 1));
        return modifierMap;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.meleeDecrease";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeMeleeDecrease.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeMeleeDecrease.tooltipBase + "meleeDecrease";
    }
    
    @Override
    public boolean isDowngrade() {
        return true;
    }
    
    static {
        costs = new int[] { -10, -17, -28, -42, -60, -80, -100, -125, -160, -200 };
        meleeDamage = new double[] { -0.1, -0.2, -0.25, -0.3, -0.35, -0.4, -0.5, -0.6, -0.7, -0.8 };
    }
}
