// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;

public class ItemReachRing extends ItemBaubleModifier
{
    public ItemReachRing() {
        super("reachRing");
    }
    
    @Override
    void fillModifiers(final Multimap<String, AttributeModifier> attributes, final ItemStack stack) {
        attributes.put((Object)EntityPlayer.REACH_DISTANCE.func_111108_a(), (Object)new AttributeModifier(ItemBauble.getBaubleUUID(stack), "Reach Ring", 3.5, 0).func_111168_a(false));
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
}
