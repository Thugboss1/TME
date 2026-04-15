// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.armor.ArmorModifications;
import net.minecraft.entity.player.EntityPlayer;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitInfernal extends AbstractArmorTrait
{
    private static final float MODIFIER = 0.2f;
    
    public TraitInfernal() {
        super("infernal", 16711680);
    }
    
    @Override
    public ArmorModifications getModifications(final EntityPlayer player, final ArmorModifications mods, final ItemStack armor, final DamageSource source, final double damage, final int slot) {
        if (source.func_76346_g() instanceof EntityLivingBase) {
            for (final EnumCreatureType creatureType : EnumCreatureType.values()) {
                for (final Biome.SpawnListEntry spawnListEntry : ((Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation("hell"))).func_76747_a(creatureType)) {
                    if (spawnListEntry.field_76300_b.equals(source.func_76346_g().getClass())) {
                        return super.getModifications(player, mods, armor, source, damage, slot);
                    }
                }
            }
        }
        mods.addEffectiveness(0.2f);
        return super.getModifications(player, mods, armor, source, damage, slot);
    }
    
    public List<String> getExtraInfo(final ItemStack armor, final NBTTagCompound modifierTag) {
        final String loc = String.format("modifier.%s.extra", this.getModifierIdentifier());
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, new Object[] { Util.dfPercent.format(0.20000000298023224) }));
    }
}
