// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.upgrade;

import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import org.apache.commons.codec.binary.StringUtils;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeKnockbackResist extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] kbModifier;
    public static final int[] healthModifier;
    
    public LivingArmourUpgradeKnockbackResist(final int level) {
        super(level);
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers() {
        final Multimap<String, AttributeModifier> modifierMap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        String name = this.getUniqueIdentifier() + "-KnockbackModifier1";
        modifierMap.put((Object)SharedMonsterAttributes.field_111266_c.func_111108_a(), (Object)new AttributeModifier(UUID.nameUUIDFromBytes(StringUtils.getBytesUtf8(name)), "KnockbackModifier1", LivingArmourUpgradeKnockbackResist.kbModifier[this.level], 0));
        if (LivingArmourUpgradeKnockbackResist.healthModifier[this.level] > 0) {
            name = this.getUniqueIdentifier() + "-HealthModifier1";
            modifierMap.put((Object)SharedMonsterAttributes.field_111267_a.func_111108_a(), (Object)new AttributeModifier(UUID.nameUUIDFromBytes(StringUtils.getBytesUtf8(name)), "HealthModifier1", (double)LivingArmourUpgradeKnockbackResist.healthModifier[this.level], 0));
        }
        return modifierMap;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.knockback";
    }
    
    @Override
    public int getMaxTier() {
        return 5;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeKnockbackResist.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeKnockbackResist.tooltipBase + "knockback";
    }
    
    static {
        costs = new int[] { 3, 7, 13, 26, 42 };
        kbModifier = new double[] { 0.2, 0.4, 0.6, 0.8, 1.0 };
        healthModifier = new int[] { 0, 0, 0, 4, 10 };
    }
}
