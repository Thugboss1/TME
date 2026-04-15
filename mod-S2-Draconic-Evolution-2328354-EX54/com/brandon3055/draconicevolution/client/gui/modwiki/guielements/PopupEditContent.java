// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.guielements;

import org.w3c.dom.Element;
import net.minecraft.util.StringUtils;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDocManager;
import org.w3c.dom.Node;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButton;
import java.util.LinkedList;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiHoverPopup;
import com.brandon3055.brandonscore.utils.Utils;
import javax.annotation.Nullable;
import com.google.common.base.Predicate;
import java.util.List;
import java.util.Arrays;
import com.brandon3055.brandonscore.lib.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import java.util.Collection;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiBorderedRect;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiStackIcon;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiColourPicker;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiTextField;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchContent;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiPopUpDialog;

public class PopupEditContent extends MGuiPopUpDialog implements IMGuiListener
{
    private final TreeBranchContent branch;
    public MGuiTextField nameField;
    public MGuiColourPicker colourA;
    public MGuiColourPicker colourB;
    public MGuiButtonSolid okButton;
    public MGuiButtonSolid cancelButton;
    public MGuiButtonSolid deleteButton;
    public MGuiButtonSolid confirmYes;
    public MGuiButtonSolid confirmNo;
    public MGuiLabel errorLabel;
    public MGuiButtonSolid clearStack;
    public MGuiButtonSolid pickStack;
    public MGuiButtonSolid pickStackBack;
    public MGuiButtonSolid clearStackBack;
    public MGuiTextField stackString;
    public MGuiStackIcon stackIcon;
    public MGuiBorderedRect stackBack;
    private StackSelector selector;
    public MGuiTextField weightField;
    
    public PopupEditContent(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize, final MGuiList parent, final TreeBranchContent branch) {
        super(modularGui, xPos, yPos, xSize, ySize, (MGuiElementBase)parent);
        this.branch = branch;
    }
    
    public void initElement() {
        this.toRemove.addAll(this.childElements);
        final MGuiLabel nameLabel = new MGuiLabel(this.modularGui, this.xPos, this.yPos + 2, this.xSize, 12, "Edit Name").setAlignment(EnumAlignment.LEFT);
        this.addChild((MGuiElementBase)nameLabel);
        this.addChild((MGuiElementBase)(this.nameField = new MGuiTextField(this.modularGui, this.xPos + 2, nameLabel.yPos + 12, this.xSize - 4, 16, this.modularGui.getMinecraft().field_71466_p)));
        this.nameField.setMaxStringLength(512);
        this.nameField.setText(this.branch.branchName);
        final MGuiLabel iconLabel = new MGuiLabel(this.modularGui, this.xPos, this.nameField.yPos + 18, this.xSize, 12, "Edit Icon").setAlignment(EnumAlignment.LEFT);
        this.addChild((MGuiElementBase)iconLabel);
        StackReference stackRef = this.branch.getDisplayStack();
        final List<String> toolTip = new ArrayList<String>();
        if (stackRef == null) {
            toolTip.add("Display stack not set");
            stackRef = new StackReference(new ItemStack(Blocks.field_180401_cv));
        }
        this.addChild((MGuiElementBase)(this.stackString = new MGuiTextField(this.modularGui, this.xPos + 2, iconLabel.yPos + 12, this.xSize - 4, 16, this.modularGui.getMinecraft().field_71466_p)));
        this.stackString.setMaxStringLength(512);
        this.stackString.setText((toolTip.size() > 0) ? "" : stackRef.toString());
        this.addChild((MGuiElementBase)(this.stackIcon = new MGuiStackIcon(this.modularGui, this.xPos + 3, this.stackString.yPos + 18, 18, 18, stackRef)));
        if (toolTip.size() > 0) {
            this.stackIcon.setToolTip(false);
        }
        this.stackIcon.addChild((MGuiElementBase)(this.stackBack = new MGuiBorderedRect(this.modularGui)));
        this.stackBack.setBorderColour(0).setFillColour(0);
        this.addChild((MGuiElementBase)(this.pickStack = new MGuiButtonSolid(this.modularGui, "PICK_STACK", this.stackIcon.xPos + 20, this.stackString.yPos + 18, 24, 18, "Set")));
        this.addChild((MGuiElementBase)(this.clearStack = new MGuiButtonSolid(this.modularGui, "CLEAR_STACK", this.stackIcon.xPos + 45, this.stackString.yPos + 18, 32, 18, "Clear")));
        this.pickStack.setToolTip((List)Arrays.asList("Select an item from your inventory.")).setListener((IMGuiListener)this);
        this.pickStack.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "CANCEL_PICK", this.xPos + this.xSize - 48, this.yPos + this.ySize - 22, 40, 20, "Cancel").setListener((IMGuiListener)this));
        this.clearStack.setListener((IMGuiListener)this);
        this.addChild((MGuiElementBase)(this.okButton = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "OK", this.xPos + 2, this.stackIcon.yPos + 32, this.xSize - 4, 14, "Save & Exit").setColours(-16736256, -16777216, -1).setListener((IMGuiListener)this)));
        this.addChild((MGuiElementBase)(this.cancelButton = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "CANCEL", this.xPos + 2, this.stackIcon.yPos + 48, this.xSize - 4, 14, "Cancel").setColours(-12582912, -16777216, -1).setListener((IMGuiListener)this)));
        this.addChild((MGuiElementBase)new MGuiButtonSolid(this.modularGui, "COPY_ID", this.xPos + 2, this.stackIcon.yPos + 64, this.xSize - 4, 14, "Copy ID for link").setColours(-16736256, -16777216, -1).setListener((IMGuiListener)this).setToolTip(new String[] { "Copies this branch's id to your clipboard. It can then be used in links to link back to this branch." }));
        this.addChild((MGuiElementBase)new MGuiLabel(this.modularGui, this.xPos, this.yPos + 140, this.xSize, 12, "Sorting Weight").setAlignment(EnumAlignment.LEFT));
        this.addChild((MGuiElementBase)(this.weightField = new MGuiTextField(this.modularGui, this.xPos + 2, this.yPos + 152, this.xSize - 4, 16, this.modularGui.getMinecraft().field_71466_p)));
        this.weightField.setMaxStringLength(10);
        this.weightField.setText(String.valueOf(this.branch.sortingWeight));
        this.weightField.setId("SET_WEIGHT");
        this.weightField.setListener((IMGuiListener)this);
        this.weightField.setValidator((Predicate)new Predicate<String>() {
            public boolean apply(@Nullable final String input) {
                try {
                    return Utils.parseInt(input, false) >= 0;
                }
                catch (final Exception e) {
                    return false;
                }
            }
        });
        this.weightField.addChild((MGuiElementBase)new MGuiHoverPopup(this.modularGui, new String[] { "Controls the position of each item within the navigation list", "Branches with higher weight show bellow branches with lower weight", "Valid numbers range is 0-2147483647", "Is multiple branches have the same weight they should show in the order they were created." }, (MGuiElementBase)this.weightField));
        this.addChild((MGuiElementBase)(this.deleteButton = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "DELETE", this.xPos + 1 + this.xSize / 2, this.yPos + this.ySize - 16, this.xSize / 2 - 2, 14, "Delete").setColours(-65536, -16777216, -1).setListener((IMGuiListener)this)));
        final MGuiLabel confirm = new MGuiLabel(this.modularGui, this.xPos, this.yPos + this.ySize - 30, this.xSize, 12, "Are You Sure?");
        confirm.id = "CONFIRM_LABEL";
        this.addChild((MGuiElementBase)confirm);
        this.setChildIDEnabled("CONFIRM_LABEL", false);
        this.addChild((MGuiElementBase)(this.confirmYes = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "DELETE_YES", this.xPos + 2, this.yPos + this.ySize - 16, this.xSize / 2 - 2, 14, "Yes").setColours(-65536, -16777216, -1).setListener((IMGuiListener)this)));
        this.addChild((MGuiElementBase)(this.confirmNo = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "DELETE_NO", this.xPos + 1 + this.xSize / 2, this.yPos + this.ySize - 16, this.xSize / 2 - 2, 14, "No").setColours(-65536, -16777216, -1).setListener((IMGuiListener)this)));
        this.confirmYes.setEnabled(false);
        this.confirmNo.setEnabled(false);
        super.initElement();
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.drawBorderedRect((double)this.xPos, (double)this.yPos, (double)this.xSize, (double)this.ySize, 1.0, -14540254, -5636096);
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        return this.isMouseOver(mouseX, mouseY);
    }
    
    public void onMGuiEvent(final String event, final MGuiElementBase element) {
        if (element == this.pickStack) {
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            (this.selector = new StackSelector(this.modularGui, this.xPos, this.yPos, this.xSize, this.ySize)).setListener((IMGuiListener)this);
            final List<ItemStack> stacks = new LinkedList<ItemStack>();
            for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                final ItemStack stack = player.field_71071_by.func_70301_a(i);
                if (!stack.func_190926_b()) {
                    stacks.add(stack);
                }
            }
            this.selector.setStacks(stacks);
            this.selector.addChild(new MGuiButtonSolid(this.modularGui, "CANCEL_PICK", this.xPos + this.xSize - 51, this.yPos + this.ySize - 22, 40, 20, "Cancel").setListener((IMGuiListener)this).setId("CANCEL_PICK"));
            this.selector.initElement();
            this.modularGui.getManager().add((MGuiElementBase)this.selector, 2);
        }
        else if (element == this.clearStack) {
            this.stackIcon.setStack(new StackReference("null"));
            this.branch.initBranches();
            this.stackIcon.setToolTip(false);
            this.stackString.setText("");
        }
        else if (element.id.equals("CANCEL_PICK") && this.selector != null) {
            this.modularGui.getManager().remove((MGuiElementBase)this.selector);
        }
        else if (event.equals("SELECTOR_PICK")) {
            if (element instanceof MGuiStackIcon) {
                final StackReference reference = new StackReference(((MGuiStackIcon)element).getStack());
                this.stackIcon.setStack(reference);
                this.stackIcon.setToolTip(true);
                this.stackString.setText(reference.toString());
            }
            this.modularGui.getManager().remove((MGuiElementBase)this.selector);
        }
        else if (element instanceof MGuiButton && ((MGuiButton)element).buttonName.equals("COPY_ID")) {
            GuiScreen.func_146275_d(this.branch.branchID);
        }
        else if (element == this.okButton) {
            this.saveAndClose();
        }
        else if (element == this.cancelButton) {
            this.close();
        }
        else if (element == this.deleteButton) {
            this.setChildIDEnabled("CONFIRM_LABEL", true);
            this.confirmYes.setEnabled(true);
            this.confirmNo.setEnabled(true);
            this.deleteButton.setEnabled(false);
        }
        else if (element == this.confirmYes) {
            try {
                this.branch.parent.branchData.removeChild(this.branch.branchData);
                this.branch.parent.save();
                WikiDocManager.reload(true, true, true);
                if (this.branch.guiWiki.wikiDataTree.idToBranchMap.containsKey(this.branch.parent.branchID)) {
                    this.branch.guiWiki.wikiDataTree.setActiveBranch(this.branch.guiWiki.wikiDataTree.idToBranchMap.get(this.branch.parent.branchID));
                }
                this.close();
            }
            catch (final Exception e) {
                this.errorLabel.setDisplayString("Something went wrong while deleting the mod...\n\n" + e.getMessage() + "\n\nSee console for stack trace");
                e.printStackTrace();
            }
        }
        else if (element == this.confirmNo) {
            this.setChildIDEnabled("CONFIRM_LABEL", false);
            this.confirmYes.setEnabled(false);
            this.confirmNo.setEnabled(false);
            this.deleteButton.setEnabled(true);
        }
    }
    
    public void close() {
        ((MGuiList)this.parent).disableList = false;
        this.parent.removeChild((MGuiElementBase)this);
    }
    
    private void saveAndClose() {
        final Element data = this.branch.branchData;
        if (StringUtils.func_151246_b(this.stackString.getText())) {
            data.setAttribute("iconType", "off");
            data.removeAttribute("icon");
        }
        else {
            data.setAttribute("iconType", "stack");
            data.setAttribute("icon", this.stackString.getText());
        }
        if (this.branch.sortingWeight != Utils.parseInt(this.weightField.getText())) {
            data.setAttribute("sortingWeight", String.valueOf(Utils.parseInt(this.weightField.getText())));
        }
        data.setAttribute("name", this.nameField.getText());
        try {
            WikiDocManager.saveChanges(data.getOwnerDocument());
            this.close();
            WikiDocManager.reload(false, true, true);
            this.branch.guiWiki.wikiDataTree.reOpenLast();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
