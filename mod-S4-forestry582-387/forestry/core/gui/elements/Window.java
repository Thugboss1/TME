// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import java.util.ListIterator;
import java.util.List;
import forestry.api.gui.IElementGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ArrayDeque;
import java.util.Deque;
import org.lwjgl.input.Mouse;
import java.util.Iterator;
import forestry.api.gui.events.GuiElementEvent;
import forestry.api.gui.events.GuiEventDestination;
import forestry.api.gui.events.GuiEvent;
import forestry.api.gui.events.ElementEvent;
import forestry.api.gui.IGuiElement;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.gui.IWindowElement;
import forestry.core.gui.elements.layouts.ElementGroup;
import forestry.core.gui.IGuiSizable;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class Window<G extends GuiScreen & IGuiSizable> extends ElementGroup implements IWindowElement
{
    protected final G gui;
    @Nullable
    private Minecraft mc;
    protected int mouseX;
    protected int mouseY;
    @Nullable
    private IGuiElement mousedOverElement;
    @Nullable
    private IGuiElement draggedElement;
    @Nullable
    private IGuiElement focusedElement;
    
    public Window(final int width, final int height, final G gui) {
        super(0, 0, width, height);
        this.mc = null;
        this.mouseX = -1;
        this.mouseY = -1;
        this.gui = gui;
        this.addEventHandler(ElementEvent.Deletion.class, deletion -> {
            final IGuiElement element = deletion.getOrigin();
            if (this.isMouseOver(element)) {
                this.setMousedOverElement(null);
            }
            if (this.isDragged(element)) {
                this.setDraggedElement(null);
            }
            if (this.isFocused(element)) {
                this.setFocusedElement(null);
            }
            return;
        });
        this.addEventHandler(GuiEvent.DownEvent.class, event -> {
            this.setDraggedElement(this.mousedOverElement, event.getButton());
            this.setFocusedElement(this.mousedOverElement);
            return;
        });
        this.addEventHandler(GuiEvent.UpEvent.class, event -> this.setDraggedElement(null));
    }
    
    @Override
    public IWindowElement getWindow() {
        return this;
    }
    
    @Override
    public IGuiElement setParent(@Nullable final IGuiElement parent) {
        return this;
    }
    
    public void init(final int guiLeft, final int guiTop) {
        this.setLocation(guiLeft, guiTop);
    }
    
    @Nullable
    @Override
    public IGuiElement getDraggedElement() {
        return this.draggedElement;
    }
    
    public void setDraggedElement(@Nullable final IGuiElement widget) {
        this.setDraggedElement(widget, -1);
    }
    
    public void setDraggedElement(@Nullable final IGuiElement widget, final int button) {
        if (this.draggedElement == widget) {
            return;
        }
        if (this.draggedElement != null) {
            this.postEvent(new ElementEvent.EndDrag(this.draggedElement), GuiEventDestination.ALL);
        }
        this.draggedElement = widget;
        if (this.draggedElement != null) {
            this.postEvent(new ElementEvent.StartDrag(this.draggedElement, button), GuiEventDestination.ALL);
        }
    }
    
    @Nullable
    @Override
    public IGuiElement getMousedOverElement() {
        return this.mousedOverElement;
    }
    
    public void setMousedOverElement(@Nullable final IGuiElement widget) {
        if (this.mousedOverElement == widget) {
            return;
        }
        if (this.mousedOverElement != null) {
            this.postEvent(new ElementEvent.EndMouseOver(this.mousedOverElement), GuiEventDestination.ALL);
        }
        this.mousedOverElement = widget;
        if (this.mousedOverElement != null) {
            this.postEvent(new ElementEvent.StartMouseOver(this.mousedOverElement), GuiEventDestination.ALL);
        }
    }
    
    @Nullable
    @Override
    public IGuiElement getFocusedElement() {
        return this.focusedElement;
    }
    
    public void setFocusedElement(@Nullable final IGuiElement widget) {
        IGuiElement newElement = widget;
        if (this.focusedElement == newElement) {
            return;
        }
        if (newElement != null && !newElement.canFocus()) {
            newElement = null;
        }
        if (this.focusedElement != null) {
            this.postEvent(new ElementEvent.LoseFocus(this.focusedElement), GuiEventDestination.ALL);
        }
        this.focusedElement = newElement;
        if (this.focusedElement != null) {
            this.postEvent(new ElementEvent.GainFocus(this.focusedElement), GuiEventDestination.ALL);
        }
    }
    
    @Override
    public boolean isMouseOver(final IGuiElement element) {
        return this.getMousedOverElement() == element;
    }
    
    @Override
    public boolean isDragged(final IGuiElement element) {
        return this.getDraggedElement() == element;
    }
    
    @Override
    public boolean isFocused(final IGuiElement element) {
        return this.getFocusedElement() == element;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void updateClient() {
        if (!this.isVisible()) {
            return;
        }
        this.updateWindow();
        this.onUpdateClient();
        for (final IGuiElement widget : this.getElements()) {
            widget.updateClient();
        }
    }
    
    protected void updateWindow() {
        this.setMousedOverElement(this.calculateMousedOverElement());
        if (this.getFocusedElement() != null && (!this.getFocusedElement().isVisible() || !this.getFocusedElement().isEnabled())) {
            this.setFocusedElement(null);
        }
        if (!Mouse.isButtonDown(0) && this.draggedElement != null) {
            this.setDraggedElement(null);
        }
    }
    
    @Nullable
    private IGuiElement calculateMousedOverElement() {
        final Deque<IGuiElement> queue = this.calculateMousedOverElements();
        while (!queue.isEmpty()) {
            final IGuiElement element = queue.removeFirst();
            if (element.isEnabled() && element.isVisible() && element.canMouseOver()) {
                return element;
            }
        }
        return null;
    }
    
    private Deque<IGuiElement> calculateMousedOverElements() {
        final Deque<IGuiElement> list = new ArrayDeque<IGuiElement>();
        for (final IGuiElement element : this.getQueuedElements(this)) {
            if (element.isMouseOver()) {
                list.addLast(element);
            }
        }
        return list;
    }
    
    private Collection<IGuiElement> getQueuedElements(final IGuiElement element) {
        final List<IGuiElement> widgets = new ArrayList<IGuiElement>();
        if (element instanceof IElementGroup) {
            final IElementGroup group = (IElementGroup)element;
            boolean addChildren = true;
            if (element.isCropped()) {
                final int mouseX = this.getRelativeMouseX(element);
                final int mouseY = this.getRelativeMouseY(element);
                final IGuiElement cropRelative = (element.getCropElement() != null) ? element.getCropElement() : this;
                final int posX = cropRelative.getAbsoluteX() - element.getAbsoluteX();
                final int posY = cropRelative.getAbsoluteY() - element.getAbsoluteY();
                addChildren = (mouseX >= posX && mouseY >= posY && mouseX <= posX + element.getCropWidth() && mouseY <= posY + element.getCropWidth());
            }
            if (addChildren) {
                final ListIterator<IGuiElement> iterator = group.getElements().listIterator(group.getElements().size());
                while (iterator.hasPrevious()) {
                    final IGuiElement child = iterator.previous();
                    widgets.addAll(this.getQueuedElements(child));
                }
            }
        }
        widgets.add(element);
        return widgets;
    }
    
    public void drawTooltip(final int mouseX, final int mouseY) {
        final List<String> lines = this.getTooltip(mouseX, mouseY);
        if (!lines.isEmpty()) {
            GlStateManager.func_179094_E();
            final ScaledResolution scaledresolution = new ScaledResolution(this.getMinecraft());
            GuiUtils.drawHoveringText((List)lines, mouseX - this.getX(), mouseY - this.getY(), scaledresolution.func_78326_a(), scaledresolution.func_78328_b(), -1, this.getFontRenderer());
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    public List<String> getTooltip(final int mouseX, final int mouseY) {
        final List<String> tooltip = new ArrayList<String>();
        final Deque<IGuiElement> queue = this.calculateMousedOverElements();
        while (!queue.isEmpty()) {
            final IGuiElement element = queue.removeFirst();
            if (element.isEnabled() && element.isVisible() && element.hasTooltip()) {
                tooltip.addAll(element.getTooltip(this.getRelativeMouseX(element), this.getRelativeMouseY(element)));
            }
        }
        return tooltip;
    }
    
    public void setMousePosition(final int mouseX, final int mouseY) {
        final float dx = mouseX - (float)this.mouseX;
        final float dy = mouseY - (float)this.mouseY;
        if (dx != 0.0f || dy != 0.0f) {
            if (this.draggedElement != null) {
                this.postEvent(new GuiEvent.DragEvent(this.draggedElement, dx, dy), GuiEventDestination.ALL);
            }
            else {
                this.postEvent(new GuiEvent.MoveEvent(this, dx, dy), GuiEventDestination.ALL);
            }
        }
        if (mouseX != this.mouseX || mouseY != this.mouseY) {
            this.mouseX = mouseX;
            this.mouseY = mouseY;
            this.setMousedOverElement(this.calculateMousedOverElement());
        }
    }
    
    @Override
    public int getMouseX() {
        return this.mouseX;
    }
    
    @Override
    public int getMouseY() {
        return this.mouseY;
    }
    
    @Override
    public int getRelativeMouseX(@Nullable final IGuiElement element) {
        if (element == null) {
            return this.mouseX;
        }
        return this.mouseX - element.getAbsoluteX();
    }
    
    @Override
    public int getRelativeMouseY(@Nullable final IGuiElement element) {
        if (element == null) {
            return this.mouseY;
        }
        return this.mouseY - element.getAbsoluteY();
    }
    
    @Override
    public int getScreenWidth() {
        return this.gui.field_146294_l;
    }
    
    @Override
    public int getScreenHeight() {
        return this.gui.field_146295_m;
    }
    
    @Override
    public int getGuiLeft() {
        return this.gui.getGuiLeft();
    }
    
    @Override
    public int getGuiTop() {
        return this.gui.getGuiTop();
    }
    
    @Override
    public G getGui() {
        return this.gui;
    }
    
    @Override
    public int getGuiHeight() {
        return this.gui.getSizeX();
    }
    
    @Override
    public int getGuiWidth() {
        return this.gui.getSizeY();
    }
    
    protected Minecraft getMinecraft() {
        if (this.mc == null) {
            this.mc = Minecraft.func_71410_x();
        }
        return this.mc;
    }
    
    @Override
    public TextureManager getTextureManager() {
        return this.getMinecraft().func_110434_K();
    }
    
    @Override
    public FontRenderer getFontRenderer() {
        return this.getMinecraft().field_71466_p;
    }
}
