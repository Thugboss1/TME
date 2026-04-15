// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import javax.annotation.Nonnull;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.Lang;
import com.mojang.realmsclient.gui.ChatFormatting;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureManager;
import java.util.function.Consumer;

public class WidgetProgressArrowBase extends WidgetBase
{
    public static final int ARROW_WIDTH = 22;
    public static final int ARROW_HEIGHT = 17;
    public static Consumer<String> setCategory;
    byte curWidth;
    
    public WidgetProgressArrowBase(final int x, final int y) {
        this(x, y, (byte)0);
    }
    
    public WidgetProgressArrowBase(final int x, final int y, final byte curWidth) {
        super(x, y, 22, 17);
        this.curWidth = curWidth;
    }
    
    @Nonnull
    public static IWidget getJEIWidget(final Runnable runnable, final WidgetProgressArrowBase base) {
        if (runnable == null) {
            return IWidget.NULL_INSTANCE;
        }
        return new IWidgetMouseInput() {
            @Override
            public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton, final boolean mouseOver) {
                if (mouseOver && mouseButton == 0) {
                    runnable.run();
                }
            }
            
            @Override
            public void mouseReleased(final int mouseX, final int mouseY, final int mouseButton, final boolean mouseOver) {
            }
            
            @Override
            public void mouseClickMove(final int mouseX, final int mouseY, final int mouseButton, final long timeSinceLastMove, final boolean mouseOver) {
            }
            
            @Override
            public void mouseWheelScroll(final int delta, final boolean mouseOver) {
            }
            
            @Override
            public void mouseTick(final int mouseX, final int mouseY, final boolean mouseOver) {
            }
            
            @Override
            public boolean usesMouseWheel() {
                return false;
            }
            
            @Override
            public int getX() {
                return base.getX();
            }
            
            @Override
            public int getY() {
                return base.getY();
            }
            
            @Override
            public int getW() {
                return base.getW();
            }
            
            @Override
            public int getH() {
                return base.getH();
            }
            
            @Override
            public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
            }
            
            @Override
            public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
            }
            
            @Override
            public void addToContainer(final DynamicContainer container) {
            }
            
            @Override
            public List<String> getToolTip() {
                return (List<String>)ImmutableList.of((Object)Lang.translate(ChatFormatting.BLUE + "Click for recipes" + ChatFormatting.RESET));
            }
            
            @Override
            public void addToGui(final DynamicGui gui) {
            }
        };
    }
    
    @Override
    public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        if (this.curWidth > 0 && this.curWidth != -1) {
            manager.func_110577_a(gui.getWidgetTexture());
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 98, 16, this.curWidth, 16);
        }
    }
    
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        if (this.curWidth == -1) {
            manager.func_110577_a(gui.getWidgetTexture());
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 98, 32, 22, 16);
        }
        else if (this.curWidth < 22) {
            manager.func_110577_a(gui.getWidgetTexture());
            gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 98, 0, 22, 16);
        }
    }
    
    public List<String> getErrorMessage() {
        return null;
    }
    
    public IWidget getJEIWidget(final String uid) {
        if (WidgetProgressArrowBase.setCategory == null) {
            return IWidget.NULL_INSTANCE;
        }
        final Runnable runnable = () -> WidgetProgressArrowBase.setCategory.accept(uid);
        final WidgetProgressArrowBase base = this;
        return getJEIWidget(runnable, base);
    }
    
    static {
        WidgetProgressArrowBase.setCategory = null;
    }
}
