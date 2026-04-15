// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.lib;

import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntry;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiListEntryWrapper;
import java.util.Collection;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import net.minecraft.util.StringUtils;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiPopupTextField;
import java.io.IOException;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiHoverPopup;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiEntityRenderer;
import net.minecraft.entity.EntityList;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBorderedRect;
import java.util.Collections;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import net.minecraft.entity.Entity;
import java.util.LinkedList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiSelectDialog;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonToggle;
import java.util.List;
import com.brandon3055.brandonscore.lib.EntityFilter;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiEntityFilter extends MGuiElementBase implements IMGuiListener
{
    private final EntityFilter filter;
    public List<String> playerNames;
    private MGuiButtonToggle detectPassive;
    private MGuiButtonToggle detectHostile;
    private MGuiButtonToggle detectPlayer;
    private MGuiButtonToggle detectOther;
    private MGuiButton toggleList;
    private MGuiButton addEntity;
    private MGuiButton addPlayer;
    private MGuiButton addCustom;
    private MGuiLabel listLabel;
    private MGuiList list;
    private MGuiSelectDialog selector;
    private LinkedList<String> lastTickList;
    private static List<Entity> entityList;
    
    public MGuiEntityFilter(final IModularGui modularGui, final EntityFilter filter) {
        super(modularGui);
        this.playerNames = new ArrayList<String>();
        this.selector = null;
        this.lastTickList = new LinkedList<String>();
        this.filter = filter;
    }
    
    public MGuiEntityFilter(final IModularGui modularGui, final EntityFilter filter, final int xPos, final int yPos) {
        super(modularGui, xPos, yPos);
        this.playerNames = new ArrayList<String>();
        this.selector = null;
        this.lastTickList = new LinkedList<String>();
        this.filter = filter;
    }
    
    public MGuiEntityFilter(final IModularGui modularGui, final EntityFilter filter, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.playerNames = new ArrayList<String>();
        this.selector = null;
        this.lastTickList = new LinkedList<String>();
        this.filter = filter;
    }
    
    @Override
    public void initElement() {
        this.childElements.clear();
        this.addChild(new MGuiLabel(this.modularGui, this.xPos, this.yPos, this.xSize, 12, I18n.func_135052_a("gui.entityFilter.filter.txt", new Object[0])));
        int buttons = (this.filter.isTypeSelectionEnabled() + this.filter.isTypeSelectionEnabled() + this.filter.isTypeSelectionEnabled()) ? 1 : 0;
        if (buttons <= 0) {
            buttons = 1;
        }
        final int width = this.xSize / buttons;
        final int offset = this.xSize - width * buttons;
        final ModuleBuilder.EqualColumns builder = new ModuleBuilder.EqualColumns(this.xPos + offset, this.yPos + 12, 2, this.xSize / 2 - 1, 12, 1);
        if (this.filter.isTypeSelectionEnabled()) {
            builder.add(this.detectHostile = (MGuiButtonToggle)new MGuiButtonToggle(this.modularGui) {
                @Override
                public List<String> getToolTip() {
                    return Collections.singletonList(MGuiEntityFilter.this.detectHostile.isPressed() ? I18n.func_135052_a("gui.de.button.toggleOff", new Object[0]) : I18n.func_135052_a("gui.de.button.toggleOn", new Object[0]));
                }
                
                @Override
                public boolean isPressed() {
                    return MGuiEntityFilter.this.filter.detectHostile;
                }
            }.setListener(this).setDisplayString(I18n.func_135052_a("gui.entityFilter.button.hostile", new Object[0])));
            this.detectHostile.toolTipDelay = 5;
        }
        if (this.filter.isTypeSelectionEnabled()) {
            builder.add(this.detectPassive = (MGuiButtonToggle)new MGuiButtonToggle(this.modularGui) {
                @Override
                public List<String> getToolTip() {
                    return Collections.singletonList(MGuiEntityFilter.this.detectPassive.isPressed() ? I18n.func_135052_a("gui.de.button.toggleOff", new Object[0]) : I18n.func_135052_a("gui.de.button.toggleOn", new Object[0]));
                }
                
                @Override
                public boolean isPressed() {
                    return MGuiEntityFilter.this.filter.detectPassive;
                }
            }.setListener(this).setDisplayString(I18n.func_135052_a("gui.entityFilter.button.passive", new Object[0])));
            this.detectPassive.toolTipDelay = 5;
        }
        if (this.filter.isTypeSelectionEnabled()) {
            builder.add(this.detectPlayer = (MGuiButtonToggle)new MGuiButtonToggle(this.modularGui) {
                @Override
                public List<String> getToolTip() {
                    return Collections.singletonList(MGuiEntityFilter.this.detectPlayer.isPressed() ? I18n.func_135052_a("gui.de.button.toggleOff", new Object[0]) : I18n.func_135052_a("gui.de.button.toggleOn", new Object[0]));
                }
                
                @Override
                public boolean isPressed() {
                    return MGuiEntityFilter.this.filter.detectPlayer;
                }
            }.setListener(this).setDisplayString(I18n.func_135052_a("gui.entityFilter.button.players", new Object[0])));
            this.detectPlayer.toolTipDelay = 5;
        }
        if (this.filter.isOtherSelectorEnabled()) {
            builder.add(this.detectOther = (MGuiButtonToggle)new MGuiButtonToggle(this.modularGui) {
                @Override
                public List<String> getToolTip() {
                    return Collections.singletonList(MGuiEntityFilter.this.detectOther.isPressed() ? I18n.func_135052_a("gui.de.button.toggleOff", new Object[0]) : I18n.func_135052_a("gui.de.button.toggleOn", new Object[0]));
                }
                
                @Override
                public boolean isPressed() {
                    return MGuiEntityFilter.this.filter.detectOther;
                }
            }.setListener(this).setDisplayString(I18n.func_135052_a("gui.entityFilter.button.other", new Object[0])));
            this.detectOther.toolTipDelay = 5;
        }
        this.addChildren(builder.finish());
        this.addExtraElements(this);
        if (this.filter.isListEnabled()) {
            this.addChild(this.addEntity = new MGuiButton(this.modularGui, this.xPos, this.yPos + this.ySize - 12, 46, 12, "+Entity").setListener(this));
            this.addChild(this.addPlayer = new MGuiButton(this.modularGui, this.addEntity.xPos + this.addEntity.xSize + 1, this.yPos + this.ySize - 12, 46, 12, "+Player").setListener(this));
            this.addChild(this.addCustom = new MGuiButton(this.modularGui, this.addPlayer.xPos + this.addPlayer.xSize + 1, this.yPos + this.ySize - 12, 46, 12, "+Custom").setListener(this));
            this.addChild(this.listLabel = new MGuiLabel(this.modularGui, this.xPos, builder.builderEndY + 4, this.xSize, 14, "") {
                @Override
                public String getDisplayString() {
                    return MGuiEntityFilter.this.filter.isWhiteList ? I18n.func_135052_a("gui.entityFilter.button.whiteList", new Object[0]) : I18n.func_135052_a("gui.entityFilter.button.blackList", new Object[0]);
                }
            });
            this.addChild(this.toggleList = new MGuiButton(this.modularGui, this.xPos + this.xSize - 45, this.listLabel.yPos + 1, 45, this.listLabel.ySize - 2, I18n.func_135052_a("gui.de.button.toggle", new Object[0])) {
                @Override
                public List<String> getToolTip() {
                    return Collections.singletonList(MGuiEntityFilter.this.filter.isWhiteList ? I18n.func_135052_a("gui.entityFilter.button.blackList", new Object[0]) : I18n.func_135052_a("gui.entityFilter.button.whiteList", new Object[0]));
                }
            }.setListener(this));
            this.addChild(this.list = new MGuiList(this.modularGui, this.xPos, this.listLabel.yPos + this.listLabel.ySize, this.xSize - 1, this.ySize - (this.listLabel.yPos - this.yPos + this.listLabel.ySize) - 13));
            this.listLabel.addChild(new MGuiBorderedRect(this.modularGui, this.list.xPos, this.list.yPos, this.list.xSize + 1, this.list.ySize).setBorderColour(-16777216).setFillColour(805306368));
        }
        super.initElement();
    }
    
    public void addExtraElements(final MGuiEntityFilter filter) {
    }
    
    @Override
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        if (eventElement == this.toggleList) {
            this.filter.isWhiteList = !this.filter.isWhiteList;
        }
        else if (eventElement == this.detectHostile) {
            this.filter.detectHostile = !this.filter.detectHostile;
        }
        else if (eventElement == this.detectPassive) {
            this.filter.detectPassive = !this.filter.detectPassive;
        }
        else if (eventElement == this.detectPlayer) {
            this.filter.detectPlayer = !this.filter.detectPlayer;
        }
        else if (eventElement == this.detectOther) {
            this.filter.detectOther = !this.filter.detectOther;
        }
        else if ((eventElement == this.addEntity || eventElement == this.addPlayer) && this.list != null) {
            if (this.selector != null) {
                this.modularGui.getManager().remove(this.selector);
                this.selector = null;
                return;
            }
            this.selector = new MGuiSelectDialog(this.modularGui, this.list.xPos, this.list.yPos, this.list.xSize, this.list.ySize).setListener(this);
            this.selector.allowOutsideClicks = true;
            this.selector.addChild(new MGuiButton(this.modularGui, this.xPos, this.selector.yPos - 12, 40, 12, TextFormatting.DARK_RED + I18n.func_135052_a("gui.cancel", new Object[0])).setListener(this).setId("SELECT_CANCEL"));
            this.selector.addChild(new MGuiBorderedRect(this.modularGui, this.list.xPos, this.list.yPos, this.list.xSize + 1, this.list.ySize).setFillColour(-7303024).setBorderColour(-16777216));
            final List<MGuiElementBase> elementBases = new ArrayList<MGuiElementBase>();
            if (eventElement == this.addEntity) {
                for (final Entity entity : this.getEntityList()) {
                    if (entity == null) {
                        continue;
                    }
                    try {
                        final String name = (entity.func_145748_c_() == null) ? "[unknown]" : entity.func_145748_c_().func_150254_d();
                        final MGuiElementBase container = new MGuiElementBase(this.modularGui, 0, 0, this.xSize - 13, 20);
                        container.setLinkedObject(EntityList.func_75621_b(entity));
                        final MGuiEntityRenderer renderer = new MGuiEntityRenderer(this.modularGui, 10, 5, 12, 10).setEntity(entity);
                        container.addChild(renderer);
                        final MGuiLabel label = new MGuiLabel(this.modularGui, 30, 0, this.xSize - 42, 20, name).setAlignment(EnumAlignment.LEFT).setTrim(true);
                        if (this.fontRenderer.func_78256_a(name) > this.xSize - 40) {
                            label.addChild(new MGuiHoverPopup(this.modularGui, new String[] { name }, label));
                        }
                        container.addChild(label);
                        final MGuiButtonSolid back = new MGuiButtonSolid(this.modularGui, 30, 0, this.xSize - 42, 20, "") {
                            @Override
                            public int getFillColour(final boolean hovering, final boolean disabled) {
                                return hovering ? -2130706433 : 0;
                            }
                            
                            @Override
                            public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
                                return false;
                            }
                        }.setColours(0, 0, -1);
                        container.addChild(back);
                        elementBases.add(container);
                    }
                    catch (final Throwable t) {}
                }
            }
            else if (eventElement == this.addPlayer) {
                for (String name2 : this.playerNames) {
                    name2 = "[player]:" + name2;
                    final MGuiLabel label2 = new MGuiLabel(this.modularGui, 0, 0, this.xSize - 12, 20, name2).setAlignment(EnumAlignment.LEFT).setTrim(true);
                    if (this.fontRenderer.func_78256_a(name2) > this.xSize - 40) {
                        label2.addChild(new MGuiHoverPopup(this.modularGui, new String[] { name2 }, label2));
                    }
                    label2.setLinkedObject(name2);
                    final MGuiButtonSolid button = new MGuiButtonSolid(this.modularGui, 0, 0, this.xSize - 12, 20, "") {
                        @Override
                        public int getFillColour(final boolean hovering, final boolean disabled) {
                            return hovering ? -2130706433 : 0;
                        }
                        
                        @Override
                        public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
                            return false;
                        }
                    }.setColours(0, 0, -1);
                    label2.addChild(button);
                    elementBases.add(label2);
                }
            }
            this.selector.setOptions(elementBases);
            this.selector.initElement();
            this.modularGui.getManager().add(this.selector, this.displayLevel + 1);
            return;
        }
        else if (eventElement == this.addCustom) {
            if (this.selector != null) {
                this.modularGui.getManager().remove(this.selector);
                this.selector = null;
            }
            final MGuiPopupTextField textField = (MGuiPopupTextField)new MGuiPopupTextField(this.modularGui, this.xPos + this.xSize / 2 - 50, this.yPos + this.ySize / 2 - 6, 100, 12, this).setId("ADD_CUSTOM");
            textField.addChild(new MGuiHoverPopup(this.modularGui, new String[] { I18n.func_135052_a("gui.entityFilter.customTip.txt", new Object[0]) }, textField));
            textField.show();
        }
        else if (eventString.equals("SELECTOR_PICK")) {
            if (eventElement.linkedObject instanceof String) {
                final String name3 = (String)eventElement.linkedObject;
                this.filter.entityList.add(name3);
                this.modularGui.getManager().remove(this.selector);
                this.selector = null;
            }
        }
        else {
            if (eventElement.id.equals("SELECT_CANCEL")) {
                this.modularGui.getManager().remove(this.selector);
                this.selector = null;
                return;
            }
            if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("REMOVE_ENTRY")) {
                if (eventElement.linkedObject instanceof String) {
                    final String name3 = (String)eventElement.linkedObject;
                    this.filter.entityList.remove(name3);
                }
            }
            else if (eventElement.id.equals("ADD_CUSTOM")) {
                if (!StringUtils.func_151246_b(eventString)) {
                    this.filter.entityList.add(eventString);
                }
            }
            else if (eventElement instanceof MGuiButton && ((MGuiButton)eventElement).buttonName.equals("EDIT_ENTRY")) {
                if (eventElement.linkedObject instanceof String) {
                    final String name3 = (String)eventElement.linkedObject;
                    final MGuiPopupTextField textField2 = (MGuiPopupTextField)new MGuiPopupTextField(this.modularGui, this.xPos + this.xSize / 2 - 50, this.yPos + this.ySize / 2 - 6, 100, 12, this).setId("EDIT_RESULT");
                    textField2.textField.setText(name3);
                    textField2.setLinkedObject(name3);
                    textField2.addChild(new MGuiHoverPopup(this.modularGui, new String[] { I18n.func_135052_a("gui.entityFilter.customTip.txt", new Object[0]) }, textField2));
                    textField2.show();
                }
            }
            else if (eventElement.id.equals("EDIT_RESULT") && !StringUtils.func_151246_b(eventString) && eventElement.linkedObject instanceof String) {
                final String name3 = (String)eventElement.linkedObject;
                if (this.filter.entityList.contains(name3)) {
                    this.filter.entityList.remove(name3);
                    this.filter.entityList.add(eventString);
                }
            }
        }
        this.filter.sendConfigToServer();
    }
    
    private List<Entity> getEntityList() {
        if (MGuiEntityFilter.entityList == null) {
            MGuiEntityFilter.entityList = new LinkedList<Entity>();
            final ArrayList<Entity> listCanRender = new ArrayList<Entity>();
            final ArrayList<Entity> listCantRender = new ArrayList<Entity>();
            for (final ResourceLocation name : EntityList.func_180124_b()) {
                final Entity entity = EntityList.func_188429_b(name, (World)this.modularGui.getMinecraft().field_71441_e);
                if (entity != null) {
                    if (entity instanceof EntityItem && entity.getClass() != EntityItem.class) {
                        continue;
                    }
                    if (entity instanceof EntityItem) {
                        ((EntityItem)entity).func_92058_a(new ItemStack(Items.field_151034_e));
                        entity.func_96094_a("ItemStack");
                    }
                    try {
                        entity.func_70005_c_();
                    }
                    catch (final Throwable e) {
                        continue;
                    }
                    if (entity.func_184222_aU() && (entity instanceof EntityLivingBase || entity instanceof EntityMinecart)) {
                        listCanRender.add(entity);
                    }
                    else {
                        listCantRender.add(entity);
                    }
                }
            }
            final Iterator<Entity> i1 = listCanRender.iterator();
            final Iterator<Entity> i2 = listCantRender.iterator();
            while (i1.hasNext() || i2.hasNext()) {
                if (i1.hasNext()) {
                    MGuiEntityFilter.entityList.add(i1.next());
                }
                if (i2.hasNext()) {
                    MGuiEntityFilter.entityList.add(i2.next());
                }
            }
        }
        return MGuiEntityFilter.entityList;
    }
    
    @Override
    public boolean onUpdate() {
        if (this.list != null && (this.list.listEntries.size() != this.filter.entityList.size() || this.filter.entityList.hashCode() != this.lastTickList.hashCode())) {
            this.lastTickList.clear();
            this.lastTickList.addAll(this.filter.entityList);
            this.list.clear();
            for (final String name : this.filter.entityList) {
                final MGuiLabel label = new MGuiLabel(this.modularGui, 0, 0, this.xSize - 35, 12, name).setAlignment(EnumAlignment.LEFT).setTrim(true);
                label.addChild(new MGuiButtonSolid(this.modularGui, "REMOVE_ENTRY", this.list.xSize - 22, 1, 10, 9, TextFormatting.RED + "x").setToolTip(new String[] { I18n.func_135052_a("generic.remove.txt", new Object[0]) }).setListener(this).setLinkedObject(name));
                label.addChild(new MGuiButtonSolid(this.modularGui, "EDIT_ENTRY", this.list.xSize - 32, 1, 10, 9, TextFormatting.GREEN + "e").setToolTip(new String[] { I18n.func_135052_a("generic.edit.txt", new Object[0]) }).setListener(this).setLinkedObject(name));
                if (this.fontRenderer.func_78256_a(name) > this.xSize - 35) {
                    label.addChild(new MGuiHoverPopup(this.modularGui, new String[] { name }, label));
                }
                this.list.addEntry(new MGuiListEntryWrapper(this.modularGui, label));
            }
        }
        return super.onUpdate();
    }
    
    public void onClose() {
        if (this.selector != null) {
            this.modularGui.getManager().remove(this.selector);
            this.selector = null;
        }
    }
}
