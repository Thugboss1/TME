// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.controls.container.client.GuiSlotControl;
import com.creativemd.creativecore.client.avatar.AvatarItemStack;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.client.avatar.Avatar;

public abstract class GuiAvatarLabelClickable extends GuiClickableLabel
{
    public int avatarSize;
    public int spaceBetween;
    public Avatar avatar;
    public boolean avatarLeft;
    
    public GuiAvatarLabelClickable(final String name, final String title, final int x, final int y, final int color, final Avatar avatar, final boolean avatarLeft) {
        super(name, title, x, y, GuiRenderHelper.instance.getStringWidth(title), 16, color);
        this.avatarSize = 16;
        this.spaceBetween = 6;
        this.width += this.getAdditionalSize();
        this.avatar = avatar;
        this.avatarLeft = avatarLeft;
    }
    
    public GuiAvatarLabelClickable(final String title, final int x, final int y, final int color, final Avatar avatar) {
        this(title, title, x, y, color, avatar, true);
    }
    
    @Override
    protected int getAdditionalSize() {
        return this.avatarSize + this.spaceBetween;
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        if (this.avatarLeft) {
            super.renderContent(helper, style, width, height);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(width / 2 - (helper.getStringWidth(this.caption) + this.getAdditionalSize()) / 2), (float)(height / 2 - this.avatarSize / 2), 0.0f);
            this.avatar.handleRendering(helper, this.avatarSize, this.avatarSize);
            GlStateManager.func_179121_F();
        }
        else {
            helper.font.func_175063_a(this.caption, 0.0f, 0.0f, this.getColor());
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(helper.font.func_78256_a(this.caption) + this.spaceBetween), (float)(height / 2 - this.avatarSize / 2), 0.0f);
            this.avatar.handleRendering(helper, this.avatarSize, this.avatarSize);
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    public List<String> getTooltip() {
        if (this.avatar instanceof AvatarItemStack) {
            return GuiSlotControl.getTooltip(((AvatarItemStack)this.avatar).stack);
        }
        return super.getTooltip();
    }
}
