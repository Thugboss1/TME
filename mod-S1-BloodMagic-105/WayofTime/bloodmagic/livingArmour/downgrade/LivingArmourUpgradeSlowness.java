// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour.downgrade;

import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.ILivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.UUID;
import org.apache.commons.codec.binary.StringUtils;
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;

public class LivingArmourUpgradeSlowness extends LivingArmourUpgrade
{
    public static final int[] costs;
    public static final double[] speedModifier;
    
    public LivingArmourUpgradeSlowness(final int level) {
        super(level);
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers() {
        final Multimap<String, AttributeModifier> modifierMap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        final String name = this.getUniqueIdentifier() + "-SpeedModifier1";
        modifierMap.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(UUID.nameUUIDFromBytes(StringUtils.getBytesUtf8(name)), "SpeedModifier1", LivingArmourUpgradeSlowness.speedModifier[this.level], 1));
        return modifierMap;
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player, final ILivingArmour livingArmour) {
    }
    
    @Override
    public String getUniqueIdentifier() {
        return "bloodmagic.upgrade.slowness";
    }
    
    @Override
    public int getMaxTier() {
        return 10;
    }
    
    @Override
    public int getCostOfUpgrade() {
        return LivingArmourUpgradeSlowness.costs[this.level];
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public String getTranslationKey() {
        return LivingArmourUpgradeSlowness.tooltipBase + "slowness";
    }
    
    @Override
    public boolean isDowngrade() {
        return true;
    }
    
    static {
        costs = new int[] { -10, -17, -23, -35, -48, -60, -80, -110, -160, -200 };
        speedModifier = new double[] { -0.1, -0.2, -0.3, -0.4, -0.45, -0.5, -0.55, -0.6, -0.65, -0.7 };
    }
}
