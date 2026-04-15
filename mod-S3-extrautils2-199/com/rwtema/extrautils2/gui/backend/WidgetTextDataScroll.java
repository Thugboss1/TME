// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

public abstract class WidgetTextDataScroll extends WidgetTextData implements IAdditionalWidgets
{
    WidgetScrollBar scrollBar;
    List<String> strings;
    int numLines;
    
    public WidgetTextDataScroll(final int x, final int y, final int w, final int h) {
        super(x, y, w - 14, h);
        this.strings = new ArrayList<String>();
        this.scrollBar = new WidgetScrollBar(x + w - 14, y, h, 0, 1) {
            @Override
            protected void onChange() {
            }
        };
        this.scrollBar.hideWhenInvalid = true;
        this.numLines = h / 9;
    }
    
    @Override
    public List<IWidget> getAdditionalWidgets() {
        return Lists.newArrayList((Object[])new IWidget[] { this.scrollBar });
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        super.handleDescriptionPacket(packet);
        if (this.msg != null) {
            this.strings = this.gui.getFontRenderer().func_78271_c(this.msg, this.w);
        }
        else {
            this.strings = new ArrayList<String>();
        }
        this.scrollBar.setValues(0, Math.max(0, this.strings.size() - this.numLines));
    }
    
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
    }
    
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        if (this.msg == null || this.strings.isEmpty()) {
            return;
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int scrollValue = this.scrollBar.scrollValue;
        final List<String> strings = this.strings;
        for (int i = scrollValue; i < Math.min(strings.size(), scrollValue + this.numLines); ++i) {
            gui.getFontRenderer().func_78276_b((String)strings.get(i), guiLeft + this.getX(), guiTop + this.getY() + (i - scrollValue) * 9, 4210752);
        }
    }
}
