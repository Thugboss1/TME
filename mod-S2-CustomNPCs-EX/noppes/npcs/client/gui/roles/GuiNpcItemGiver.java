// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.roles;

import java.util.List;
import noppes.npcs.client.Client;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.constants.EnumPacketServer;
import java.util.ArrayList;
import noppes.npcs.client.gui.util.SubGuiInterface;
import noppes.npcs.client.gui.SubGuiNpcAvailability;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import noppes.npcs.client.gui.util.GuiNpcButton;
import net.minecraft.inventory.Container;
import noppes.npcs.containers.ContainerNpcItemGiver;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.roles.JobItemGiver;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface2;

public class GuiNpcItemGiver extends GuiContainerNPCInterface2
{
    private JobItemGiver role;
    
    public GuiNpcItemGiver(final EntityNPCInterface npc, final ContainerNpcItemGiver container) {
        super(npc, container);
        this.field_147000_g = 200;
        this.role = (JobItemGiver)npc.jobInterface;
        this.setBackground("npcitemgiver.png");
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addButton(new GuiNpcButton(0, this.field_147003_i + 6, this.field_147009_r + 6, 140, 20, new String[] { "Random Item", "All Items", "Give Not Owned Items", "Give When Doesnt Own Any", "Chained" }, this.role.givingMethod));
        this.addButton(new GuiNpcButton(1, this.field_147003_i + 6, this.field_147009_r + 29, 140, 20, new String[] { "Timer", "Give Only Once", "Daily" }, this.role.cooldownType));
        this.addTextField(new GuiNpcTextField(0, (GuiScreen)this, this.field_146289_q, this.field_147003_i + 55, this.field_147009_r + 54, 90, 20, this.role.cooldown + ""));
        this.getTextField(0).numbersOnly = true;
        this.addLabel(new GuiNpcLabel(0, "Cooldown:", this.field_147003_i + 6, this.field_147009_r + 59));
        this.addLabel(new GuiNpcLabel(1, "Items to give", this.field_147003_i + 46, this.field_147009_r + 79));
        this.getTextField(0).numbersOnly = true;
        int i = 0;
        for (final String line : this.role.lines) {
            this.addTextField(new GuiNpcTextField(i + 1, (GuiScreen)this, this.field_146289_q, this.field_147003_i + 150, this.field_147009_r + 6 + i * 24, 236, 20, line));
            ++i;
        }
        while (i < 3) {
            this.addTextField(new GuiNpcTextField(i + 1, (GuiScreen)this, this.field_146289_q, this.field_147003_i + 150, this.field_147009_r + 6 + i * 24, 236, 20, ""));
            ++i;
        }
        this.getTextField(0).enabled = this.role.isOnTimer();
        this.getLabel(0).enabled = this.role.isOnTimer();
        this.addLabel(new GuiNpcLabel(4, "availability.options", this.field_147003_i + 180, this.field_147009_r + 101));
        this.addButton(new GuiNpcButton(4, this.field_147003_i + 280, this.field_147009_r + 96, 50, 20, "selectServer.edit"));
    }
    
    public void func_146284_a(final GuiButton guibutton) {
        final GuiNpcButton button = (GuiNpcButton)guibutton;
        if (button.field_146127_k == 0) {
            this.role.givingMethod = button.getValue();
        }
        if (button.field_146127_k == 1) {
            this.role.cooldownType = button.getValue();
            this.getTextField(0).enabled = this.role.isOnTimer();
            this.getLabel(0).enabled = this.role.isOnTimer();
        }
        if (button.field_146127_k == 4) {
            this.setSubGui(new SubGuiNpcAvailability(this.role.availability));
        }
    }
    
    @Override
    public void save() {
        final List<String> lines = new ArrayList<String>();
        for (int i = 1; i < 4; ++i) {
            final GuiNpcTextField tf = this.getTextField(i);
            if (!tf.isEmpty()) {
                lines.add(tf.func_146179_b());
            }
        }
        this.role.lines = lines;
        int cc = 10;
        if (!this.getTextField(0).isEmpty() && this.getTextField(0).isInteger()) {
            cc = this.getTextField(0).getInteger();
        }
        this.role.cooldown = cc;
        Client.sendData(EnumPacketServer.JobSave, this.role.writeToNBT(new NBTTagCompound()));
    }
}
