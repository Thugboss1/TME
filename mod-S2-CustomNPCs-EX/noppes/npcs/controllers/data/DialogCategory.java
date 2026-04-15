// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import java.util.Collection;
import java.util.ArrayList;
import noppes.npcs.api.handler.data.IDialog;
import java.util.List;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;
import noppes.npcs.api.handler.data.IDialogCategory;

public class DialogCategory implements IDialogCategory
{
    public int id;
    public String title;
    public HashMap<Integer, Dialog> dialogs;
    
    public DialogCategory() {
        this.id = -1;
        this.title = "";
        this.dialogs = new HashMap<Integer, Dialog>();
    }
    
    public void readNBT(final NBTTagCompound compound) {
        this.id = compound.func_74762_e("Slot");
        this.title = compound.func_74779_i("Title");
        final NBTTagList dialogsList = compound.func_150295_c("Dialogs", 10);
        if (dialogsList != null) {
            for (int ii = 0; ii < dialogsList.func_74745_c(); ++ii) {
                final Dialog dialog = new Dialog(this);
                final NBTTagCompound comp = dialogsList.func_150305_b(ii);
                dialog.readNBT(comp);
                dialog.id = comp.func_74762_e("DialogId");
                this.dialogs.put(dialog.id, dialog);
            }
        }
    }
    
    public NBTTagCompound writeNBT(final NBTTagCompound nbtfactions) {
        nbtfactions.func_74768_a("Slot", this.id);
        nbtfactions.func_74778_a("Title", this.title);
        final NBTTagList dialogs = new NBTTagList();
        for (final Dialog dialog : this.dialogs.values()) {
            dialogs.func_74742_a((NBTBase)dialog.writeToNBT(new NBTTagCompound()));
        }
        nbtfactions.func_74782_a("Dialogs", (NBTBase)dialogs);
        return nbtfactions;
    }
    
    @Override
    public List<IDialog> dialogs() {
        return new ArrayList<IDialog>(this.dialogs.values());
    }
    
    @Override
    public String getName() {
        return this.title;
    }
    
    @Override
    public IDialog create() {
        return new Dialog(this);
    }
}
