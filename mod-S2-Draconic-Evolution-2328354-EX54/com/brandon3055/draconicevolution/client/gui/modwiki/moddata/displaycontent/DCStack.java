// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent;

import org.w3c.dom.Element;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;
import net.minecraft.util.StringUtils;
import javax.annotation.Nullable;
import com.google.common.base.Predicate;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiHoverPopup;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiTextField;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import java.util.LinkedList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiSlotRender;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.lib.StackReference;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;
import com.brandon3055.draconicevolution.client.gui.modwiki.guielements.StackSelector;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiStackIcon;

public class DCStack extends DisplayComponentBase
{
    public static final String ATTRIB_SCALE = "scale";
    public static final String ATTRIB_TIP = "tooltip";
    public static final String ATTRIB_SLOT = "renderSlot";
    public MGuiStackIcon stackIcon;
    private MGuiElementBase iconBackground;
    public int scale;
    public boolean toolTip;
    public boolean renderSlot;
    public String stackString;
    private StackSelector selector;
    
    public DCStack(final GuiModWiki modularGui, final String componentType, final TreeBranchRoot branch) {
        super(modularGui, componentType, branch);
        this.scale = 100;
        this.toolTip = true;
        this.renderSlot = false;
        this.ySize = 20;
        this.addChild((MGuiElementBase)(this.stackIcon = new MGuiStackIcon((IModularGui)modularGui, 0, 0, 18, 18, new StackReference("null"))));
        this.iconBackground = (MGuiElementBase)new MGuiSlotRender((IModularGui)modularGui);
        this.stackIcon.setBackground(this.iconBackground);
    }
    
    @Override
    public void setXSize(final int xSize) {
        super.setXSize(xSize);
        final int size = Math.min(xSize - 4, (int)(this.scale / 100.0 * 18.0));
        final MGuiStackIcon stackIcon = this.stackIcon;
        final MGuiStackIcon stackIcon2 = this.stackIcon;
        final int n = size;
        stackIcon2.xSize = n;
        stackIcon.ySize = n;
        final MGuiElementBase iconBackground = this.iconBackground;
        final MGuiElementBase iconBackground2 = this.iconBackground;
        final int n2 = size;
        iconBackground2.xSize = n2;
        iconBackground.ySize = n2;
        this.iconBackground.setEnabled(this.renderSlot);
        this.iconBackground.yPos = this.stackIcon.yPos;
        int xOffset = 0;
        switch (this.alignment) {
            case LEFT: {
                xOffset = 2;
                break;
            }
            case CENTER: {
                xOffset = xSize / 2 - size / 2;
                break;
            }
            case RIGHT: {
                xOffset = xSize - size - 2;
                break;
            }
        }
        this.stackIcon.xPos = this.xPos + xOffset;
        this.ySize = this.stackIcon.ySize;
        this.iconBackground.xPos = this.stackIcon.xPos;
        this.iconBackground.yPos = this.stackIcon.yPos;
    }
    
    @Override
    public LinkedList<MGuiElementBase> getEditControls() {
        final LinkedList<MGuiElementBase> list = super.getEditControls();
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "TOGGLE_ALIGN", 0, 0, 26, 12, "Align") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Horizontal Alignment" }));
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "SELECT_STACK", 0, 0, 56, 12, "Pick Stack") {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Select a stack from your inventory" }));
        String s = "Turn ToolTip: " + (this.toolTip ? "Off" : "On");
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "TOGGLE_TOOLTIP", 0, 0, this.fontRenderer.func_78256_a(s) + 4, 12, s) {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle item tool tip on or off" }));
        s = "Turn Slot: " + (this.toolTip ? "Off" : "On");
        list.add((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "TOGGLE_SLOT", 0, 0, this.fontRenderer.func_78256_a(s) + 4, 12, s) {
            public int getBorderColour(final boolean hovering, final boolean disabled) {
                return hovering ? -16711936 : -65536;
            }
        }.setListener((IMGuiListener)this).setToolTip(new String[] { "Toggle Slot Renderer on or off" }));
        list.add((MGuiElementBase)new MGuiLabel(this.modularGui, 0, 0, 30, 12, "Scale:").setAlignment(EnumAlignment.CENTER));
        final MGuiTextField scaleField = new MGuiTextField(this.modularGui, 0, 0, 36, 12, this.fontRenderer).setListener((IMGuiListener)this).setMaxStringLength(2048).setText(String.valueOf(this.scale));
        scaleField.addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui, new String[] { "Set the stack scale (100 = normal stack size)", TextFormatting.GOLD + "The size of the image will be limited by both this and the width of the GUI.", TextFormatting.GOLD + "Whichever value is smaller will take priority.", TextFormatting.GREEN + "Will save as you type." }, (MGuiElementBase)scaleField));
        scaleField.setId("SCALE");
        scaleField.setValidator((Predicate)new Predicate<String>() {
            public boolean apply(@Nullable final String input) {
                try {
                    Integer.parseInt(input);
                }
                catch (final Exception ex) {}
                return true;
            }
        });
        list.add((MGuiElementBase)scaleField);
        return list;
    }
    
    @Override
    public void onMGuiEvent(final String eventString, final MGuiElementBase eventElement) {
        super.onMGuiEvent(eventString, eventElement);
        if (eventElement.id.equals("SCALE") && eventString.equals("TEXT_FIELD_CHANGED") && eventElement instanceof MGuiTextField) {
            if (StringUtils.func_151246_b(((MGuiTextField)eventElement).getText())) {
                return;
            }
            int newScale = 1;
            try {
                newScale = Integer.parseInt(((MGuiTextField)eventElement).getText());
            }
            catch (final Exception ex) {}
            if (newScale < 30) {
                newScale = 30;
            }
            this.element.setAttribute("scale", String.valueOf(newScale));
            final int pos = ((MGuiTextField)eventElement).getCursorPosition();
            this.save();
            for (final MGuiElementBase element : this.branch.guiWiki.contentWindow.editControls) {
                if (element instanceof MGuiTextField && element.id.equals("SCALE")) {
                    ((MGuiTextField)element).setFocused(true);
                    ((MGuiTextField)element).setCursorPosition(pos);
                    break;
                }
            }
        }
        else if (eventElement instanceof MGuiButtonSolid && ((MGuiButtonSolid)eventElement).buttonName.equals("TOGGLE_TOOLTIP")) {
            this.element.setAttribute("tooltip", String.valueOf(!this.toolTip));
            this.save();
        }
        else if (eventElement instanceof MGuiButtonSolid && ((MGuiButtonSolid)eventElement).buttonName.equals("TOGGLE_SLOT")) {
            this.element.setAttribute("renderSlot", String.valueOf(!this.renderSlot));
            this.save();
        }
        else if (eventElement instanceof MGuiButtonSolid && ((MGuiButtonSolid)eventElement).buttonName.equals("SELECT_STACK")) {
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            (this.selector = new StackSelector(this.modularGui, this.list.xPos + this.list.leftPadding, this.list.yPos + this.list.topPadding, this.list.xSize - this.list.leftPadding - this.list.rightPadding, this.list.ySize - this.list.topPadding - this.list.bottomPadding)).setListener((IMGuiListener)this);
            final List<ItemStack> stacks = new LinkedList<ItemStack>();
            for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                final ItemStack stack = player.field_71071_by.func_70301_a(i);
                if (!stack.func_190926_b()) {
                    stacks.add(stack);
                }
            }
            this.selector.setStacks(stacks);
            this.selector.addChild(new MGuiButtonSolid(this.modularGui, "CANCEL_PICK", this.selector.xPos + this.selector.xSize - 42, this.selector.yPos + this.selector.ySize - 22, 40, 20, "Cancel").setListener((IMGuiListener)this).setId("CANCEL_PICK"));
            this.selector.initElement();
            this.modularGui.getManager().add((MGuiElementBase)this.selector, 2);
        }
        else if (eventElement.id.equals("CANCEL_PICK") && this.selector != null) {
            this.modularGui.getManager().remove((MGuiElementBase)this.selector);
        }
        else if (eventString.equals("SELECTOR_PICK")) {
            boolean shouldSave = false;
            if (eventElement instanceof MGuiStackIcon) {
                final StackReference reference = new StackReference(((MGuiStackIcon)eventElement).getStack());
                this.stackIcon.setStack(reference);
                this.element.setTextContent(reference.toString());
                shouldSave = true;
            }
            this.modularGui.getManager().remove((MGuiElementBase)this.selector);
            if (shouldSave) {
                this.save();
            }
        }
    }
    
    @Override
    public void onCreated() {
        this.element.setAttribute("scale", "100");
        this.element.setAttribute("tooltip", "true");
        this.element.setAttribute("renderSlot", "true");
    }
    
    @Override
    public void loadFromXML(final Element element) {
        super.loadFromXML(element);
        this.toolTip = (!element.hasAttribute("tooltip") || Boolean.parseBoolean(element.getAttribute("tooltip")));
        this.renderSlot = (!element.hasAttribute("renderSlot") || Boolean.parseBoolean(element.getAttribute("renderSlot")));
        this.stackString = element.getTextContent();
        StackReference ref = StackReference.fromString(this.stackString);
        if (ref == null) {
            ref = new StackReference("null");
        }
        this.stackIcon.setStack(ref);
        this.stackIcon.setToolTip(this.toolTip);
        this.iconBackground.setEnabled(this.renderSlot);
        try {
            this.scale = Integer.parseInt(element.getAttribute("scale"));
        }
        catch (final Exception ex) {}
        if (this.scale < 30) {
            this.scale = 30;
        }
    }
    
    public static class Factory implements IDisplayComponentFactory
    {
        @Override
        public DisplayComponentBase createNewInstance(final GuiModWiki guiWiki, final TreeBranchRoot branch) {
            final DisplayComponentBase component = new DCStack(guiWiki, this.getID(), branch);
            component.setWorldAndResolution(guiWiki.field_146297_k, guiWiki.screenWidth(), guiWiki.screenHeight());
            return component;
        }
        
        @Override
        public String getID() {
            return "stack";
        }
    }
}
