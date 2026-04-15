// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers;

import slimeknights.tconstruct.library.modifiers.IToolMod;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.UUID;
import c4.conarm.lib.modifiers.ArmorModifierTrait;

public class ModTelekinetic extends ArmorModifierTrait
{
    protected static final UUID MODIFIER;
    private static final int BONUS = 2;
    
    public ModTelekinetic() {
        super("telekinetic", 13421823);
    }
    
    public void getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack stack, final Multimap<String, AttributeModifier> attributeMap) {
        if (slot == EntityLiving.func_184640_d(stack)) {
            attributeMap.put((Object)EntityPlayer.REACH_DISTANCE.func_111108_a(), (Object)new AttributeModifier(ModTelekinetic.MODIFIER, "Telekinetic modifier", 2.0, 0));
        }
    }
    
    public boolean canApplyTogether(final IToolMod otherModifier) {
        return otherModifier != ArmorModifiers.modDexterous && otherModifier != ArmorModifiers.modPowerful;
    }
    
    @Override
    public boolean canApplyCustom(final ItemStack stack) {
        return EntityLiving.func_184640_d(stack) == EntityEquipmentSlot.CHEST && super.canApplyCustom(stack);
    }
    
    static {
        MODIFIER = UUID.fromString("977d0979-9679-488b-9fe3-15a56514bbb2");
    }
}
