// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.renderer.GlStateManager;
import java.util.Optional;
import org.lwjgl.util.Rectangle;

public class GuiViewScrollbar extends GuiComp
{
    private final ViewLayout layout;
    private final Type type;
    private final Rectangle caretRect;
    private Icon background;
    private Icon caret;
    private int offset;
    private Optional<Integer> dragOffset;
    
    public GuiViewScrollbar(final ViewLayout layout) {
        this(layout, Type.VERTICAL);
    }
    
    public GuiViewScrollbar(final ViewLayout layout, final Type type) {
        this.caretRect = new Rectangle();
        this.offset = 0;
        this.dragOffset = Optional.empty();
        this.layout = layout;
        this.type = type;
    }
    
    public ViewLayout getLayout() {
        return this.layout;
    }
    
    public Type getType() {
        return this.type;
    }
    
    public Icon getBackground() {
        return this.background;
    }
    
    public void setBackground(final Icon background) {
        this.background = background;
    }
    
    public Icon getCaret() {
        return this.caret;
    }
    
    public void setCaret(final Icon caret) {
        this.caret = caret;
    }
    
    public int getLength() {
        return this.layout.getLength();
    }
    
    public int getView() {
        return this.layout.getView();
    }
    
    public int getOffset() {
        return this.offset;
    }
    
    public boolean isFocused() {
        return this.dragOffset.isPresent();
    }
    
    public boolean setOffset(int offset) {
        offset = Math.max(0, Math.min(offset, this.getLength() - this.getView()));
        if (this.offset != offset) {
            this.offset = offset;
            this.layout.updateView();
            this.updateCaretRect();
            return true;
        }
        return false;
    }
    
    public void init() {
        this.dragOffset = Optional.empty();
        this.layout.updateView();
        this.updateCaretRect();
    }
    
    private void updateCaretRect() {
        final float nodeSize = this.getNodeSize();
        final int scrollSize = Math.round(nodeSize * this.getView());
        if (this.type == Type.VERTICAL) {
            this.caretRect.setLocation(0, Math.round(nodeSize * this.offset));
            this.caretRect.setSize(this.getRect().getWidth(), Math.min(scrollSize, this.getRect().getHeight() - Math.round(nodeSize * this.offset)));
        }
        else {
            this.caretRect.setLocation(Math.round(nodeSize * this.offset), 0);
            this.caretRect.setSize(Math.min(scrollSize, this.getRect().getWidth() - Math.round(nodeSize * this.offset)), this.getRect().getHeight());
        }
    }
    
    private float getNodeSize() {
        return this.getSize() * (1.0f / this.getLength());
    }
    
    private int getSize() {
        return (this.type == Type.VERTICAL) ? this.getRect().getHeight() : this.getRect().getWidth();
    }
    
    public void draw(final int mouseX, final int mouseY, final float tickLength) {
        if (this.isFocused()) {
            this.updateCaretState(mouseX - this.getRect().getX(), mouseY - this.getRect().getY());
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.getRect().getX(), (float)this.getRect().getY(), 0.0f);
        this.drawBackground(mouseX, mouseY, tickLength);
        this.drawCaret(mouseX, mouseY, tickLength);
        GlStateManager.func_179121_F();
    }
    
    protected void drawBackground(final int mouseX, final int mouseY, final float tickLength) {
        if (this.background != null) {
            this.background.draw(0, 0, this.getRect().getWidth(), this.getRect().getHeight());
        }
    }
    
    protected void drawCaret(final int mouseX, final int mouseY, final float tickLength) {
        if (this.caret != null) {
            this.caret.draw(this.caretRect.getX(), this.caretRect.getY(), this.caretRect.getWidth(), this.caretRect.getHeight());
        }
    }
    
    private void updateCaretState(final int mouseX, final int mouseY) {
        this.setOffset(Math.max(0, Math.round((((this.type == Type.VERTICAL) ? mouseY : mouseX) - this.dragOffset.get()) / this.getNodeSize())));
    }
    
    public boolean handleMouseClicked(int mouseX, int mouseY, final int button) {
        if (!this.isFocused()) {
            if (button == 0 && this.getRect().contains(mouseX, mouseY)) {
                mouseX -= this.getRect().getX();
                mouseY -= this.getRect().getY();
                if (this.caretRect.contains(mouseX, mouseY)) {
                    this.dragOffset = Optional.of((this.type == Type.VERTICAL) ? (mouseY - this.caretRect.getY()) : (mouseX - this.caretRect.getX()));
                }
                else {
                    this.dragOffset = Optional.of(Math.round(this.getNodeSize() * this.offset) / 2);
                }
                this.updateCaretState(mouseX, mouseY);
            }
            return true;
        }
        return false;
    }
    
    public boolean handleMouseReleased(final int mouseX, final int mouseY, final int button) {
        if (this.isFocused()) {
            this.updateCaretState(mouseX - this.getRect().getX(), mouseY - this.getRect().getY());
            this.dragOffset = Optional.empty();
        }
        return false;
    }
    
    public enum Type
    {
        VERTICAL, 
        HORIZONTAL;
    }
    
    public interface ViewLayout
    {
        int getLength();
        
        int getView();
        
        void updateView();
    }
}
