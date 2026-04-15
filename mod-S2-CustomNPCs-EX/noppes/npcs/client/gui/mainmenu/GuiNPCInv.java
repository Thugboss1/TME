// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.mainmenu;

import net.minecraft.util.text.translation.I18n;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.Slot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.client.gui.util.GuiNpcSlider;
import noppes.npcs.client.gui.util.GuiNpcButton;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.inventory.Container;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.containers.ContainerNPCInv;
import java.util.HashMap;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.ISliderListener;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface2;

public class GuiNPCInv extends GuiContainerNPCInterface2 implements ISliderListener, IGuiData
{
    private HashMap<Integer, Integer> chances;
    private ContainerNPCInv container;
    private ResourceLocation slot;
    
    public GuiNPCInv(final EntityNPCInterface npc, final ContainerNPCInv container) {
        super(npc, container, 3);
        this.chances = new HashMap<Integer, Integer>();
        this.setBackground("npcinv.png");
        this.container = container;
        this.field_147000_g = 200;
        this.slot = this.getResource("slot.png");
        Client.sendData(EnumPacketServer.MainmenuInvGet, new Object[0]);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addLabel(new GuiNpcLabel(0, "inv.minExp", this.field_147003_i + 118, this.field_147009_r + 18));
        this.addTextField(new GuiNpcTextField(0, (GuiScreen)this, this.field_146289_q, this.field_147003_i + 108, this.field_147009_r + 29, 60, 20, this.npc.inventory.getExpMin() + ""));
        this.getTextField(0).numbersOnly = true;
        this.getTextField(0).setMinMaxDefault(0, 32767, 0);
        this.addLabel(new GuiNpcLabel(1, "inv.maxExp", this.field_147003_i + 118, this.field_147009_r + 52));
        this.addTextField(new GuiNpcTextField(1, (GuiScreen)this, this.field_146289_q, this.field_147003_i + 108, this.field_147009_r + 63, 60, 20, this.npc.inventory.getExpMax() + ""));
        this.getTextField(1).numbersOnly = true;
        this.getTextField(1).setMinMaxDefault(0, 32767, 0);
        this.addButton(new GuiNpcButton(10, this.field_147003_i + 88, this.field_147009_r + 88, 80, 20, new String[] { "stats.normal", "inv.auto" }, this.npc.inventory.lootMode));
        this.addLabel(new GuiNpcLabel(2, "inv.npcInventory", this.field_147003_i + 191, this.field_147009_r + 5));
        this.addLabel(new GuiNpcLabel(3, "inv.inventory", this.field_147003_i + 8, this.field_147009_r + 101));
        for (int i = 0; i < 9; ++i) {
            int chance = 100;
            if (this.npc.inventory.dropchance.containsKey(i)) {
                chance = this.npc.inventory.dropchance.get(i);
            }
            if (chance <= 0 || chance > 100) {
                chance = 100;
            }
            this.chances.put(i, chance);
            final GuiNpcSlider slider = new GuiNpcSlider((GuiScreen)this, i, this.field_147003_i + 211, this.field_147009_r + 14 + i * 21, chance / 100.0f);
            this.addSlider(slider);
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        if (guibutton.field_146127_k == 10) {
            this.npc.inventory.lootMode = ((GuiNpcButton)guibutton).getValue();
        }
    }
    
    @Override
    protected void func_146976_a(final float f, final int i, final int j) {
        super.func_146976_a(f, i, j);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.slot);
        for (int id = 4; id <= 6; ++id) {
            final Slot slot = this.container.func_75139_a(id);
            if (slot.func_75216_d()) {
                this.func_73729_b(this.field_147003_i + slot.field_75223_e - 1, this.field_147009_r + slot.field_75221_f - 1, 0, 0, 18, 18);
            }
        }
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        final int showname = this.npc.display.getShowName();
        this.npc.display.setShowName(1);
        this.drawNpc(50, 84);
        this.npc.display.setShowName(showname);
        super.func_73863_a(i, j, f);
    }
    
    @Override
    public void save() {
        this.npc.inventory.dropchance = this.chances;
        this.npc.inventory.setExp(this.getTextField(0).getInteger(), this.getTextField(1).getInteger());
        Client.sendData(EnumPacketServer.MainmenuInvSave, this.npc.inventory.writeEntityToNBT(new NBTTagCompound()));
    }
    
    @Override
    public void setGuiData(final NBTTagCompound compound) {
        this.npc.inventory.readEntityFromNBT(compound);
        this.func_73866_w_();
    }
    
    @Override
    public void mouseDragged(final GuiNpcSlider guiNpcSlider) {
        guiNpcSlider.field_146126_j = I18n.func_74838_a("inv.dropChance") + ": " + (int)(guiNpcSlider.sliderValue * 100.0f) + "%";
    }
    
    @Override
    public void mousePressed(final GuiNpcSlider guiNpcSlider) {
    }
    
    @Override
    public void mouseReleased(final GuiNpcSlider guiNpcSlider) {
        this.chances.put(guiNpcSlider.field_146127_k, (int)(guiNpcSlider.sliderValue * 100.0f));
    }
}
