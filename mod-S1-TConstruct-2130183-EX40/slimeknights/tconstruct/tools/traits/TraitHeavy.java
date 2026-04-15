// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.UUID;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitHeavy extends AbstractTrait
{
    protected static final UUID KNOCKBACK_MODIFIER;
    
    public TraitHeavy() {
        super("heavy", 16777215);
    }
    
    @Override
    public void getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack stack, final Multimap<String, AttributeModifier> attributeMap) {
        if (slot == EntityEquipmentSlot.MAINHAND || slot == EntityEquipmentSlot.OFFHAND) {
            attributeMap.put((Object)SharedMonsterAttributes.field_111266_c.func_111108_a(), (Object)new AttributeModifier(TraitHeavy.KNOCKBACK_MODIFIER, "Knockback modifier", 1.0, 0));
        }
    }
    
    static {
        KNOCKBACK_MODIFIER = UUID.fromString("cca17597-84ae-44fe-bf98-ca08a9047079");
    }
}
