// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.modifiers.accessories;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.utils.ModifierTagHolder;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.client.event.FOVUpdateEvent;
import net.minecraftforge.common.MinecraftForge;

public class ModTravelGoggles extends AbstractTravelGoggles
{
    public ModTravelGoggles() {
        super(VisionType.ZOOM);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onFOVUpdate(final FOVUpdateEvent evt) {
        final ItemStack stack = evt.getEntity().func_184582_a(EntityEquipmentSlot.HEAD);
        final ModifierTagHolder modtag = ModifierTagHolder.getModifier(stack, this.getModifierIdentifier());
        final GogglesData data = (GogglesData)modtag.getTagData((Class)GogglesData.class);
        if (data.goggles) {
            evt.setNewfov(0.3f);
        }
    }
}
