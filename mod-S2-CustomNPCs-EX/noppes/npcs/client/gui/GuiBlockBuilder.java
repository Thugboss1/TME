// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui;

import java.util.HashMap;
import java.util.Vector;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.client.NoppesUtil;
import net.minecraft.nbt.NBTTagList;
import java.util.List;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.block.state.IBlockState;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.gui.GuiYesNo;
import noppes.npcs.client.gui.util.SubGuiInterface;
import noppes.npcs.schematics.SchematicWrapper;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import net.minecraft.util.text.translation.I18n;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcButtonYesNo;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.schematics.ISchematic;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import noppes.npcs.blocks.tiles.TileBuilder;
import net.minecraft.client.gui.GuiYesNoCallback;
import noppes.npcs.client.gui.util.IScrollData;
import noppes.npcs.client.gui.util.ICustomScrollListener;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.GuiNPCInterface;

public class GuiBlockBuilder extends GuiNPCInterface implements IGuiData, ICustomScrollListener, IScrollData, GuiYesNoCallback
{
    private int x;
    private int y;
    private int z;
    private TileBuilder tile;
    private GuiCustomScroll scroll;
    private ISchematic selected;
    
    public GuiBlockBuilder(final int x, final int y, final int z) {
        this.selected = null;
        this.x = x;
        this.y = y;
        this.z = z;
        this.setBackground("menubg.png");
        this.xSize = 256;
        this.ySize = 216;
        this.closeOnEsc = true;
        this.tile = (TileBuilder)this.player.field_70170_p.func_175625_s(new BlockPos(x, y, z));
    }
    
    @Override
    public void initPacket() {
        Client.sendData(EnumPacketServer.SchematicsTile, this.x, this.y, this.z);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        if (this.scroll == null) {
            (this.scroll = new GuiCustomScroll(this, 0)).setSize(125, 208);
        }
        this.scroll.guiLeft = this.guiLeft + 4;
        this.scroll.guiTop = this.guiTop + 4;
        this.addScroll(this.scroll);
        if (this.selected != null) {
            int y = this.guiTop + 4;
            final int size = this.selected.getWidth() * this.selected.getHeight() * this.selected.getLength();
            this.addButton(new GuiNpcButtonYesNo(3, this.guiLeft + 200, y, TileBuilder.DrawPos != null && this.tile.func_174877_v().equals((Object)TileBuilder.DrawPos)));
            this.addLabel(new GuiNpcLabel(3, "schematic.preview", this.guiLeft + 130, y + 5));
            final int id = 0;
            final String string = I18n.func_74838_a("schematic.width") + ": " + this.selected.getWidth();
            final int x = this.guiLeft + 130;
            y += 21;
            this.addLabel(new GuiNpcLabel(id, string, x, y));
            final int id2 = 1;
            final String string2 = I18n.func_74838_a("schematic.length") + ": " + this.selected.getLength();
            final int x2 = this.guiLeft + 130;
            y += 11;
            this.addLabel(new GuiNpcLabel(id2, string2, x2, y));
            final int id3 = 2;
            final String string3 = I18n.func_74838_a("schematic.height") + ": " + this.selected.getHeight();
            final int x3 = this.guiLeft + 130;
            y += 11;
            this.addLabel(new GuiNpcLabel(id3, string3, x3, y));
            final int id4 = 4;
            final int x4 = this.guiLeft + 200;
            y += 14;
            this.addButton(new GuiNpcButtonYesNo(id4, x4, y, this.tile.enabled));
            this.addLabel(new GuiNpcLabel(4, I18n.func_74838_a("gui.enabled"), this.guiLeft + 130, y + 5));
            final int id5 = 7;
            final int x5 = this.guiLeft + 200;
            y += 22;
            this.addButton(new GuiNpcButtonYesNo(id5, x5, y, this.tile.finished));
            this.addLabel(new GuiNpcLabel(7, I18n.func_74838_a("gui.finished"), this.guiLeft + 130, y + 5));
            final int id6 = 8;
            final int x6 = this.guiLeft + 200;
            y += 22;
            this.addButton(new GuiNpcButtonYesNo(id6, x6, y, this.tile.started));
            this.addLabel(new GuiNpcLabel(8, I18n.func_74838_a("gui.started"), this.guiLeft + 130, y + 5));
            final int id7 = 9;
            final int i = this.guiLeft + 200;
            y += 22;
            this.addTextField(new GuiNpcTextField(id7, this, i, y, 50, 20, this.tile.yOffest + ""));
            this.addLabel(new GuiNpcLabel(9, I18n.func_74838_a("gui.yoffset"), this.guiLeft + 130, y + 5));
            this.getTextField(9).numbersOnly = true;
            this.getTextField(9).setMinMaxDefault(-10, 10, 0);
            final int j = 5;
            final int k = this.guiLeft + 200;
            y += 22;
            this.addButton(new GuiNpcButton(j, k, y, 50, 20, new String[] { "0", "90", "180", "270" }, this.tile.rotation));
            this.addLabel(new GuiNpcLabel(5, I18n.func_74838_a("movement.rotation"), this.guiLeft + 130, y + 5));
            final int l = 6;
            final int m = this.guiLeft + 130;
            y += 22;
            this.addButton(new GuiNpcButton(l, m, y, 120, 20, "availability.options"));
            final int i2 = 10;
            final int j2 = this.guiLeft + 130;
            y += 22;
            this.addButton(new GuiNpcButton(i2, j2, y, 120, 20, "schematic.instantBuild"));
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        if (guibutton.field_146127_k == 3) {
            final GuiNpcButtonYesNo button = (GuiNpcButtonYesNo)guibutton;
            if (button.getBoolean()) {
                TileBuilder.SetDrawPos(new BlockPos(this.x, this.y, this.z));
                this.tile.setDrawSchematic(new SchematicWrapper(this.selected));
            }
            else {
                TileBuilder.SetDrawPos(null);
                this.tile.setDrawSchematic(null);
            }
        }
        if (guibutton.field_146127_k == 4) {
            this.tile.enabled = ((GuiNpcButtonYesNo)guibutton).getBoolean();
        }
        if (guibutton.field_146127_k == 5) {
            this.tile.rotation = ((GuiNpcButton)guibutton).getValue();
            TileBuilder.Compiled = false;
        }
        if (guibutton.field_146127_k == 6) {
            this.setSubGui(new SubGuiNpcAvailability(this.tile.availability));
        }
        if (guibutton.field_146127_k == 7) {
            this.tile.finished = ((GuiNpcButtonYesNo)guibutton).getBoolean();
            Client.sendData(EnumPacketServer.SchematicsSet, this.x, this.y, this.z, this.scroll.getSelected());
        }
        if (guibutton.field_146127_k == 8) {
            this.tile.started = ((GuiNpcButtonYesNo)guibutton).getBoolean();
        }
        if (guibutton.field_146127_k == 10) {
            this.save();
            final GuiYesNo guiyesno = new GuiYesNo((GuiYesNoCallback)this, "", I18n.func_74838_a("schematic.instantBuildText"), 0);
            this.displayGuiScreen((GuiScreen)guiyesno);
        }
    }
    
    @Override
    public void save() {
        if (this.getTextField(9) != null) {
            this.tile.yOffest = this.getTextField(9).getInteger();
        }
        Client.sendData(EnumPacketServer.SchematicsTileSave, this.x, this.y, this.z, this.tile.writePartNBT(new NBTTagCompound()));
    }
    
    @Override
    public void setGuiData(final NBTTagCompound compound) {
        if (compound.func_74764_b("Width")) {
            final List<IBlockState> states = new ArrayList<IBlockState>();
            final NBTTagList list = compound.func_150295_c("Data", 10);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                states.add(NBTUtil.func_190008_d(list.func_150305_b(i)));
            }
            this.selected = new ISchematic() {
                @Override
                public short getWidth() {
                    return compound.func_74765_d("Width");
                }
                
                @Override
                public int getTileEntitySize() {
                    return 0;
                }
                
                @Override
                public NBTTagCompound getTileEntity(final int i) {
                    return null;
                }
                
                @Override
                public String getName() {
                    return compound.func_74779_i("SchematicName");
                }
                
                @Override
                public short getLength() {
                    return compound.func_74765_d("Length");
                }
                
                @Override
                public short getHeight() {
                    return compound.func_74765_d("Height");
                }
                
                @Override
                public IBlockState getBlockState(final int i) {
                    return states.get(i);
                }
                
                @Override
                public IBlockState getBlockState(final int x, final int y, final int z) {
                    return this.getBlockState((y * this.getLength() + z) * this.getWidth() + x);
                }
                
                @Override
                public NBTTagCompound getNBT() {
                    return null;
                }
            };
            if (TileBuilder.DrawPos != null && TileBuilder.DrawPos.equals((Object)this.tile.func_174877_v())) {
                final SchematicWrapper wrapper = new SchematicWrapper(this.selected);
                wrapper.rotation = this.tile.rotation;
                this.tile.setDrawSchematic(wrapper);
            }
            this.scroll.setSelected(this.selected.getName());
            this.scroll.scrollTo(this.selected.getName());
        }
        else {
            this.tile.readPartNBT(compound);
        }
        this.func_73866_w_();
    }
    
    public void func_73878_a(final boolean flag, final int i) {
        if (flag) {
            Client.sendData(EnumPacketServer.SchematicsBuild, this.x, this.y, this.z);
            this.close();
            this.selected = null;
        }
        else {
            NoppesUtil.openGUI((EntityPlayer)this.player, this);
        }
    }
    
    @Override
    public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll scroll) {
        if (!scroll.hasSelected()) {
            return;
        }
        if (this.selected != null) {
            this.getButton(3).setDisplay(0);
        }
        TileBuilder.SetDrawPos(null);
        this.tile.setDrawSchematic(null);
        Client.sendData(EnumPacketServer.SchematicsSet, this.x, this.y, this.z, scroll.getSelected());
    }
    
    @Override
    public void setData(final Vector<String> list, final HashMap<String, Integer> data) {
        this.scroll.setList(list);
        if (this.selected != null) {
            this.scroll.setSelected(this.selected.getName());
        }
        this.func_73866_w_();
    }
    
    @Override
    public void setSelected(final String selected) {
    }
    
    @Override
    public void scrollDoubleClicked(final String selection, final GuiCustomScroll scroll) {
    }
}
