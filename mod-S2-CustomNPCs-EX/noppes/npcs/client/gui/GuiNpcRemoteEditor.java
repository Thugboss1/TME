// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui;

import java.util.List;
import java.util.Vector;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraft.client.gui.GuiYesNo;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.client.NoppesUtil;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import java.util.HashMap;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import net.minecraft.client.gui.GuiYesNoCallback;
import noppes.npcs.client.gui.util.IScrollData;
import noppes.npcs.client.gui.util.GuiNPCInterface;

public class GuiNpcRemoteEditor extends GuiNPCInterface implements IScrollData, GuiYesNoCallback
{
    private GuiCustomScroll scroll;
    private HashMap<String, Integer> data;
    
    public GuiNpcRemoteEditor() {
        this.data = new HashMap<String, Integer>();
        this.xSize = 256;
        this.setBackground("menubg.png");
    }
    
    @Override
    public void initPacket() {
        Client.sendData(EnumPacketServer.RemoteNpcsGet, new Object[0]);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        if (this.scroll == null) {
            (this.scroll = new GuiCustomScroll(this, 0)).setSize(165, 208);
        }
        this.scroll.guiLeft = this.guiLeft + 4;
        this.scroll.guiTop = this.guiTop + 4;
        this.addScroll(this.scroll);
        final String title = I18n.func_74838_a("remote.title");
        final int x = (this.xSize - this.field_146289_q.func_78256_a(title)) / 2;
        this.addLabel(new GuiNpcLabel(0, title, this.guiLeft + x, this.guiTop - 8));
        this.addButton(new GuiNpcButton(0, this.guiLeft + 170, this.guiTop + 6, 82, 20, "selectServer.edit"));
        this.addButton(new GuiNpcButton(1, this.guiLeft + 170, this.guiTop + 28, 82, 20, "selectWorld.deleteButton"));
        this.addButton(new GuiNpcButton(2, this.guiLeft + 170, this.guiTop + 50, 82, 20, "remote.reset"));
        this.addButton(new GuiNpcButton(4, this.guiLeft + 170, this.guiTop + 72, 82, 20, "remote.tp"));
        this.addButton(new GuiNpcButton(5, this.guiLeft + 170, this.guiTop + 110, 82, 20, "remote.resetall"));
        this.addButton(new GuiNpcButton(3, this.guiLeft + 170, this.guiTop + 132, 82, 20, "remote.freeze"));
    }
    
    public void func_73878_a(final boolean flag, final int i) {
        if (flag) {
            Client.sendData(EnumPacketServer.RemoteDelete, this.data.get(this.scroll.getSelected()));
        }
        NoppesUtil.openGUI((EntityPlayer)this.player, this);
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        final int id = guibutton.field_146127_k;
        if (id == 3) {
            Client.sendData(EnumPacketServer.RemoteFreeze, new Object[0]);
        }
        if (id == 5) {
            for (final int ids : this.data.values()) {
                Client.sendData(EnumPacketServer.RemoteReset, ids);
                final Entity entity = this.player.field_70170_p.func_73045_a(ids);
                if (entity != null && entity instanceof EntityNPCInterface) {
                    ((EntityNPCInterface)entity).reset();
                }
            }
        }
        if (!this.data.containsKey(this.scroll.getSelected())) {
            return;
        }
        if (id == 0) {
            Client.sendData(EnumPacketServer.RemoteMainMenu, this.data.get(this.scroll.getSelected()));
        }
        if (id == 1) {
            final GuiYesNo guiyesno = new GuiYesNo((GuiYesNoCallback)this, "", I18n.func_74838_a("gui.deleteMessage"), 0);
            this.displayGuiScreen((GuiScreen)guiyesno);
        }
        if (id == 2) {
            Client.sendData(EnumPacketServer.RemoteReset, this.data.get(this.scroll.getSelected()));
            final Entity entity2 = this.player.field_70170_p.func_73045_a((int)this.data.get(this.scroll.getSelected()));
            if (entity2 != null && entity2 instanceof EntityNPCInterface) {
                ((EntityNPCInterface)entity2).reset();
            }
        }
        if (id == 4) {
            Client.sendData(EnumPacketServer.RemoteTpToNpc, this.data.get(this.scroll.getSelected()));
            this.close();
        }
    }
    
    @Override
    public void func_73864_a(final int i, final int j, final int k) {
        super.func_73864_a(i, j, k);
        this.scroll.func_73864_a(i, j, k);
    }
    
    @Override
    public void func_73869_a(final char c, final int i) {
        if (i == 1 || this.isInventoryKey(i)) {
            this.close();
        }
    }
    
    @Override
    public void save() {
    }
    
    @Override
    public void setData(final Vector<String> list, final HashMap<String, Integer> data) {
        this.scroll.setList(list);
        this.data = data;
    }
    
    @Override
    public void setSelected(final String selected) {
        this.getButton(3).setDisplayText(selected);
    }
}
