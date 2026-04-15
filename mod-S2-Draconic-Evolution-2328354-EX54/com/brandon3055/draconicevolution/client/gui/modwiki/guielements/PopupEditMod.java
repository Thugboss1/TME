// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.guielements;

import java.io.FileNotFoundException;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDocManager;
import java.io.File;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.EnumAlignment;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiLabel;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiButtonSolid;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiTextField;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchContent;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiPopUpDialog;

public class PopupEditMod extends MGuiPopUpDialog implements IMGuiListener
{
    private final TreeBranchContent branch;
    public MGuiTextField nameField;
    public MGuiButtonSolid okButton;
    public MGuiButtonSolid cancelButton;
    public MGuiButtonSolid deleteButton;
    public MGuiButtonSolid confirmYes;
    public MGuiButtonSolid confirmNo;
    public MGuiLabel errorLabel;
    
    public PopupEditMod(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize, final MGuiList parent, final TreeBranchContent branch) {
        super(modularGui, xPos, yPos, xSize, ySize, (MGuiElementBase)parent);
        this.branch = branch;
    }
    
    public void initElement() {
        int y = this.yPos + 2;
        final MGuiLabel label = new MGuiLabel(this.modularGui, this.xPos, y, this.xSize, 12, "Edit Name").setAlignment(EnumAlignment.LEFT);
        y += 12;
        this.addChild((MGuiElementBase)label);
        this.addChild((MGuiElementBase)(this.nameField = new MGuiTextField(this.modularGui, this.xPos + 2, y, this.xSize - 4, 16, this.modularGui.getMinecraft().field_71466_p)));
        this.nameField.setText(this.branch.branchName);
        y += 30;
        this.addChild((MGuiElementBase)(this.okButton = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "OK", this.xPos + 2, y, this.xSize / 2 - 2, 14, "OK").setColours(-16736256, -16777216, -1).setListener((IMGuiListener)this)));
        this.addChild((MGuiElementBase)(this.cancelButton = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "CANCEL", this.xPos + 1 + this.xSize / 2, y, this.xSize / 2 - 2, 14, "Cancel").setColours(-11517888, -16777216, -1).setListener((IMGuiListener)this)));
        this.addChild((MGuiElementBase)(this.deleteButton = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "DELETE", this.xPos + 1 + this.xSize / 2, this.yPos + this.ySize - 16, this.xSize / 2 - 2, 14, "Delete").setColours(-65536, -16777216, -1).setListener((IMGuiListener)this)));
        final MGuiLabel confirm = new MGuiLabel(this.modularGui, this.xPos, this.yPos + this.ySize - 30, this.xSize, 12, "Are You Sure?");
        confirm.id = "CONFIRM_LABEL";
        this.addChild((MGuiElementBase)confirm);
        this.setChildIDEnabled("CONFIRM_LABEL", false);
        this.addChild((MGuiElementBase)(this.confirmYes = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "DELETE_YES", this.xPos + 2, this.yPos + this.ySize - 16, this.xSize / 2 - 2, 14, "Yes").setColours(-65536, -16777216, -1).setListener((IMGuiListener)this)));
        this.addChild((MGuiElementBase)(this.confirmNo = (MGuiButtonSolid)new MGuiButtonSolid(this.modularGui, "DELETE_NO", this.xPos + 1 + this.xSize / 2, this.yPos + this.ySize - 16, this.xSize / 2 - 2, 14, "No").setColours(-65536, -16777216, -1).setListener((IMGuiListener)this)));
        this.confirmYes.setEnabled(false);
        this.confirmNo.setEnabled(false);
        this.addChild((MGuiElementBase)new MGuiLabel(this.modularGui, this.xPos, y, this.xSize, 100, "Mod ID can only be edited manually because its tied to every single branch. If you need to edit it I recommend opening the xml and Find&Replace modid: with newmodid:").setWrap(true));
        y += 80;
        this.addChild((MGuiElementBase)(this.errorLabel = new MGuiLabel(this.modularGui, this.xPos, y, this.xSize, 100, "").setWrap(true).setAlignment(EnumAlignment.LEFT).setTextColour(-65536)));
        this.errorLabel.setEnabled(true);
        super.initElement();
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.drawBorderedRect((double)this.xPos, (double)this.yPos, (double)this.xSize, (double)this.ySize, 1.0, -14540254, -5636096);
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        this.errorLabel.setEnabled(false);
        return this.isMouseOver(mouseX, mouseY);
    }
    
    public void onMGuiEvent(final String event, final MGuiElementBase element) {
        if (element == this.okButton) {
            try {
                this.editModBranch(this.nameField.getText(), false);
                this.close();
            }
            catch (final Exception e) {
                this.errorLabel.setEnabled(true);
                this.errorLabel.setDisplayString("Something went wrong while saving changes...\n\n" + e.getMessage() + "\n\nSee console for stack trace");
                e.printStackTrace();
            }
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
                this.editModBranch("", true);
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
    
    public void editModBranch(final String newName, final boolean delete) throws Exception {
        if (delete) {
            final File modXML = WikiDocManager.documentToFileMap.get(this.branch.branchData.getOwnerDocument());
            if (modXML == null || !modXML.exists()) {
                throw new FileNotFoundException("Could not find the file to delete... Maby hit the reload button and try again. If that fails delete the file manually.");
            }
            if (!modXML.delete()) {
                throw new Exception("For some reason the file return false when deleting meaning it did not delete. Not sure why. Maby try deleting it manually");
            }
            WikiDocManager.reload(true, true, true);
        }
        else if (!this.branch.branchName.equals(newName)) {
            this.branch.branchName = newName;
            this.branch.branchData.setAttribute("modName", this.branch.branchName);
            WikiDocManager.saveChanges(this.branch.branchData.getOwnerDocument());
            WikiDocManager.reload(true, true, true);
        }
    }
}
