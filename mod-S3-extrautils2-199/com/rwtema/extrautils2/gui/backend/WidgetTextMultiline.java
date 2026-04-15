// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureManager;
import org.apache.commons.lang3.tuple.Pair;
import com.rwtema.extrautils2.ExtraUtils2;

public class WidgetTextMultiline extends WidgetText
{
    public WidgetTextMultiline(final int x, final int y, final String msg) {
        super(x, y, msg);
    }
    
    public WidgetTextMultiline(final int x, final int y, final String msg, final int w) {
        this(x, y, w, ExtraUtils2.proxy.apply(DynamicContainer.STRING_HEIGHTS, (Pair<String, Integer>)Pair.of((Object)msg, (Object)w)), 1, 4210752, msg);
    }
    
    public WidgetTextMultiline(final int x, final int y, final int align, final int color, final String msg) {
        super(x, y, align, color, msg);
    }
    
    public WidgetTextMultiline(final int x, final int y, final int w, final int h, final int align, final int color, final String msg) {
        super(x, y, w, h, align, color, msg);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        if (this.msg == null) {
            return;
        }
        final int x = this.getX() + (1 - this.align) * (this.getW() - gui.getFontRenderer().func_78256_a(this.getMsgClient())) / 2;
        gui.getFontRenderer().func_78279_b(this.msg, guiLeft + x, guiTop + this.getY(), this.getW(), 4210752);
        manager.func_110577_a(gui.getWidgetTexture());
    }
}
