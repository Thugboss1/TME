// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import slimeknights.tconstruct.library.modifiers.IToolMod;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.UUID;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModPowerful extends ArmorModifierTrait
{
    protected static final UUID MODIFIER;
    private static final float BONUS = 0.15f;
    
    public ModPowerful() {
        super("powerful", 16774902);
    }
    
    public void getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack stack, final Multimap<String, AttributeModifier> attributeMap) {
        if (slot == EntityLiving.func_184640_d(stack)) {
            attributeMap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ModPowerful.MODIFIER, "Powerful modifier", 0.15000000596046448, 2));
        }
    }
    
    public boolean canApplyTogether(final IToolMod otherModifier) {
        return otherModifier != ArmorModifiers.modDexterous && otherModifier != ArmorModifiers.modTelekinetic;
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.CHEST && super.canApplyCustom(stack);
    }
    
    static {
        MODIFIER = UUID.fromString("4f9a3e7a-b2b3-4a64-9d62-ccc12de940af");
    }
}
