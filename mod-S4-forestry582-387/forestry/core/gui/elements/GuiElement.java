// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import com.google.common.base.MoreObjects;
import java.util.Iterator;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import forestry.api.gui.IWindowElement;
import forestry.api.gui.events.GuiEventDestination;
import forestry.api.gui.events.ElementEvent;
import java.util.ArrayList;
import forestry.api.gui.GuiElementAlignment;
import javax.annotation.Nullable;
import forestry.api.gui.events.GuiElementEvent;
import java.util.function.Consumer;
import java.util.Collection;
import forestry.api.gui.ITooltipSupplier;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.gui.IGuiElement;
import net.minecraft.client.gui.Gui;

@SideOnly(Side.CLIENT)
public class GuiElement extends Gui implements IGuiElement
{
    private final List<ITooltipSupplier> tooltipSuppliers;
    private final Collection<Consumer<? extends GuiElementEvent>> eventHandlers;
    protected int xPos;
    protected int yPos;
    protected int xOffset;
    protected int yOffset;
    protected int width;
    protected int height;
    protected int cropX;
    protected int cropY;
    protected int cropWidth;
    protected int cropHeight;
    @Nullable
    protected IGuiElement cropElement;
    private GuiElementAlignment align;
    protected boolean visible;
    @Nullable
    protected IGuiElement parent;
    
    public GuiElement(final int width, final int height) {
        this(0, 0, width, height);
    }
    
    public GuiElement(final int xPos, final int yPos, final int width, final int height) {
        this.tooltipSuppliers = new ArrayList<ITooltipSupplier>();
        this.eventHandlers = new ArrayList<Consumer<? extends GuiElementEvent>>();
        this.cropWidth = -1;
        this.cropHeight = -1;
        this.cropElement = null;
        this.align = GuiElementAlignment.TOP_LEFT;
        this.visible = true;
        this.xPos = xPos;
        this.yPos = yPos;
        this.width = width;
        this.height = height;
    }
    
    public void onCreation() {
    }
    
    public void onDeletion() {
        final IWindowElement window = this.getWindow();
        window.postEvent(new ElementEvent.Deletion(this), GuiEventDestination.ALL);
    }
    
    public final int getX() {
        int x = 0;
        final int parentWidth = (this.parent != null) ? this.parent.getWidth() : -1;
        final int w = this.getWidth();
        if (parentWidth >= 0 && parentWidth > w) {
            x = (int)((parentWidth - w) * this.align.getXOffset());
        }
        return this.xPos + x + this.xOffset;
    }
    
    public final int getY() {
        int y = 0;
        final int parentHeight = (this.parent != null) ? this.parent.getHeight() : -1;
        final int h = this.getHeight();
        if (parentHeight >= 0 && parentHeight > h) {
            y = (int)((parentHeight - h) * this.align.getYOffset());
        }
        return this.yPos + y + this.yOffset;
    }
    
    public final int getAbsoluteX() {
        return (this.parent == null) ? this.getX() : (this.getX() + this.parent.getAbsoluteX());
    }
    
    public final int getAbsoluteY() {
        return (this.parent == null) ? this.getY() : (this.getY() + this.parent.getAbsoluteY());
    }
    
    public final void draw(final int mouseX, final int mouseY) {
        if (!this.isVisible()) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.getX(), (float)this.getY(), 0.0f);
        if (this.isCropped()) {
            GL11.glEnable(3089);
            final Minecraft mc = Minecraft.func_71410_x();
            final ScaledResolution res = new ScaledResolution(mc);
            final double scaleWidth = mc.field_71443_c / res.func_78327_c();
            final double scaleHeight = mc.field_71440_d / res.func_78324_d();
            final IGuiElement cropRelative = (this.cropElement != null) ? this.cropElement : this;
            final int posX = cropRelative.getAbsoluteX();
            final int posY = cropRelative.getAbsoluteY();
            GL11.glScissor((int)((posX + this.cropX) * scaleWidth), (int)(mc.field_71440_d - (posY + this.cropY + this.cropHeight) * scaleHeight), (int)(this.cropWidth * scaleWidth), (int)(this.cropHeight * scaleHeight));
        }
        this.drawElement(mouseX, mouseY);
        if (this.isCropped()) {
            GL11.glDisable(3089);
        }
        GlStateManager.func_179121_F();
    }
    
    public void drawElement(final int mouseX, final int mouseY) {
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public void setHeight(final int height) {
        this.setSize(this.width, height);
    }
    
    public void setWidth(final int width) {
        this.setSize(width, this.height);
    }
    
    public IGuiElement setSize(final int width, final int height) {
        this.width = width;
        this.height = height;
        return this;
    }
    
    public IGuiElement setOffset(final int xOffset, final int yOffset) {
        this.xOffset = xOffset;
        this.yOffset = yOffset;
        return this;
    }
    
    public void setXPosition(final int xPos) {
        this.setLocation(xPos, this.yPos);
    }
    
    public void setYPosition(final int yPos) {
        this.setLocation(this.xPos, yPos);
    }
    
    public IGuiElement setLocation(final int xPos, final int yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
        return this;
    }
    
    public IGuiElement setBounds(final int xPos, final int yPos, final int width, final int height) {
        this.setLocation(xPos, yPos);
        this.setSize(width, height);
        return this;
    }
    
    public IGuiElement setAlign(final GuiElementAlignment align) {
        this.align = align;
        return this;
    }
    
    public GuiElementAlignment getAlign() {
        return this.align;
    }
    
    public void setCroppedZone(@Nullable final IGuiElement cropElement, final int cropX, final int cropY, final int cropWidth, final int cropHeight) {
        this.cropElement = cropElement;
        this.cropX = cropX;
        this.cropY = cropY;
        this.cropWidth = cropWidth;
        this.cropHeight = cropHeight;
    }
    
    @Nullable
    public IGuiElement getCropElement() {
        return this.cropElement;
    }
    
    public int getCropX() {
        return this.cropX;
    }
    
    public int getCropY() {
        return this.cropY;
    }
    
    public int getCropWidth() {
        return this.cropWidth;
    }
    
    public int getCropHeight() {
        return this.cropHeight;
    }
    
    public boolean isCropped() {
        return this.cropElement != null && this.cropWidth >= 0 && this.cropHeight >= 0;
    }
    
    public IWindowElement getWindow() {
        if (this.parent == null) {
            throw new IllegalStateException("Tried to access the window element of an element that doesn't had one.");
        }
        return this.parent.getWindow();
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return this.isVisible() && mouseX >= 0 && mouseX < this.getWidth() && mouseY >= 0 && mouseY < this.getHeight();
    }
    
    public final boolean isMouseOver() {
        final IWindowElement window = this.getWindow();
        final int mouseX = window.getRelativeMouseX(this);
        final int mouseY = window.getRelativeMouseY(this);
        if (!this.isCropped()) {
            return this.isMouseOver(mouseX, mouseY);
        }
        final IGuiElement cropRelative = (this.cropElement != null) ? this.cropElement : this;
        final int posX = cropRelative.getAbsoluteX() - this.getAbsoluteX();
        final int posY = cropRelative.getAbsoluteY() - this.getAbsoluteY();
        final boolean inCrop = mouseX >= posX && mouseY >= posY && mouseX <= posX + this.cropWidth && mouseY <= posY + this.cropHeight;
        return inCrop && this.isMouseOver(mouseX, mouseY);
    }
    
    @SideOnly(Side.CLIENT)
    protected void onUpdateClient() {
    }
    
    @SideOnly(Side.CLIENT)
    public void updateClient() {
        if (!this.isVisible()) {
            return;
        }
        this.onUpdateClient();
    }
    
    public boolean isVisible() {
        return this.visible && (this.parent == null || this.parent.isVisible());
    }
    
    public void show() {
        this.visible = true;
    }
    
    public void hide() {
        this.visible = false;
    }
    
    public boolean isEnabled() {
        return this.parent == null || this.parent.isEnabled();
    }
    
    @Nullable
    public IGuiElement getParent() {
        return this.parent;
    }
    
    public IGuiElement setParent(@Nullable final IGuiElement parent) {
        this.parent = parent;
        return this;
    }
    
    public List<String> getTooltip(final int mouseX, final int mouseY) {
        final List<String> lines = new ArrayList<String>();
        this.tooltipSuppliers.stream().filter(ITooltipSupplier::hasTooltip).forEach(supplier -> supplier.addTooltip(lines, this, mouseX, mouseY));
        return lines;
    }
    
    public IGuiElement addTooltip(final String line) {
        this.addTooltip((tooltipLines, element, mouseX, mouseY) -> tooltipLines.add(line));
        return this;
    }
    
    public IGuiElement addTooltip(final Collection<String> lines) {
        this.addTooltip((tooltipLines, element, mouseX, mouseY) -> tooltipLines.addAll(lines));
        return this;
    }
    
    public IGuiElement addTooltip(final ITooltipSupplier supplier) {
        this.tooltipSuppliers.add(supplier);
        return this;
    }
    
    public boolean hasTooltip() {
        return !this.tooltipSuppliers.isEmpty();
    }
    
    public void clearTooltip() {
        this.tooltipSuppliers.clear();
    }
    
    public List<String> getTooltip() {
        final int mouseX = this.getWindow().getRelativeMouseX(this);
        final int mouseY = this.getWindow().getRelativeMouseY(this);
        final List<String> lines = new ArrayList<String>();
        this.tooltipSuppliers.stream().filter(ITooltipSupplier::hasTooltip).forEach(supplier -> supplier.addTooltip(lines, this, mouseX, mouseY));
        return lines;
    }
    
    public <E extends GuiElementEvent> void addEventHandler(final Consumer<E> eventHandler) {
        this.eventHandlers.add(eventHandler);
    }
    
    public void receiveEvent(final GuiElementEvent event) {
        for (final Consumer<? extends GuiElementEvent> eventHandler : this.eventHandlers) {
            eventHandler.accept((GuiElementEvent)event);
        }
    }
    
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("x", this.getX()).add("y", this.getY()).add("w", this.width).add("h", this.height).add("a", (Object)this.align).add("v", this.isVisible()).add("xO", this.xOffset).add("yO", this.yOffset).toString();
    }
}
