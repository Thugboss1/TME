// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui;

import java.util.HashMap;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.client.gui.util.SubGuiInterface;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.client.gui.util.GuiNpcButton;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import noppes.npcs.controllers.data.Line;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.client.gui.select.GuiSoundSelection;
import noppes.npcs.controllers.data.Lines;
import noppes.npcs.client.gui.util.ISubGuiListener;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.GuiNPCInterface2;

public class GuiNPCLinesEdit extends GuiNPCInterface2 implements IGuiData, ISubGuiListener
{
    private Lines lines;
    private int selectedId;
    private GuiSoundSelection gui;
    
    public GuiNPCLinesEdit(final EntityNPCInterface npc, final Lines lines) {
        super(npc);
        this.selectedId = -1;
        this.lines = lines;
        Client.sendData(EnumPacketServer.MainmenuAdvancedGet, new Object[0]);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        for (int i = 0; i < 8; ++i) {
            String text = "";
            String sound = "";
            if (this.lines.lines.containsKey(i)) {
                final Line line = this.lines.lines.get(i);
                text = line.getText();
                sound = line.getSound();
            }
            this.addTextField(new GuiNpcTextField(i, this, this.field_146289_q, this.guiLeft + 4, this.guiTop + 4 + i * 24, 200, 20, text));
            this.addTextField(new GuiNpcTextField(i + 8, this, this.field_146289_q, this.guiLeft + 208, this.guiTop + 4 + i * 24, 146, 20, sound));
            this.addButton(new GuiNpcButton(i, this.guiLeft + 358, this.guiTop + 4 + i * 24, 60, 20, "mco.template.button.select"));
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        final GuiNpcButton button = (GuiNpcButton)guibutton;
        this.selectedId = button.field_146127_k + 8;
        this.setSubGui(new GuiSoundSelection(this.getTextField(this.selectedId).func_146179_b()));
    }
    
    @Override
    public void setGuiData(final NBTTagCompound compound) {
        this.npc.advanced.readToNBT(compound);
        this.func_73866_w_();
    }
    
    private void saveLines() {
        final HashMap<Integer, Line> lines = new HashMap<Integer, Line>();
        for (int i = 0; i < 8; ++i) {
            final GuiNpcTextField tf = this.getTextField(i);
            final GuiNpcTextField tf2 = this.getTextField(i + 8);
            if (!tf.isEmpty() || !tf2.isEmpty()) {
                final Line line = new Line();
                line.setText(tf.func_146179_b());
                line.setSound(tf2.func_146179_b());
                lines.put(i, line);
            }
        }
        this.lines.lines = lines;
    }
    
    @Override
    public void save() {
        this.saveLines();
        Client.sendData(EnumPacketServer.MainmenuAdvancedSave, this.npc.advanced.writeToNBT(new NBTTagCompound()));
    }
    
    @Override
    public void subGuiClosed(final SubGuiInterface subgui) {
        final GuiSoundSelection gss = (GuiSoundSelection)subgui;
        if (gss.selectedResource != null) {
            this.getTextField(this.selectedId).func_146180_a(gss.selectedResource.toString());
            this.saveLines();
            this.func_73866_w_();
        }
    }
}
