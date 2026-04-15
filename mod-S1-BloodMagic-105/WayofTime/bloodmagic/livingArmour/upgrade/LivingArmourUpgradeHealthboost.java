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
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeHealthboost extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final int[] healthModifier;
    
    public LivingArmourUpgradeHealthboost(final int level) {
        super(level);
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers() {
        final Multimap<String, AttributeModifier> modifierMap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        final String name = this.getUniqueIdentifier() + "-HealthModifier1";
        modifierMap.put((Object)SharedMonsterAttributes.field_111267_a.func_111108_a(), (Object)new AttributeModifier(UUID.nameUUIDFromBytes(StringUtils.getBytesUtf8(name)), "HealthModifier1", (double)LivingArmourUpgradeHealthboost.healthModifier[this.level], 0));
        return modifierMap;
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.health";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeHealthboost.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeHealthboost.tooltipBase + "health";
    }
    
    static {
        costs = new int[] { 5, 12, 20, 35, 49, 78, 110, 160, 215, 320 };
        healthModifier = new int[] { 4, 8, 12, 16, 20, 26, 32, 38, 44, 50 };
    }
}
