// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;

public class WidgetSlotDisablable extends WidgetSlot implements IWidgetServerNetwork
{
    boolean enabled;
    String methodName;
    
    public WidgetSlotDisablable(final IInventory inv, final int slot, final int x, final int y, final String methodName) {
        super(inv, slot, x, y);
        this.enabled = true;
        this.methodName = methodName;
    }
    
    @Override
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return this.enabled;
    }
    
    public boolean func_111238_b() {
        try {
            return (boolean)this.field_75224_c.getClass().getMethod(this.methodName, (Class<?>[])new Class[0]).invoke(this.field_75224_c, new Object[0]);
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        if (!this.enabled) {
            final boolean blendLevel = GlStateManager.field_179157_e.field_179213_a.field_179201_b;
            if (!blendLevel) {
                GlStateManager.func_179147_l();
            }
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.4f);
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 0, 0, 18, 18);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            if (!blendLevel) {
                GlStateManager.func_179084_k();
            }
        }
    }
    
    @Override
    public void addToDescription(final XUPacketBuffer packet) {
        packet.writeBoolean(this.enabled);
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        this.enabled = packet.readBoolean();
    }
}
