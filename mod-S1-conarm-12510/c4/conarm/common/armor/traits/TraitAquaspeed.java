// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.text.TextFormatting;
import java.util.UUID;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitAquaspeed extends AbstractArmorTrait
{
    protected static final UUID[] SWIMSPEED_MODIFIERS;
    private static final double SWIMSPEED_PER_LEVEL = 0.675;
    
    public TraitAquaspeed() {
        super("aquaspeed", TextFormatting.AQUA);
    }
    
    public void getAttributeModifiers(@Nonnull final EntityEquipmentSlot slot, final ItemStack stack, final Multimap<String, AttributeModifier> attributeMap) {
        if (slot == EntityLiving.func_184640_d(stack)) {
            attributeMap.put((Object)EntityPlayer.SWIM_SPEED.func_111108_a(), (Object)new AttributeModifier(TraitAquaspeed.SWIMSPEED_MODIFIERS[slot.func_188454_b()], "Aquaspeed trait modifier", 0.675, 0));
        }
    }
    
    public void onArmorTick(final ItemStack tool, final World world, final EntityPlayer player) {
        if (player.func_70090_H() && player.func_70093_af()) {
            player.field_70181_x *= 1.1;
        }
    }
    
    static {
        SWIMSPEED_MODIFIERS = new UUID[] { UUID.fromString("21929d25-2631-4df7-9bf4-a80f084e7bf4"), UUID.fromString("2dfcd5ff-f0c3-4012-a438-e961fcd7420f"), UUID.fromString("eb94ffe8-959b-4440-a15b-00122626eed6"), UUID.fromString("e673b8ee-7241-4fbd-9aa3-2bf3b8c7e807") };
    }
}
