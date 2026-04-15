// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.guielements;

import java.io.IOException;
import java.util.Iterator;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.GuiEvent;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import java.util.Map;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventListener;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiScrollElement;
import java.util.LinkedList;
import java.util.function.Consumer;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IGuiEventDispatcher;
import com.brandon3055.brandonscore.client.gui.modulargui.baseelements.GuiPopUpDialogBase;

public class GuiSelectDialog<T> extends GuiPopUpDialogBase<GuiSelectDialog<T>> implements IGuiEventDispatcher
{
    protected T selectedItem;
    protected boolean noScrollBars;
    protected boolean closeOnSelection;
    protected Consumer<T> selectionListener;
    protected LinkedList<T> sectionItems;
    protected LinkedList<T> filteredItems;
    protected GuiScrollElement scrollElement;
    protected IGuiEventListener listener;
    protected Map<T, MGuiElementBase> sectionElements;
    protected Predicate<T> selectionFilter;
    protected Function<T, MGuiElementBase> rendererBuilder;
    
    public GuiSelectDialog(final MGuiElementBase parent) {
        super(parent);
        this.selectedItem = null;
        this.noScrollBars = false;
        this.closeOnSelection = false;
        this.selectionListener = null;
        this.sectionItems = new LinkedList<T>();
        this.filteredItems = new LinkedList<T>();
        this.listener = null;
        this.sectionElements = new HashMap<T, MGuiElementBase>();
        this.selectionFilter = null;
        this.rendererBuilder = (Function<T, MGuiElementBase>)(t -> {
            final GuiLabel label = new GuiLabel(String.valueOf(t)).setInsets(0, 2, 0, 2).setWrap(true).setShadow(false).setTextColGetter(hovering -> hovering ? 255 : 0);
            label.setYSizeMod((guiLabel, integer) -> guiLabel.fontRenderer.func_78267_b(label.getLabelText(), Math.max(10, guiLabel.xSize() - label.getInsets().left - label.getInsets().right)) + 6);
            label.addChild(GuiTexture.newVanillaGuiTexture(0, 0).setYSizeMod((guiTexture, integer) -> label.ySize()).setPos((MGuiElementBase<GuiTexture>)label).bindSize((MGuiElementBase<GuiTexture>)label, false));
            return label;
        });
    }
    
    public GuiSelectDialog(final int xPos, final int yPos, final MGuiElementBase parent) {
        super(xPos, yPos, parent);
        this.selectedItem = null;
        this.noScrollBars = false;
        this.closeOnSelection = false;
        this.selectionListener = null;
        this.sectionItems = new LinkedList<T>();
        this.filteredItems = new LinkedList<T>();
        this.listener = null;
        this.sectionElements = new HashMap<T, MGuiElementBase>();
        this.selectionFilter = null;
        this.rendererBuilder = (Function<T, MGuiElementBase>)(t -> {
            final GuiLabel label = new GuiLabel(String.valueOf(t)).setInsets(0, 2, 0, 2).setWrap(true).setShadow(false).setTextColGetter(hovering -> hovering ? 255 : 0);
            label.setYSizeMod((guiLabel, integer) -> guiLabel.fontRenderer.func_78267_b(label.getLabelText(), Math.max(10, guiLabel.xSize() - label.getInsets().left - label.getInsets().right)) + 6);
            label.addChild(GuiTexture.newVanillaGuiTexture(0, 0).setYSizeMod((guiTexture, integer) -> label.ySize()).setPos((MGuiElementBase<GuiTexture>)label).bindSize((MGuiElementBase<GuiTexture>)label, false));
            return label;
        });
    }
    
    public GuiSelectDialog(final int xPos, final int yPos, final int xSize, final int ySize, final MGuiElementBase parent) {
        super(xPos, yPos, xSize, ySize, parent);
        this.selectedItem = null;
        this.noScrollBars = false;
        this.closeOnSelection = false;
        this.selectionListener = null;
        this.sectionItems = new LinkedList<T>();
        this.filteredItems = new LinkedList<T>();
        this.listener = null;
        this.sectionElements = new HashMap<T, MGuiElementBase>();
        this.selectionFilter = null;
        this.rendererBuilder = (Function<T, MGuiElementBase>)(t -> {
            final GuiLabel label = new GuiLabel(String.valueOf(t)).setInsets(0, 2, 0, 2).setWrap(true).setShadow(false).setTextColGetter(hovering -> hovering ? 255 : 0);
            label.setYSizeMod((guiLabel, integer) -> guiLabel.fontRenderer.func_78267_b(label.getLabelText(), Math.max(10, guiLabel.xSize() - label.getInsets().left - label.getInsets().right)) + 6);
            label.addChild(GuiTexture.newVanillaGuiTexture(0, 0).setYSizeMod((guiTexture, integer) -> label.ySize()).setPos((MGuiElementBase<GuiTexture>)label).bindSize((MGuiElementBase<GuiTexture>)label, false));
            return label;
        });
    }
    
    @Override
    public GuiSelectDialog setListener(final IGuiEventListener listener) {
        this.listener = listener;
        return this;
    }
    
    @Nullable
    @Override
    public IGuiEventListener getListener() {
        return this.listener;
    }
    
    @Override
    public void addChildElements() {
        super.addChildElements();
        if (this.scrollElement == null) {
            this.addChild(this.scrollElement = new GuiScrollElement());
            this.scrollElement.setPosAndSize(this.getInsetRect()).setStandardScrollBehavior();
            this.scrollElement.setListMode(GuiScrollElement.ListMode.VERT_LOCK_POS_WIDTH);
            if (this.noScrollBars) {
                this.scrollElement.getVerticalScrollBar().setHidden(true);
                this.scrollElement.getHorizontalScrollBar().setHidden(true);
            }
        }
        else if (!this.childElements.contains(this.scrollElement)) {
            this.addChild(this.scrollElement);
        }
    }
    
    @Override
    public void reloadElement() {
        super.reloadElement();
        this.scrollElement.setPosAndSize(this.getInsetRect());
        this.reloadSelectionList();
    }
    
    protected void reloadSelectionList() {
        if (this.scrollElement == null) {
            return;
        }
        this.scrollElement.clearElements();
        this.filteredItems.clear();
        if (this.selectionFilter != null) {
            this.sectionItems.stream().filter((Predicate<? super Object>)this.selectionFilter).forEach(t -> {
                this.scrollElement.addElement(this.sectionElements.get(t));
                this.filteredItems.add((T)t);
            });
        }
        else {
            this.sectionItems.forEach(t -> {
                this.scrollElement.addElement(this.sectionElements.get(t));
                this.filteredItems.add((T)t);
            });
        }
    }
    
    public GuiSelectDialog<T> setScrollElement(final GuiScrollElement scrollElement) {
        if (scrollElement != null) {
            this.removeChild(scrollElement);
        }
        this.addChild(this.scrollElement = scrollElement);
        if (this.isElementInitialized()) {
            this.reloadElement();
        }
        return this;
    }
    
    public GuiScrollElement getScrollElement() {
        if (this.scrollElement == null) {
            (this.scrollElement = new GuiScrollElement()).applyGeneralElementData(this.modularGui, this.mc, this.screenWidth, this.screenHeight, this.fontRenderer);
            this.scrollElement.setPosAndSize(this.getInsetRect()).setStandardScrollBehavior();
            this.scrollElement.setListMode(GuiScrollElement.ListMode.VERT_LOCK_POS_WIDTH);
            if (this.noScrollBars) {
                this.scrollElement.getVerticalScrollBar().setHidden(true);
                this.scrollElement.getHorizontalScrollBar().setHidden(true);
            }
        }
        return this.scrollElement;
    }
    
    public GuiSelectDialog<T> setSelectionFilter(final Predicate<T> selectionFilter) {
        this.selectionFilter = selectionFilter;
        return this;
    }
    
    public GuiSelectDialog<T> addItem(final T item, @Nullable final MGuiElementBase itemRenderer) {
        if (!this.sectionItems.contains(item)) {
            this.sectionItems.add(item);
        }
        this.sectionElements.put(item, (itemRenderer == null) ? this.rendererBuilder.apply(item) : itemRenderer);
        this.reloadSelectionList();
        return this;
    }
    
    public GuiSelectDialog<T> addItems(final Map<T, MGuiElementBase> itemMap) {
        this.sectionElements.putAll((Map<? extends T, ? extends MGuiElementBase>)itemMap);
        this.reloadSelectionList();
        return this;
    }
    
    public GuiSelectDialog<T> addItems(final Collection<T> itemMap) {
        itemMap.forEach(t -> {
            if (!this.sectionItems.contains(t)) {
                this.sectionItems.add((T)t);
            }
            this.sectionElements.put((T)t, this.rendererBuilder.apply((T)t));
            return;
        });
        this.reloadSelectionList();
        return this;
    }
    
    public GuiSelectDialog<T> addItemAt(final T item, final int index, @Nullable final MGuiElementBase itemRenderer) {
        this.sectionItems.add(index, item);
        this.sectionElements.put(item, (itemRenderer == null) ? this.rendererBuilder.apply(item) : itemRenderer);
        this.reloadSelectionList();
        return this;
    }
    
    public GuiSelectDialog<T> removeItem(final T item) {
        this.sectionItems.remove(item);
        this.sectionElements.remove(item);
        this.reloadSelectionList();
        return this;
    }
    
    public GuiSelectDialog<T> clearItems() {
        this.sectionItems.clear();
        this.sectionElements.clear();
        this.reloadSelectionList();
        return this;
    }
    
    public GuiSelectDialog<T> addItem(final T item) {
        this.addItem(item, null);
        return this;
    }
    
    public GuiSelectDialog<T> setRendererBuilder(final Function<T, MGuiElementBase> rendererBuilder) {
        this.rendererBuilder = rendererBuilder;
        return this;
    }
    
    public ImmutableList<T> getItems() {
        return (ImmutableList<T>)ImmutableList.copyOf((Collection)this.sectionItems);
    }
    
    public Map<T, MGuiElementBase> getSectionElements() {
        return (Map<T, MGuiElementBase>)ImmutableMap.copyOf((Map)this.sectionElements);
    }
    
    @Override
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        if (mouseButton == 0) {
            for (final T item : this.filteredItems) {
                if (this.sectionElements.get(item).isMouseOver(mouseX, mouseY)) {
                    if (this.listener != null) {
                        this.listener.onMGuiEvent(new GuiEvent.SelectEvent(this, item, this.sectionElements.get(item)), this);
                    }
                    if (this.selectionListener != null) {
                        this.selectionListener.accept(item);
                    }
                    if (this.closeOnSelection) {
                        this.close();
                    }
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    public GuiSelectDialog<T> setSelectionListener(final Consumer<T> selectionListener) {
        this.selectionListener = selectionListener;
        return this;
    }
    
    public GuiSelectDialog<T> setCloseOnSelection(final boolean closeOnSelection) {
        this.closeOnSelection = closeOnSelection;
        return this;
    }
    
    public T getSelectedItem() {
        return this.selectedItem;
    }
    
    public GuiSelectDialog<T> setNoScrollBar() {
        this.noScrollBars = true;
        if (this.scrollElement != null) {
            this.scrollElement.getVerticalScrollBar().setHidden(true);
            this.scrollElement.getHorizontalScrollBar().setHidden(true);
        }
        return this;
    }
}
