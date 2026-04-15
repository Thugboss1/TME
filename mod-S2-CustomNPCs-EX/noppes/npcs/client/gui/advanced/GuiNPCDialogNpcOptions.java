// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.advanced;

import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.client.gui.util.SubGuiInterface;
import noppes.npcs.client.gui.select.GuiDialogSelection;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.controllers.data.DialogOption;
import java.util.HashMap;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.GuiSelectionListener;
import noppes.npcs.client.gui.util.GuiNPCInterface2;

public class GuiNPCDialogNpcOptions extends GuiNPCInterface2 implements GuiSelectionListener, IGuiData
{
    private GuiScreen parent;
    private HashMap<Integer, DialogOption> data;
    private int selectedSlot;
    
    public GuiNPCDialogNpcOptions(final EntityNPCInterface npc, final GuiScreen parent) {
        super(npc);
        this.data = new HashMap<Integer, DialogOption>();
        this.parent = parent;
        this.drawDefaultBackground = true;
        Client.sendData(EnumPacketServer.DialogNpcGet, new Object[0]);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        for (int i = 0; i < 12; ++i) {
            final int offset = (i >= 6) ? 200 : 0;
            this.addButton(new GuiNpcButton(i + 20, this.guiLeft + 20 + offset, this.guiTop + 13 + i % 6 * 22, 20, 20, "X"));
            this.addLabel(new GuiNpcLabel(i, "" + i, this.guiLeft + 6 + offset, this.guiTop + 18 + i % 6 * 22));
            String title = "dialog.selectoption";
            if (this.data.containsKey(i)) {
                title = this.data.get(i).title;
            }
            this.addButton(new GuiNpcButton(i, this.guiLeft + 44 + offset, this.guiTop + 13 + i % 6 * 22, 140, 20, title));
        }
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        super.func_73863_a(i, j, f);
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        final int id = guibutton.field_146127_k;
        if (id >= 0 && id < 20) {
            this.selectedSlot = id;
            int dialogID = -1;
            if (this.data.containsKey(id)) {
                dialogID = this.data.get(id).dialogId;
            }
            this.setSubGui(new GuiDialogSelection(dialogID));
        }
        if (id >= 20 && id < 40) {
            final int slot = id - 20;
            this.data.remove(slot);
            Client.sendData(EnumPacketServer.DialogNpcRemove, slot);
            this.func_73866_w_();
        }
    }
    
    @Override
    public void save() {
    }
    
    @Override
    public void selected(final int id, final String name) {
        Client.sendData(EnumPacketServer.DialogNpcSet, this.selectedSlot, id);
    }
    
    @Override
    public void setGuiData(final NBTTagCompound compound) {
        final int pos = compound.func_74762_e("Position");
        final DialogOption dialog = new DialogOption();
        dialog.readNBT(compound);
        this.data.put(pos, dialog);
        this.func_73866_w_();
    }
}
