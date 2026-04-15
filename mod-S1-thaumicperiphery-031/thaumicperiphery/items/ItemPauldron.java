// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.items;

import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;

public class ItemPauldron extends ItemAttributeBauble
{
    protected static final UUID ARMOR_MODIFIER;
    protected static final UUID TOUGHNESS_MODIFIER;
    
    public ItemPauldron() {
        super("pauldron");
        this.func_77625_d(1);
        this.func_77627_a(false);
        this.attributeMap.put((Object)SharedMonsterAttributes.field_188791_g.func_111108_a(), (Object)new AttributeModifier(ItemPauldron.ARMOR_MODIFIER, "pauldron armor", 2.0, 0));
        this.attributeMap.put((Object)SharedMonsterAttributes.field_189429_h.func_111108_a(), (Object)new AttributeModifier(ItemPauldron.TOUGHNESS_MODIFIER, "pauldron armor toughness", 1.0, 0));
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.BODY;
    }
    
    static {
        ARMOR_MODIFIER = UUID.fromString("371929FC-4CBC-11E8-842F-0ED5F89F718B");
        TOUGHNESS_MODIFIER = UUID.fromString("22E6BD72-4CBD-11E8-842F-0ED5F89F718B");
    }
}
