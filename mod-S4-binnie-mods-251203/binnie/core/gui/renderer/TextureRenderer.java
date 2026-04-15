// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.renderer;

import binnie.core.api.gui.Alignment;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import binnie.core.BinnieCore;
import javax.annotation.Nullable;
import binnie.core.gui.resource.stylesheet.StyleSheetManager;
import binnie.core.api.gui.ITexture;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Area;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.client.config.GuiUtils;
import binnie.core.api.gui.IBorder;
import binnie.core.api.gui.IArea;
import binnie.core.gui.resource.stylesheet.IStyleSheet;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TextureRenderer
{
    private IStyleSheet styleSheet;
    
    private static void renderTexturePadded(final IArea area, final IArea texture, final IBorder padding) {
        int borderLeft = padding.getLeft();
        int borderRight = padding.getRight();
        int borderTop = padding.getTop();
        int borderBottom = padding.getBottom();
        final int posX = area.pos().xPos();
        final int posY = area.pos().yPos();
        final int width = area.size().xPos();
        final int height = area.size().yPos();
        final int textWidth = texture.width();
        final int textHeight = texture.height();
        final int u = texture.xPos();
        final int v = texture.yPos();
        if (borderTop + borderBottom > height) {
            borderTop = height / 2;
            borderBottom = height / 2;
        }
        if (borderLeft + borderRight > width) {
            borderLeft = width / 2;
            borderRight = width / 2;
        }
        GuiUtils.drawTexturedModalRect(posX, posY, u, v, borderLeft, borderTop, 0.0f);
        GuiUtils.drawTexturedModalRect(posX + width - borderRight, posY, u + textWidth - borderRight, v, borderRight, borderTop, 0.0f);
        GuiUtils.drawTexturedModalRect(posX, posY + height - borderBottom, u, v + textHeight - borderBottom, borderLeft, borderBottom, 0.0f);
        GuiUtils.drawTexturedModalRect(posX + width - borderRight, posY + height - borderBottom, u + textWidth - borderRight, v + textHeight - borderBottom, borderRight, borderBottom, 0.0f);
        int texturingWidth;
        for (int currentXPos = borderLeft; currentXPos < width - borderRight; currentXPos += texturingWidth) {
            final int distanceXRemaining = width - borderRight - currentXPos;
            texturingWidth = textWidth - borderLeft - borderRight;
            if (texturingWidth > distanceXRemaining) {
                texturingWidth = distanceXRemaining;
            }
            if (texturingWidth <= 0) {
                break;
            }
            GuiUtils.drawTexturedModalRect(posX + currentXPos, posY, u + borderLeft, v, texturingWidth, borderTop, 0.0f);
            GuiUtils.drawTexturedModalRect(posX + currentXPos, posY + height - borderBottom, u + borderLeft, v + textHeight - borderBottom, texturingWidth, borderBottom, 0.0f);
            int texturingHeight;
            for (int currentYPos = borderTop; currentYPos < height - borderBottom; currentYPos += texturingHeight) {
                final int distanceYRemaining = height - borderBottom - currentYPos;
                texturingHeight = textHeight - borderTop - borderBottom;
                if (texturingHeight > distanceYRemaining) {
                    texturingHeight = distanceYRemaining;
                }
                if (texturingHeight <= 0) {
                    break;
                }
                GuiUtils.drawTexturedModalRect(posX + currentXPos, posY + currentYPos, u + borderLeft, v + borderTop, texturingWidth, texturingHeight, 0.0f);
            }
        }
        int texturingHeight2;
        for (int currentYPos2 = borderTop; currentYPos2 < height - borderBottom; currentYPos2 += texturingHeight2) {
            final int distanceYRemaining2 = height - borderBottom - currentYPos2;
            texturingHeight2 = textHeight - borderTop - borderBottom;
            if (texturingHeight2 > distanceYRemaining2) {
                texturingHeight2 = distanceYRemaining2;
            }
            if (texturingHeight2 <= 0) {
                break;
            }
            GuiUtils.drawTexturedModalRect(posX, posY + currentYPos2, u, v + borderTop, borderLeft, texturingHeight2, 0.0f);
            GuiUtils.drawTexturedModalRect(posX + width - borderRight, posY + currentYPos2, u + textWidth - borderRight, v + borderTop, borderRight, texturingHeight2, 0.0f);
        }
    }
    
    public void setStyleSheet(final IStyleSheet styleSheet) {
        this.styleSheet = styleSheet;
    }
    
    public final void preRender(final IWidget widget, final int guiWidth, final int guiHeight) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)widget.getPosition().xPos(), (float)widget.getPosition().yPos(), 0.0f);
        RenderUtil.setColour(widget.getColor());
        if (widget.isCroppedWidet()) {
            final IWidget cropRelative = (widget.getCropWidget() != null) ? widget.getCropWidget() : widget;
            final IPoint pos = cropRelative.getAbsolutePosition();
            final IArea cropZone = widget.getCroppedZone();
            GL11.glEnable(3089);
            this.limitArea(new Area(pos.add(cropZone.pos()), cropZone.size()), guiWidth, guiHeight);
        }
        GlStateManager.func_179097_i();
    }
    
    public final void postRender(final IWidget widget) {
        if (widget.isCroppedWidet()) {
            GL11.glDisable(3089);
        }
        GlStateManager.func_179126_j();
        GlStateManager.func_179121_F();
    }
    
    public ITexture getTexture(final Object key) {
        if (key instanceof ITexture) {
            return (ITexture)key;
        }
        if (!this.styleSheet.hasTexture(key)) {
            return StyleSheetManager.getDefaultTexture(key);
        }
        return this.styleSheet.getTexture(key);
    }
    
    public void setTexture(@Nullable final ITexture texture) {
        if (texture != null) {
            BinnieCore.getBinnieProxy().bindTexture(texture.getResourceLocation());
        }
    }
    
    public void texture(final Object texture, final IPoint position) {
        this.texture(this.getTexture(texture), position);
    }
    
    public void texture(@Nullable final ITexture texture, final IPoint position) {
        if (texture == null) {
            return;
        }
        this.setTexture(texture);
        final IPoint point = position.sub(texture.getBorder().getLeft(), texture.getBorder().getTop());
        final IArea textureArea = texture.getArea().outset(texture.getBorder());
        GuiUtils.drawTexturedModalRect(point.xPos(), point.yPos(), textureArea.pos().xPos(), textureArea.pos().yPos(), textureArea.size().xPos(), textureArea.size().yPos(), 0.0f);
    }
    
    public void texture(final Object window, final IArea area) {
        this.texture(this.getTexture(window), area);
    }
    
    public void texture(@Nullable final ITexture texture, final IArea area) {
        if (texture == null) {
            return;
        }
        this.setTexture(texture);
        final IArea textureArea = texture.getArea().outset(texture.getBorder());
        final IArea targetArea = area.outset(texture.getBorder());
        if (textureArea.width() == targetArea.width() && textureArea.height() == targetArea.height()) {
            final IPoint position = targetArea.pos();
            GuiUtils.drawTexturedModalRect(position.xPos(), position.yPos(), textureArea.pos().xPos(), textureArea.pos().yPos(), textureArea.size().xPos(), textureArea.size().yPos(), 0.0f);
        }
        else {
            renderTexturePadded(targetArea, textureArea, texture.getTotalPadding());
        }
    }
    
    public void limitArea(final IArea area, final int guiWidth, final int guiHeight) {
        float x = (float)area.pos().xPos();
        float y = (float)area.pos().yPos();
        float w = (float)area.size().xPos();
        float h = (float)area.size().yPos();
        y = guiHeight - (y + h);
        final Minecraft minecraft = Minecraft.func_71410_x();
        final float scaleX = guiWidth / (float)minecraft.field_71443_c;
        final float scaleY = guiHeight / (float)minecraft.field_71440_d;
        x += 0.0f;
        y += 0.0f;
        w += 0.0f;
        h += 0.0f;
        GL11.glScissor((int)(x / scaleX), (int)(y / scaleY), (int)(w / scaleX), (int)(h / scaleY));
    }
    
    public int textHeight(final String text, final int width) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final FontRenderer fontRenderer = minecraft.field_71466_p;
        return fontRenderer.func_78271_c(text, width).size() * RenderUtil.getTextHeight();
    }
    
    public void texturePercentage(final ITexture texture, final IArea area, final Alignment direction, final float percentage) {
        final int dist = (direction == Alignment.TOP || direction == Alignment.BOTTOM) ? Math.round(percentage * texture.height()) : Math.round(percentage * texture.width());
        final int dim = (direction == Alignment.TOP || direction == Alignment.BOTTOM) ? texture.height() : texture.width();
        int x = area.pos().xPos();
        int y = area.pos().yPos();
        int w = area.size().xPos();
        int h = area.size().yPos();
        switch (direction) {
            case TOP: {
                h *= (int)percentage;
                break;
            }
            case RIGHT: {
                x += (int)((1.0f - percentage) * w);
                w *= (int)percentage;
                break;
            }
            case LEFT: {
                w *= (int)percentage;
                break;
            }
            case BOTTOM: {
                y += h - (int)(percentage * h);
                h *= (int)percentage;
                break;
            }
        }
        this.texture(texture.crop(direction, dim - dist), new Area(x, y, w, h));
    }
}
