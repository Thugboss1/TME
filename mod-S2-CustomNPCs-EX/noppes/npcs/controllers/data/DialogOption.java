// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.controllers.DialogController;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.handler.data.IDialogOption;

public class DialogOption implements IDialogOption
{
    public int dialogId;
    public String title;
    public int optionType;
    public int optionColor;
    public String command;
    public int slot;
    
    public DialogOption() {
        this.dialogId = -1;
        this.title = "Talk";
        this.optionType = 1;
        this.optionColor = 14737632;
        this.command = "";
        this.slot = -1;
    }
    
    public void readNBT(final NBTTagCompound compound) {
        if (compound == null) {
            return;
        }
        this.title = compound.func_74779_i("Title");
        this.dialogId = compound.func_74762_e("Dialog");
        this.optionColor = compound.func_74762_e("DialogColor");
        this.optionType = compound.func_74762_e("OptionType");
        this.command = compound.func_74779_i("DialogCommand");
        if (this.optionColor == 0) {
            this.optionColor = 14737632;
        }
    }
    
    public NBTTagCompound writeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("Title", this.title);
        compound.func_74768_a("OptionType", this.optionType);
        compound.func_74768_a("Dialog", this.dialogId);
        compound.func_74768_a("DialogColor", this.optionColor);
        compound.func_74778_a("DialogCommand", this.command);
        return compound;
    }
    
    public boolean hasDialog() {
        if (this.dialogId <= 0 || this.optionType != 1) {
            return false;
        }
        if (!DialogController.instance.hasDialog(this.dialogId)) {
            this.dialogId = -1;
            return false;
        }
        return true;
    }
    
    public Dialog getDialog() {
        if (!this.hasDialog()) {
            return null;
        }
        return DialogController.instance.dialogs.get(this.dialogId);
    }
    
    public boolean isAvailable(final EntityPlayer player) {
        if (this.optionType == 2) {
            return false;
        }
        if (this.optionType != 1) {
            return true;
        }
        final Dialog dialog = this.getDialog();
        return dialog != null && dialog.availability.isAvailable(player);
    }
    
    @Override
    public int getSlot() {
        return this.slot;
    }
    
    @Override
    public String getName() {
        return this.title;
    }
    
    @Override
    public int getType() {
        return this.optionType;
    }
}
