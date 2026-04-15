// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.roles;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import noppes.npcs.client.gui.util.GuiNpcSlider;
import noppes.npcs.constants.EnumCompanionTalent;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.constants.EnumCompanionStage;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.client.gui.player.companion.GuiNpcCompanionTalents;
import java.util.List;
import noppes.npcs.roles.RoleCompanion;
import noppes.npcs.client.gui.util.ISliderListener;
import noppes.npcs.client.gui.util.ITextfieldListener;
import noppes.npcs.client.gui.util.GuiNPCInterface2;

public class GuiNpcCompanion extends GuiNPCInterface2 implements ITextfieldListener, ISliderListener
{
    private RoleCompanion role;
    private List<GuiNpcCompanionTalents.GuiTalent> talents;
    
    public GuiNpcCompanion(final EntityNPCInterface npc) {
        super(npc);
        this.talents = new ArrayList<GuiNpcCompanionTalents.GuiTalent>();
        this.role = (RoleCompanion)npc.roleInterface;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.talents = new ArrayList<GuiNpcCompanionTalents.GuiTalent>();
        int y = this.guiTop + 4;
        this.addButton(new GuiNpcButton(0, this.guiLeft + 70, y, 90, 20, new String[] { EnumCompanionStage.BABY.name, EnumCompanionStage.CHILD.name, EnumCompanionStage.TEEN.name, EnumCompanionStage.ADULT.name, EnumCompanionStage.FULLGROWN.name }, this.role.stage.ordinal()));
        this.addLabel(new GuiNpcLabel(0, "companion.stage", this.guiLeft + 4, y + 5));
        this.addButton(new GuiNpcButton(1, this.guiLeft + 162, y, 90, 20, "gui.update"));
        final int i = 2;
        final int j = this.guiLeft + 70;
        y += 22;
        this.addButton(new GuiNpcButton(i, j, y, 90, 20, new String[] { "gui.no", "gui.yes" }, (int)(this.role.canAge ? 1 : 0)));
        this.addLabel(new GuiNpcLabel(2, "companion.age", this.guiLeft + 4, y + 5));
        if (this.role.canAge) {
            this.addTextField(new GuiNpcTextField(2, this, this.guiLeft + 162, y, 140, 20, this.role.ticksActive + ""));
            this.getTextField(2).numbersOnly = true;
            this.getTextField(2).setMinMaxDefault(0, Integer.MAX_VALUE, 0);
        }
        final List<GuiNpcCompanionTalents.GuiTalent> talents = this.talents;
        final RoleCompanion role = this.role;
        final EnumCompanionTalent inventory = EnumCompanionTalent.INVENTORY;
        final int x = this.guiLeft + 4;
        y += 26;
        talents.add(new GuiNpcCompanionTalents.GuiTalent(role, inventory, x, y));
        this.addSlider(new GuiNpcSlider(this, 10, this.guiLeft + 30, y + 2, 100, 20, this.role.getExp(EnumCompanionTalent.INVENTORY) / 5000.0f));
        final List<GuiNpcCompanionTalents.GuiTalent> talents2 = this.talents;
        final RoleCompanion role2 = this.role;
        final EnumCompanionTalent armor = EnumCompanionTalent.ARMOR;
        final int x2 = this.guiLeft + 4;
        y += 26;
        talents2.add(new GuiNpcCompanionTalents.GuiTalent(role2, armor, x2, y));
        this.addSlider(new GuiNpcSlider(this, 11, this.guiLeft + 30, y + 2, 100, 20, this.role.getExp(EnumCompanionTalent.ARMOR) / 5000.0f));
        final List<GuiNpcCompanionTalents.GuiTalent> talents3 = this.talents;
        final RoleCompanion role3 = this.role;
        final EnumCompanionTalent sword = EnumCompanionTalent.SWORD;
        final int x3 = this.guiLeft + 4;
        y += 26;
        talents3.add(new GuiNpcCompanionTalents.GuiTalent(role3, sword, x3, y));
        this.addSlider(new GuiNpcSlider(this, 12, this.guiLeft + 30, y + 2, 100, 20, this.role.getExp(EnumCompanionTalent.SWORD) / 5000.0f));
        for (final GuiNpcCompanionTalents.GuiTalent gui : this.talents) {
            gui.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
        }
    }
    
    @Override
    public void buttonEvent(final GuiButton guibutton) {
        if (guibutton.field_146127_k == 0) {
            final GuiNpcButton button = (GuiNpcButton)guibutton;
            this.role.matureTo(EnumCompanionStage.values()[button.getValue()]);
            if (this.role.canAge) {
                this.role.ticksActive = this.role.stage.matureAge;
            }
            this.func_73866_w_();
        }
        if (guibutton.field_146127_k == 1) {
            Client.sendData(EnumPacketServer.RoleCompanionUpdate, this.role.stage.ordinal());
        }
        if (guibutton.field_146127_k == 2) {
            final GuiNpcButton button = (GuiNpcButton)guibutton;
            this.role.canAge = (button.getValue() == 1);
            this.func_73866_w_();
        }
    }
    
    @Override
    public void unFocused(final GuiNpcTextField textfield) {
        if (textfield.field_175208_g == 2) {
            this.role.ticksActive = textfield.getInteger();
        }
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        super.func_73863_a(i, j, f);
        for (final GuiNpcCompanionTalents.GuiTalent talent : new ArrayList(this.talents)) {
            talent.func_73863_a(i, j, f);
        }
    }
    
    @Override
    public void elementClicked() {
    }
    
    @Override
    public void save() {
        Client.sendData(EnumPacketServer.RoleSave, this.role.writeToNBT(new NBTTagCompound()));
    }
    
    @Override
    public void mouseDragged(final GuiNpcSlider slider) {
        if (slider.sliderValue <= 0.0f) {
            slider.setString("gui.disabled");
            this.role.talents.remove(EnumCompanionTalent.values()[slider.field_146127_k - 10]);
        }
        else {
            slider.field_146126_j = (int)(slider.sliderValue * 50.0f) * 100 + " exp";
            this.role.setExp(EnumCompanionTalent.values()[slider.field_146127_k - 10], (int)(slider.sliderValue * 50.0f) * 100);
        }
    }
    
    @Override
    public void mousePressed(final GuiNpcSlider slider) {
    }
    
    @Override
    public void mouseReleased(final GuiNpcSlider slider) {
    }
}
