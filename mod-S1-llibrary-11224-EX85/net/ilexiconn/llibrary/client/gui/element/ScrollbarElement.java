// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.ilexiconn.llibrary.LLibrary;
import java.util.function.Supplier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ScrollbarElement<T extends IElementGUI> extends Element<T>
{
    private int maxScroll;
    private float scrollPerEntry;
    private Supplier<Integer> entryCount;
    private float entryHeight;
    private Supplier<Float> offsetX;
    private Supplier<Float> offsetY;
    private Supplier<Float> displayHeight;
    private float scroll;
    private float scrollYOffset;
    private boolean scrolling;
    private float scrollVelocity;
    
    public ScrollbarElement(final Element<T> parent, final Supplier<Float> posX, final Supplier<Float> posY, final Supplier<Float> displayHeight, final int entryHeight, final Supplier<Integer> entryCount) {
        super(parent.gui, posX.get(), posY.get(), 4, 0);
        this.withParent(parent);
        this.offsetX = posX;
        this.offsetY = posY;
        this.entryHeight = (float)entryHeight;
        this.entryCount = entryCount;
        this.displayHeight = displayHeight;
    }
    
    @Override
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
        if (this.maxScroll > 0) {
            this.drawRectangle(this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight() - 3, this.scrolling ? LLibrary.CONFIG.getAccentColor() : LLibrary.CONFIG.getSecondaryColor());
        }
        this.scroll -= this.scrollVelocity;
        this.scrollVelocity *= 0.6f;
        if (this.scroll > this.maxScroll / this.scrollPerEntry) {
            this.scroll = (float)(int)(this.maxScroll / this.scrollPerEntry);
        }
        else if (this.scroll < 0.0f) {
            this.scroll = 0.0f;
        }
    }
    
    @Override
    public boolean mouseClicked(final float mouseX, final float mouseY, final int button) {
        if (this.maxScroll > 0 && button == 0 && this.isSelected(mouseX, mouseY)) {
            this.scrolling = true;
            this.scrollYOffset = (float)(int)(mouseY - this.getPosY());
            return true;
        }
        return false;
    }
    
    @Override
    public boolean mouseDragged(final float mouseX, final float mouseY, final int button, final long timeSinceClick) {
        if (this.scrolling) {
            this.scroll = (float)(int)Math.max(0.0f, Math.min(this.maxScroll / this.scrollPerEntry, mouseY - this.scrollYOffset - (this.offsetY.get() + this.getParent().getPosY())));
        }
        return this.scrolling;
    }
    
    @Override
    public boolean mouseReleased(final float mouseX, final float mouseY, final int button) {
        return this.scrolling = false;
    }
    
    @Override
    public void update() {
        this.setPosX(this.offsetX.get());
        this.setPosY(this.offsetY.get() + this.scroll);
        final float parentHeight = (float)this.getParent().getHeight();
        final int maxDisplayEntries = (int)(parentHeight / this.entryHeight);
        final int entryCount = this.entryCount.get();
        this.maxScroll = Math.max(0, entryCount - maxDisplayEntries);
        this.scrollPerEntry = entryCount / parentHeight;
        this.setHeight((int)(parentHeight / (entryCount / (float)maxDisplayEntries)));
    }
    
    public float getScrollOffset() {
        return this.scroll * (this.entryCount.get() / this.displayHeight.get()) * this.entryHeight;
    }
    
    public boolean isScrolling() {
        return this.scrolling;
    }
    
    public int getMaxScroll() {
        return this.maxScroll;
    }
    
    public float getScrollVelocity() {
        return this.scrollVelocity;
    }
    
    public void setScrollVelocity(final float scrollVelocity) {
        this.scrollVelocity = scrollVelocity;
    }
}
