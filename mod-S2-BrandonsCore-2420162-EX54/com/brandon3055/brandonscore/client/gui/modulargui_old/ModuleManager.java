// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old;

import java.util.Collections;
import java.util.Collection;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.io.IOException;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.LinkedList;

@Deprecated
public class ModuleManager
{
    protected LinkedList<MGuiElementBase> elements;
    protected LinkedList<MGuiElementBase> actionList;
    private boolean requiresReSort;
    private IModularGui parentGui;
    private List<MGuiElementBase> toRemove;
    private static Comparator<MGuiElementBase> renderSorter;
    private static Comparator<MGuiElementBase> actionSorter;
    
    public ModuleManager(final IModularGui parentGui) {
        this.elements = new LinkedList<MGuiElementBase>();
        this.actionList = new LinkedList<MGuiElementBase>();
        this.requiresReSort = false;
        this.toRemove = new ArrayList<MGuiElementBase>();
        this.parentGui = parentGui;
    }
    
    public void initElements() {
        for (final MGuiElementBase element : this.elements) {
            element.initElement();
        }
    }
    
    public MGuiElementBase add(final MGuiElementBase element, final int displayLevel) {
        if (displayLevel > 4) {
            LogHelperBC.error((Object)("ModularGui Display Level Out Of Bounds! Max is 4, someone is using " + displayLevel));
        }
        if (element.mc == null || element.fontRenderer == null) {
            element.setWorldAndResolution(this.parentGui.getMinecraft(), this.parentGui.screenWidth(), this.parentGui.screenHeight());
        }
        element.displayLevel = displayLevel;
        this.elements.add(element);
        this.requiresReSort = true;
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
    
    protected boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        int clickedDisplay = -100;
        for (final MGuiElementBase element : this.actionList) {
            if (element.isEnabled() && clickedDisplay > -100 && element.displayLevel < clickedDisplay) {
                return true;
            }
            if (element.isEnabled() && element.isMouseOver(mouseX, mouseY)) {
                clickedDisplay = element.displayLevel;
            }
            if (element.isEnabled() && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean mouseReleased(final int mouseX, final int mouseY, final int state) {
        for (final MGuiElementBase element : this.actionList) {
            if (element.isEnabled() && element.mouseReleased(mouseX, mouseY, state)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean mouseClickMove(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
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
    
    public void renderBackgroundLayer(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (final MGuiElementBase element : this.elements) {
            if (element.isEnabled()) {
                this.parentGui.setZLevel(element.displayLevel * 200);
                element.renderBackgroundLayer(mc, mouseX, mouseY, partialTicks);
            }
        }
    }
    
    public void renderForegroundLayer(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        for (final MGuiElementBase element : this.elements) {
            if (element.isEnabled()) {
                this.parentGui.setZLevel(element.displayLevel * 200);
                element.renderForegroundLayer(mc, mouseX, mouseY, partialTicks);
            }
        }
    }
    
    public boolean renderOverlayLayer(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        int renderDisplay = -100;
        for (final MGuiElementBase element : this.actionList) {
            if (element.isEnabled() && renderDisplay > -100 && element.displayLevel < renderDisplay) {
                return true;
            }
            if (element.isEnabled() && element.isMouseOver(mouseX, mouseY)) {
                renderDisplay = element.displayLevel;
            }
            if (element.isEnabled() && element.renderOverlayLayer(mc, mouseX, mouseY, partialTicks)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isAreaUnderElement(final int posX, final int posY, final int xSize, final int ySize, final int zLevel) {
        for (final MGuiElementBase element : this.elements) {
            if (element.isEnabled() && element.displayLevel * 200 >= zLevel && element.getRectangle().intersects(posX, posY, xSize, ySize)) {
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
        for (final MGuiElementBase element : this.elements) {
            element.setWorldAndResolution(mc, width, height);
        }
        this.initElements();
    }
    
    private void sort() {
        Collections.sort(this.elements, ModuleManager.renderSorter);
        this.actionList.clear();
        this.actionList.addAll(this.elements);
        Collections.sort(this.actionList, ModuleManager.actionSorter);
    }
    
    static {
        ModuleManager.renderSorter = new Comparator<MGuiElementBase>() {
            @Override
            public int compare(final MGuiElementBase o1, final MGuiElementBase o2) {
                return (o1.displayLevel < o2.displayLevel) ? -1 : ((o1.displayLevel > o2.displayLevel) ? 1 : 0);
            }
        };
        ModuleManager.actionSorter = new Comparator<MGuiElementBase>() {
            @Override
            public int compare(final MGuiElementBase o1, final MGuiElementBase o2) {
                return (o1.displayLevel < o2.displayLevel) ? 1 : ((o1.displayLevel > o2.displayLevel) ? -1 : 0);
            }
        };
    }
}
