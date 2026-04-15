// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

import java.io.IOException;
import java.util.List;
import org.lwjgl.input.Mouse;
import cofh.core.util.Rectangle4i;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Iterator;
import cofh.core.util.helpers.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.gui.GuiContainerCore;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import cofh.core.gui.element.ElementBase;

public abstract class TabBase extends ElementBase
{
    public static final ResourceLocation DEFAULT_TEXTURE_LEFT;
    public static final ResourceLocation DEFAULT_TEXTURE_RIGHT;
    public static final int LEFT = 0;
    public static final int RIGHT = 1;
    public static int tabExpandSpeed;
    protected int offsetX;
    protected int offsetY;
    public boolean open;
    public boolean fullyOpen;
    public int side;
    public int headerColor;
    public int subheaderColor;
    public int textColor;
    public int backgroundColor;
    protected int currentShiftX;
    protected int currentShiftY;
    public int minWidth;
    public int maxWidth;
    public int currentWidth;
    public int minHeight;
    public int maxHeight;
    public int currentHeight;
    protected ArrayList<ElementBase> elements;
    
    public TabBase(final GuiContainerCore gui) {
        super(gui, 0, 0);
        this.offsetX = 0;
        this.offsetY = 0;
        this.side = 1;
        this.headerColor = 14797103;
        this.subheaderColor = 11186104;
        this.textColor = 0;
        this.backgroundColor = 16777215;
        this.currentShiftX = 0;
        this.currentShiftY = 0;
        this.minWidth = 22;
        this.maxWidth = 124;
        this.currentWidth = this.minWidth;
        this.minHeight = 22;
        this.maxHeight = 22;
        this.currentHeight = this.minHeight;
        this.elements = new ArrayList<ElementBase>();
        this.texture = TabBase.DEFAULT_TEXTURE_RIGHT;
    }
    
    public TabBase(final GuiContainerCore gui, final int side) {
        super(gui, 0, 0);
        this.offsetX = 0;
        this.offsetY = 0;
        this.side = 1;
        this.headerColor = 14797103;
        this.subheaderColor = 11186104;
        this.textColor = 0;
        this.backgroundColor = 16777215;
        this.currentShiftX = 0;
        this.currentShiftY = 0;
        this.minWidth = 22;
        this.maxWidth = 124;
        this.currentWidth = this.minWidth;
        this.minHeight = 22;
        this.maxHeight = 22;
        this.currentHeight = this.minHeight;
        this.elements = new ArrayList<ElementBase>();
        this.side = side;
        if (side == 0) {
            this.texture = TabBase.DEFAULT_TEXTURE_LEFT;
        }
        else {
            this.texture = TabBase.DEFAULT_TEXTURE_RIGHT;
        }
    }
    
    public TabBase setOffsets(final int x, final int y) {
        this.posX -= this.offsetX;
        this.posY -= this.offsetY;
        this.offsetX = x;
        this.offsetY = y;
        this.posX += this.offsetX;
        this.posY += this.offsetY;
        return this;
    }
    
    @Override
    public TabBase setPosition(final int posX, final int posY) {
        this.posX = posX + this.offsetX;
        this.posY = posY + this.offsetY;
        return this;
    }
    
    protected void drawForeground() {
    }
    
    protected void drawBackground() {
        final float colorR = (this.backgroundColor >> 16 & 0xFF) / 255.0f;
        final float colorG = (this.backgroundColor >> 8 & 0xFF) / 255.0f;
        final float colorB = (this.backgroundColor & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(colorR, colorG, colorB, 1.0f);
        RenderHelper.bindTexture(this.texture);
        this.gui.func_73729_b(0, 4, 0, 256 - this.currentHeight + 4, 4, this.currentHeight - 4);
        this.gui.func_73729_b(4, 0, 256 - this.currentWidth + 4, 0, this.currentWidth - 4, 4);
        this.gui.func_73729_b(0, 0, 0, 0, 4, 4);
        this.gui.func_73729_b(4, 4, 256 - this.currentWidth + 4, 256 - this.currentHeight + 4, this.currentWidth - 4, this.currentHeight - 4);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void drawBackground(int mouseX, int mouseY, final float gameTicks) {
        mouseX -= this.posX();
        mouseY -= this.posY;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.posX(), (float)this.posY, 0.0f);
        this.drawBackground();
        for (final ElementBase element : this.elements) {
            if (element.isVisible()) {
                element.drawBackground(mouseX, mouseY, gameTicks);
            }
        }
        GlStateManager.func_179121_F();
    }
    
    @Override
    public void drawForeground(int mouseX, int mouseY) {
        mouseX -= this.posX();
        mouseY -= this.posY;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.posX(), (float)this.posY, 0.0f);
        this.drawForeground();
        for (final ElementBase element : this.elements) {
            if (element.isVisible()) {
                element.drawForeground(mouseX, mouseY);
            }
        }
        GlStateManager.func_179121_F();
    }
    
    @Override
    public void update(int mouseX, int mouseY) {
        super.update(mouseX, mouseY);
        mouseX -= this.posX();
        mouseY -= this.posY;
        int i = this.elements.size();
        while (i-- > 0) {
            final ElementBase c = this.elements.get(i);
            if (c.isVisible() && c.isEnabled()) {
                c.update(mouseX, mouseY);
            }
        }
    }
    
    @Override
    public void update() {
        if (this.open && this.currentWidth < this.maxWidth) {
            this.currentWidth += TabBase.tabExpandSpeed;
        }
        else if (!this.open && this.currentWidth > this.minWidth) {
            this.currentWidth -= TabBase.tabExpandSpeed;
        }
        if (this.currentWidth > this.maxWidth) {
            this.currentWidth = this.maxWidth;
        }
        else if (this.currentWidth < this.minWidth) {
            this.currentWidth = this.minWidth;
        }
        if (this.open && this.currentHeight < this.maxHeight) {
            this.currentHeight += TabBase.tabExpandSpeed;
        }
        else if (!this.open && this.currentHeight > this.minHeight) {
            this.currentHeight -= TabBase.tabExpandSpeed;
        }
        if (this.currentHeight > this.maxHeight) {
            this.currentHeight = this.maxHeight;
        }
        else if (this.currentHeight < this.minHeight) {
            this.currentHeight = this.minHeight;
        }
        if (!this.fullyOpen && this.open && this.currentWidth == this.maxWidth && this.currentHeight == this.maxHeight) {
            this.setFullyOpen();
        }
    }
    
    protected void drawTabIcon(final TextureAtlasSprite iconName) {
        this.gui.drawIcon(iconName, this.sideOffset(), 3);
    }
    
    protected int posX() {
        if (this.side == 0) {
            return this.posX - this.currentWidth;
        }
        return this.posX;
    }
    
    protected int posXOffset() {
        return this.posX() + this.sideOffset();
    }
    
    protected int sideOffset() {
        return (this.side == 0) ? 4 : 2;
    }
    
    public boolean intersectsWith(final int mouseX, final int mouseY, int shiftX, int shiftY) {
        shiftX += this.offsetX;
        shiftY += this.offsetY;
        if (this.side == 0) {
            if (mouseX <= shiftX && mouseX >= shiftX - this.currentWidth && mouseY >= shiftY && mouseY <= shiftY + this.currentHeight) {
                return true;
            }
        }
        else if (mouseX >= shiftX && mouseX <= shiftX + this.currentWidth && mouseY >= shiftY && mouseY <= shiftY + this.currentHeight) {
            return true;
        }
        return false;
    }
    
    public boolean isFullyOpened() {
        return this.fullyOpen;
    }
    
    public void setCurrentShift(final int x, final int y) {
        this.updateElements();
        this.currentShiftX = x + this.offsetX;
        this.currentShiftY = y + this.offsetY;
    }
    
    public void setFullyOpen() {
        this.open = true;
        this.currentWidth = this.maxWidth;
        this.currentHeight = this.maxHeight;
        this.fullyOpen = true;
        this.updateElements();
    }
    
    public void toggleOpen() {
        if (this.open) {
            this.open = false;
            if (this.side == 0) {
                TabTracker.setOpenedLeftTab(null);
            }
            else {
                TabTracker.setOpenedRightTab(null);
            }
            this.fullyOpen = false;
        }
        else {
            this.open = true;
            if (this.side == 0) {
                TabTracker.setOpenedLeftTab(this.getClass());
            }
            else {
                TabTracker.setOpenedRightTab(this.getClass());
            }
        }
        this.updateElements();
    }
    
    public Rectangle4i getBounds() {
        if (this.isVisible()) {
            return new Rectangle4i(this.posX() + this.gui.getGuiLeft(), this.posY + this.gui.getGuiTop(), this.currentWidth, this.currentHeight);
        }
        return new Rectangle4i(this.posX() + this.gui.getGuiLeft(), this.posY + this.gui.getGuiTop(), 0, 0);
    }
    
    public ElementBase addElement(final ElementBase element) {
        this.elements.add(element);
        return element;
    }
    
    protected ElementBase getElementAtPosition(final int mX, final int mY) {
        int i = this.elements.size();
        while (i-- > 0) {
            final ElementBase element = this.elements.get(i);
            if (element.intersectsWith(mX, mY)) {
                return element;
            }
        }
        return null;
    }
    
    @Override
    public boolean onMouseWheel(int mouseX, int mouseY, final int movement) {
        final int wheelMovement = Mouse.getEventDWheel();
        mouseX -= this.posX();
        mouseY -= this.posY;
        if (wheelMovement != 0) {
            int i = this.elements.size();
            while (i-- > 0) {
                final ElementBase c = this.elements.get(i);
                if (c.isVisible() && c.isEnabled()) {
                    if (!c.intersectsWith(mouseX, mouseY)) {
                        continue;
                    }
                    if (c.onMouseWheel(mouseX, mouseY, wheelMovement)) {
                        return true;
                    }
                    continue;
                }
            }
        }
        return true;
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        for (int i = 0; i < this.elements.size(); ++i) {
            final ElementBase c = this.elements.get(i);
            if (c.isVisible() && c.isEnabled()) {
                if (c.intersectsWith(this.gui.getMouseX(), this.gui.getMouseY())) {
                    c.addTooltip(list);
                }
            }
        }
    }
    
    @Override
    public boolean onKeyTyped(final char characterTyped, final int keyPressed) {
        int i = this.elements.size();
        while (i-- > 0) {
            final ElementBase c = this.elements.get(i);
            if (c.isVisible()) {
                if (!c.isEnabled()) {
                    continue;
                }
                if (c.onKeyTyped(characterTyped, keyPressed)) {
                    return true;
                }
                continue;
            }
        }
        return super.onKeyTyped(characterTyped, keyPressed);
    }
    
    @Override
    public boolean onMousePressed(int mouseX, int mouseY, final int mouseButton) throws IOException {
        mouseX -= this.posX();
        mouseY -= this.posY;
        boolean shouldStayOpen = false;
        for (int i = 0; i < this.elements.size(); ++i) {
            final ElementBase c = this.elements.get(i);
            if (c.isVisible() && c.isEnabled()) {
                if (c.intersectsWith(mouseX, mouseY)) {
                    shouldStayOpen = true;
                    if (c.onMousePressed(mouseX, mouseY, mouseButton)) {
                        return true;
                    }
                }
            }
        }
        return shouldStayOpen;
    }
    
    @Override
    public void onMouseReleased(int mouseX, int mouseY) {
        mouseX -= this.posX();
        mouseY -= this.posY;
        int i = this.elements.size();
        while (i-- > 0) {
            final ElementBase c = this.elements.get(i);
            if (c.isVisible()) {
                if (!c.isEnabled()) {
                    continue;
                }
                c.onMouseReleased(mouseX, mouseY);
            }
        }
    }
    
    protected void updateElements() {
        for (final ElementBase element : this.elements) {
            element.setVisible(this.isFullyOpened());
        }
    }
    
    static {
        DEFAULT_TEXTURE_LEFT = new ResourceLocation("cofh:textures/gui/elements/tab_left.png");
        DEFAULT_TEXTURE_RIGHT = new ResourceLocation("cofh:textures/gui/elements/tab_right.png");
        TabBase.tabExpandSpeed = 8;
    }
}
