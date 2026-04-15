// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.blocks.tiles.TileCopy;
import noppes.npcs.client.gui.util.ITextfieldListener;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.GuiNPCInterface;

public class GuiBlockCopy extends GuiNPCInterface implements IGuiData, ITextfieldListener
{
    private int x;
    private int y;
    private int z;
    private TileCopy tile;
    
    public GuiBlockCopy(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.setBackground("menubg.png");
        this.xSize = 256;
        this.ySize = 216;
        this.closeOnEsc = true;
        this.tile = (TileCopy)this.player.field_70170_p.func_175625_s(new BlockPos(x, y, z));
        Client.sendData(EnumPacketServer.GetTileEntity, x, y, z);
    }
    
    @Override
    public void initPacket() {
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        int y = this.guiTop + 4;
        this.addTextField(new GuiNpcTextField(0, this, this.guiLeft + 104, y, 50, 20, this.tile.height + ""));
        this.addLabel(new GuiNpcLabel(0, "schematic.height", this.guiLeft + 5, y + 5));
        this.getTextField(0).numbersOnly = true;
        this.getTextField(0).setMinMaxDefault(0, 100, 10);
        final int id = 1;
        final int i = this.guiLeft + 104;
        y += 23;
        this.addTextField(new GuiNpcTextField(id, this, i, y, 50, 20, this.tile.width + ""));
        this.addLabel(new GuiNpcLabel(1, "schematic.width", this.guiLeft + 5, y + 5));
        this.getTextField(1).numbersOnly = true;
        this.getTextField(1).setMinMaxDefault(0, 100, 10);
        final int id2 = 2;
        final int j = this.guiLeft + 104;
        y += 23;
        this.addTextField(new GuiNpcTextField(id2, this, j, y, 50, 20, this.tile.length + ""));
        this.addLabel(new GuiNpcLabel(2, "schematic.length", this.guiLeft + 5, y + 5));
        this.getTextField(2).numbersOnly = true;
        this.getTextField(2).setMinMaxDefault(0, 100, 10);
        final int id3 = 5;
        final int k = this.guiLeft + 104;
        y += 23;
        this.addTextField(new GuiNpcTextField(id3, this, k, y, 100, 20, ""));
        this.addLabel(new GuiNpcLabel(5, "gui.name", this.guiLeft + 5, y + 5));
        final int l = 6;
        final int m = this.guiLeft + 5;
        y += 23;
        this.addButton(new GuiNpcButton(l, m, y, 200, 20, 0, new String[] { "copy.schematic", "copy.blueprint" }));
        final int i2 = 0;
        final int j2 = this.guiLeft + 5;
        y += 30;
        this.addButton(new GuiNpcButton(i2, j2, y, 60, 20, "gui.save"));
        this.addButton(new GuiNpcButton(1, this.guiLeft + 67, y, 60, 20, "gui.cancel"));
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        if (guibutton.field_146127_k == 0) {
            final NBTTagCompound compound = new NBTTagCompound();
            this.tile.func_189515_b(compound);
            Client.sendData(EnumPacketServer.SchematicStore, this.getTextField(5).func_146179_b(), this.getButton(6).getValue(), compound);
            this.close();
        }
        if (guibutton.field_146127_k == 1) {
            this.close();
        }
    }
    
    @Override
    public void save() {
        final NBTTagCompound compound = new NBTTagCompound();
        this.tile.func_189515_b(compound);
        Client.sendData(EnumPacketServer.SaveTileEntity, compound);
    }
    
    @Override
    public void setGuiData(final NBTTagCompound compound) {
        this.tile.func_145839_a(compound);
        this.func_73866_w_();
    }
    
    @Override
    public void unFocused(final GuiNpcTextField textfield) {
        if (textfield.field_175208_g == 0) {
            this.tile.height = (short)textfield.getInteger();
        }
        if (textfield.field_175208_g == 1) {
            this.tile.width = (short)textfield.getInteger();
        }
        if (textfield.field_175208_g == 2) {
            this.tile.length = (short)textfield.getInteger();
        }
    }
}
