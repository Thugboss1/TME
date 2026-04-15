// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.awt.Rectangle;
import java.util.Collections;
import java.util.Collection;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.utils.DataUtils;
import java.io.IOException;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventListener;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventDispatcher;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.BCFontRenderer;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.Supplier;
import java.util.List;
import net.minecraft.client.Minecraft;
import java.util.LinkedList;

public class GuiElementManager
{
    protected LinkedList<MGuiElementBase> elements;
    protected LinkedList<MGuiElementBase> actionList;
    private boolean requiresReSort;
    private boolean initialized;
    private IModularGui parentGui;
    private Minecraft mc;
    private int width;
    private int height;
    private List<MGuiElementBase> toRemove;
    private Supplier<List<MGuiElementBase>> jeiExclusions;
    private static Comparator<MGuiElementBase> renderSorter;
    private static Comparator<MGuiElementBase> actionSorter;
    
    public GuiElementManager(final IModularGui parentGui) {
        this.elements = new LinkedList<MGuiElementBase>();
        this.actionList = new LinkedList<MGuiElementBase>();
        this.requiresReSort = false;
        this.initialized = false;
        this.toRemove = new ArrayList<MGuiElementBase>();
        this.jeiExclusions = null;
        this.parentGui = parentGui;
    }
    
    public void onGuiInit(final Minecraft mc, final int width, final int height) {
        this.setWorldAndResolution(mc, width, height);
        if (!this.initialized) {
            this.parentGui.addElements(this);
            this.initialized = true;
        }
    }
    
    public void reinitialize(final Minecraft mc, final int width, final int height) {
        this.elements.clear();
        this.actionList.clear();
        this.toRemove.clear();
        this.initialized = false;
        this.onGuiInit(mc, width, height);
    }
    
    public void reloadElements() {
        for (final MGuiElementBase element : this.elements) {
            element.reloadElement();
        }
    }
    
    public boolean isInitialized() {
        return this.initialized;
    }
    
    public MGuiElementBase add(final MGuiElementBase element, final int displayZLevel) {
        if (displayZLevel >= 950) {
            LogHelperBC.error((Object)("ModularGui Display Level Out Of Bounds! Can not be greater than 950 " + displayZLevel));
        }
        element.applyGeneralElementData(this.parentGui, this.mc, this.width, this.height, BCFontRenderer.convert(this.mc.field_71466_p));
        element.displayZLevel = displayZLevel;
        this.elements.add(element);
        if (!element.isElementInitialized()) {
            element.addChildElements();
        }
        this.requiresReSort = true;
        if (element instanceof IGuiEventDispatcher && ((IGuiEventDispatcher)element).getListener() == null && this.parentGui instanceof IGuiEventListener) {
            ((IGuiEventDispatcher)element).setListener((IGuiEventListener)this.parentGui);
        }
        element.reloadElement();
        return element;
    }
    
    public MGuiElementBase add(final MGuiElementBase element) {
        return this.add(element, 0);
    }
    
    public void remove(final MGuiElementBase element) {
        if (this.elements.contains(element)) {
            this.toRemove.add(element);
            this.requiresReSort = true;
        }
    }
    
    public void removeByID(final String id) {
        for (final MGuiElementBase element : this.elements) {
            if (element.id != null && element.id.equals(id)) {
                this.toRemove.add(element);
                this.requiresReSort = true;
            }
        }
    }
    
    public void removeByGroup(final String group) {
        for (final MGuiElementBase element : this.elements) {
            if (element.isInGroup(group)) {
                this.toRemove.add(element);
                this.requiresReSort = true;
            }
        }
    }
    
    public void setIDEnabled(final String id, final boolean enabled) {
        for (final MGuiElementBase element : this.elements) {
            if (element.id != null && element.id.equals(id)) {
                element.setEnabled(enabled);
            }
        }
    }
    
    public void setGroupEnabled(final String group, final boolean enabled) {
        for (final MGuiElementBase element : this.elements) {
            if (element.isInGroup(group)) {
                element.setEnabled(enabled);
            }
        }
    }
    
    public List<MGuiElementBase> getElements() {
        return this.elements;
    }
    
    public void clear() {
        this.elements.clear();
        this.requiresReSort = true;
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        int clickedDisplay = -100;
        for (final MGuiElementBase element : this.actionList) {
            if (element.isEnabled() && clickedDisplay > -100 && element.displayZLevel < clickedDisplay) {
                return true;
            }
            if (element.isEnabled() && element.isMouseOver(mouseX, mouseY)) {
                clickedDisplay = element.displayZLevel;
            }
            if (element.isEnabled() && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
        for (final MGuiElementBase element : this.actionList) {
            if (element.isEnabled() && element.mouseReleased(mouseX, mouseY, state)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        for (final MGuiElementBase element : this.actionList) {
            if (element.isEnabled() && element.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean keyTyped(final char typedChar, final int keyCode) throws IOException {
        for (final MGuiElementBase element : this.actionList) {
            if (element.isEnabled() && element.keyTyped(typedChar, keyCode)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean handleMouseInput() throws IOException {
        for (final MGuiElementBase element : this.actionList) {
            if (element.isEnabled() && element.handleMouseInput()) {
                return true;
            }
        }
        return false;
    }
    
    public List<MGuiElementBase> getElementsAtPosition(final int posX, final int posY) {
        final List<MGuiElementBase> list = new LinkedList<MGuiElementBase>();
        for (final MGuiElementBase element : this.elements) {
            element.getElementsAtPosition(posX, posY, list);
        }
        return list;
    }
    
    public <C extends MGuiElementBase> List<C> getElementsAtPosition(final int posX, final int posY, final Class<C> clazz) {
        final List<MGuiElementBase> list = this.getElementsAtPosition(posX, posY);
        final List<C> matches = new LinkedList<C>();
        DataUtils.forEachMatch(list, element -> clazz.isAssignableFrom(element.getClass()), element -> matches.add(clazz.cast(element)));
        return matches;
    }
    
    public void renderElements(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (final MGuiElementBase element : this.elements) {
            if (element.isEnabled()) {
                this.parentGui.setZLevel(element.displayZLevel);
                element.preDraw(mc, mouseX, mouseY, partialTicks);
                element.renderElement(mc, mouseX, mouseY, partialTicks);
                element.postDraw(mc, mouseX, mouseY, partialTicks);
            }
        }
    }
    
    public boolean renderOverlayLayer(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        int renderDisplay = -100;
        for (final MGuiElementBase element : this.actionList) {
            if (element.isEnabled() && renderDisplay > -100 && element.displayZLevel < renderDisplay) {
                return true;
            }
            if (element.isEnabled() && element.isMouseOver(mouseX, mouseY)) {
                renderDisplay = element.displayZLevel;
            }
            if (element.isEnabled() && element.renderOverlayLayer(mc, mouseX, mouseY, partialTicks)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isAreaUnderElement(final int posX, final int posY, final int xSize, final int ySize, final int zLevel) {
        for (final MGuiElementBase element : this.elements) {
            if (element.isEnabled() && element.displayZLevel >= zLevel && element.getRect().intersects(posX, posY, xSize, ySize)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isPointUnderElement(final int posX, final int posY, final int zLevel) {
        for (final MGuiElementBase element : this.elements) {
            if (element.isEnabled() && element.displayZLevel >= zLevel && element.getRect().contains(posX, posY)) {
                return true;
            }
        }
        return false;
    }
    
    public void onUpdate() {
        if (!this.toRemove.isEmpty()) {
            this.elements.removeAll(this.toRemove);
            this.toRemove.clear();
        }
        for (final MGuiElementBase element : this.elements) {
            if (element.onUpdate()) {
                break;
            }
        }
        if (this.requiresReSort) {
            this.sort();
        }
    }
    
    public void setWorldAndResolution(final Minecraft mc, final int width, final int height) {
        this.mc = mc;
        this.width = width;
        this.height = height;
        for (final MGuiElementBase element : this.elements) {
            element.applyGeneralElementData(this.parentGui, mc, width, height, BCFontRenderer.convert(mc.field_71466_p));
        }
        this.reloadElements();
    }
    
    private void sort() {
        Collections.sort(this.elements, GuiElementManager.renderSorter);
        this.actionList.clear();
        this.actionList.addAll(this.elements);
        Collections.sort(this.actionList, GuiElementManager.actionSorter);
    }
    
    public IModularGui getParentGui() {
        return this.parentGui;
    }
    
    public void setJeiExclusions(final Supplier<List<MGuiElementBase>> exclusions) {
        this.jeiExclusions = exclusions;
    }
    
    public List<Rectangle> getJeiExclusions() {
        if (this.jeiExclusions == null) {
            return Collections.emptyList();
        }
        return (List)this.jeiExclusions.get().stream().map(elementBase -> new Rectangle(elementBase.getRect())).collect(Collectors.toList());
    }
    
    static {
        GuiElementManager.renderSorter = ((o1, o2) -> (o1.displayZLevel < o2.displayZLevel) ? -1 : ((o1.displayZLevel > o2.displayZLevel) ? 1 : 0));
        GuiElementManager.actionSorter = ((o1, o2) -> (o1.displayZLevel < o2.displayZLevel) ? 1 : ((o1.displayZLevel > o2.displayZLevel) ? -1 : 0));
    }
}
