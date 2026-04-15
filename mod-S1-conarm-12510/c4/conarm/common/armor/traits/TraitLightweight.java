// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.Util;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.UUID;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitLightweight extends AbstractArmorTrait
{
    protected static final UUID[] SPEED_MODIFIERS;
    private static final double SPEED_PER_LEVEL = 0.05;
    
    public TraitLightweight() {
        super("lightweight", 65280);
    }
    
    public void getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack stack, final Multimap<String, AttributeModifier> attributeMap) {
        if (slot == EntityLiving.func_184640_d(stack)) {
            attributeMap.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(TraitLightweight.SPEED_MODIFIERS[slot.func_188454_b()], "Lightweight trait modifier", 0.05, 2));
        }
    }
    
    public List<String> getExtraInfo(final ItemStack tool, final NBTTagCompound modifierTag) {
        final String loc = String.format("modifier.%s.extra", this.getModifierIdentifier());
        return (List<String>)ImmutableList.of((Object)Util.translateFormatted(loc, new Object[] { Util.dfPercent.format(0.05) }));
    }
    
    static {
        SPEED_MODIFIERS = new UUID[] { UUID.fromString("6b1a5e14-1589-4273-86c4-cc0df937c108"), UUID.fromString("69c21f84-449d-4e18-89c1-b9f7b5ca98f0"), UUID.fromString("37f79f7c-5cca-426b-824b-9ba2ced92337"), UUID.fromString("1316663f-febe-430f-8714-94bf21118ab6") };
    }
}
