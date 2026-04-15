// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public abstract class ItemBaubleModifier extends ItemBauble
{
    public ItemBaubleModifier(final String name) {
        super(name);
    }
    
    @Override
    public void onEquippedOrLoadedIntoWorld(final ItemStack stack, final EntityLivingBase player) {
        if (!player.field_70170_p.field_72995_K) {
            final Multimap<String, AttributeModifier> attributes = (Multimap<String, AttributeModifier>)HashMultimap.create();
            this.fillModifiers(attributes, stack);
            player.func_110140_aT().func_111147_b((Multimap)attributes);
        }
    }
    
    @Override
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        if (!player.field_70170_p.field_72995_K) {
            final Multimap<String, AttributeModifier> attributes = (Multimap<String, AttributeModifier>)HashMultimap.create();
            this.fillModifiers(attributes, stack);
            player.func_110140_aT().func_111148_a((Multimap)attributes);
        }
    }
    
    abstract void fillModifiers(final Multimap<String, AttributeModifier> p0, final ItemStack p1);
}
