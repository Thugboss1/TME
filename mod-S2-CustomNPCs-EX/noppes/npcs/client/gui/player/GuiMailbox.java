// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.client.NoppesUtil;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.NoppesUtilPlayer;
import noppes.npcs.constants.EnumPlayerPacket;
import noppes.npcs.controllers.data.PlayerMail;
import noppes.npcs.controllers.data.PlayerMailData;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import net.minecraft.client.gui.GuiYesNoCallback;
import noppes.npcs.client.gui.util.ICustomScrollListener;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.GuiNPCInterface;

public class GuiMailbox extends GuiNPCInterface implements IGuiData, ICustomScrollListener, GuiYesNoCallback
{
    private GuiCustomScroll scroll;
    private PlayerMailData data;
    private PlayerMail selected;
    
    public GuiMailbox() {
        this.xSize = 256;
        this.setBackground("menubg.png");
        NoppesUtilPlayer.sendData(EnumPlayerPacket.MailGet, new Object[0]);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        if (this.scroll == null) {
            (this.scroll = new GuiCustomScroll(this, 0)).setSize(165, 186);
        }
        this.scroll.guiLeft = this.guiLeft + 4;
        this.scroll.guiTop = this.guiTop + 4;
        this.addScroll(this.scroll);
        final String title = I18n.func_74838_a("mailbox.name");
        final int x = (this.xSize - this.field_146289_q.func_78256_a(title)) / 2;
        this.addLabel(new GuiNpcLabel(0, title, this.guiLeft + x, this.guiTop - 8));
        if (this.selected != null) {
            this.addLabel(new GuiNpcLabel(3, I18n.func_74838_a("mailbox.sender") + ":", this.guiLeft + 170, this.guiTop + 6));
            this.addLabel(new GuiNpcLabel(1, this.selected.sender, this.guiLeft + 174, this.guiTop + 18));
            this.addLabel(new GuiNpcLabel(2, I18n.func_74837_a("mailbox.timesend", new Object[] { this.getTimePast() }), this.guiLeft + 174, this.guiTop + 30));
        }
        this.addButton(new GuiNpcButton(0, this.guiLeft + 4, this.guiTop + 192, 82, 20, "mailbox.read"));
        this.addButton(new GuiNpcButton(1, this.guiLeft + 88, this.guiTop + 192, 82, 20, "selectWorld.deleteButton"));
        this.getButton(1).setEnabled(this.selected != null);
    }
    
    private String getTimePast() {
        if (this.selected.timePast > 86400000L) {
            final int days = (int)(this.selected.timePast / 86400000L);
            if (days == 1) {
                return days + " " + I18n.func_74838_a("mailbox.day");
            }
            return days + " " + I18n.func_74838_a("mailbox.days");
        }
        else if (this.selected.timePast > 3600000L) {
            final int hours = (int)(this.selected.timePast / 3600000L);
            if (hours == 1) {
                return hours + " " + I18n.func_74838_a("mailbox.hour");
            }
            return hours + " " + I18n.func_74838_a("mailbox.hours");
        }
        else {
            final int minutes = (int)(this.selected.timePast / 60000L);
            if (minutes == 1) {
                return minutes + " " + I18n.func_74838_a("mailbox.minutes");
            }
            return minutes + " " + I18n.func_74838_a("mailbox.minutes");
        }
    }
    
    public void func_73878_a(final boolean flag, final int i) {
        if (flag && this.selected != null) {
            NoppesUtilPlayer.sendData(EnumPlayerPacket.MailDelete, this.selected.time, this.selected.sender);
            this.selected = null;
        }
        NoppesUtil.openGUI((EntityPlayer)this.player, this);
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        final int id = guibutton.field_146127_k;
        if (this.scroll.selected < 0) {
            return;
        }
        if (id == 0) {
            GuiMailmanWrite.parent = this;
            GuiMailmanWrite.mail = this.selected;
            NoppesUtilPlayer.sendData(EnumPlayerPacket.MailboxOpenMail, this.selected.time, this.selected.sender);
            this.selected = null;
            this.scroll.selected = -1;
        }
        if (id == 1) {
            final GuiYesNo guiyesno = new GuiYesNo((GuiYesNoCallback)this, "", I18n.func_74838_a("gui.deleteMessage"), 0);
            this.displayGuiScreen((GuiScreen)guiyesno);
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
    public void setGuiData(final NBTTagCompound compound) {
        final PlayerMailData data = new PlayerMailData();
        data.loadNBTData(compound);
        final List<String> list = new ArrayList<String>();
        Collections.sort(data.playermail, (o1, o2) -> {
            if (o1.time == o2.time) {
                return 0;
            }
            else {
                return (o1.time > o2.time) ? -1 : 1;
            }
        });
        for (final PlayerMail mail : data.playermail) {
            list.add(mail.subject);
        }
        this.data = data;
        this.scroll.clear();
        this.selected = null;
        this.scroll.setUnsortedList(list);
    }
    
    @Override
    public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll guiCustomScroll) {
        this.selected = this.data.playermail.get(guiCustomScroll.selected);
        this.func_73866_w_();
        if (this.selected != null && !this.selected.beenRead) {
            this.selected.beenRead = true;
            NoppesUtilPlayer.sendData(EnumPlayerPacket.MailRead, this.selected.time, this.selected.sender);
        }
    }
    
    @Override
    public void scrollDoubleClicked(final String selection, final GuiCustomScroll scroll) {
    }
}
