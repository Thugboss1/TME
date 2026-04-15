// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers.slots;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;

public class SlotHandler
{
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void loadTextures(final TextureStitchEvent.Pre event) {
        this.registerTexture(event, "energycontrol:slots/slot_card");
        this.registerTexture(event, "energycontrol:slots/slot_color");
        this.registerTexture(event, "energycontrol:slots/slot_range");
        this.registerTexture(event, "energycontrol:slots/slot_touch");
        this.registerTexture(event, "energycontrol:slots/slot_power");
        this.registerTexture(event, "zlib:slots/slot_chargeable");
        this.registerTexture(event, "zlib:slots/slot_dischargeable_0");
        this.registerTexture(event, "zlib:slots/slot_dischargeable_1");
        this.registerTexture(event, "zlib:slots/slot_dischargeable_2");
        this.registerTexture(event, "zlib:slots/slot_transformer");
    }
    
    private void registerTexture(final TextureStitchEvent.Pre event, final String texture) {
        event.getMap().func_174942_a(new ResourceLocation(texture));
    }
}
