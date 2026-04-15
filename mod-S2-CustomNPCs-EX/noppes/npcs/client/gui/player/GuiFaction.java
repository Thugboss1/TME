// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import noppes.npcs.controllers.data.PlayerFactionData;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.client.CustomNpcResourceListener;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.renderer.GlStateManager;
import micdoodle8.mods.galacticraft.api.client.tabs.TabRegistry;
import micdoodle8.mods.galacticraft.api.client.tabs.InventoryTabFactions;
import noppes.npcs.NoppesUtilPlayer;
import noppes.npcs.constants.EnumPlayerPacket;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.gui.util.GuiButtonNextPage;
import noppes.npcs.controllers.data.Faction;
import java.util.ArrayList;
import noppes.npcs.client.gui.util.IGuiData;
import noppes.npcs.client.gui.util.GuiNPCInterface;

public class GuiFaction extends GuiNPCInterface implements IGuiData
{
    private int xSize;
    private int ySize;
    private int guiLeft;
    private int guiTop;
    private ArrayList<Faction> playerFactions;
    private int page;
    private int pages;
    private GuiButtonNextPage buttonNextPage;
    private GuiButtonNextPage buttonPreviousPage;
    private ResourceLocation indicator;
    
    public GuiFaction() {
        this.playerFactions = new ArrayList<Faction>();
        this.page = 0;
        this.pages = 1;
        this.xSize = 200;
        this.ySize = 195;
        this.drawDefaultBackground = false;
        this.title = "";
        NoppesUtilPlayer.sendData(EnumPlayerPacket.FactionsGet, new Object[0]);
        this.indicator = this.getResource("standardbg.png");
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        this.guiTop = (this.field_146295_m - this.ySize) / 2 + 12;
        TabRegistry.updateTabValues(this.guiLeft, this.guiTop + 8, InventoryTabFactions.class);
        TabRegistry.addTabsToList(this.field_146292_n);
        this.field_146292_n.add(this.buttonNextPage = new GuiButtonNextPage(1, this.guiLeft + this.xSize - 43, this.guiTop + 180, true));
        this.field_146292_n.add(this.buttonPreviousPage = new GuiButtonNextPage(2, this.guiLeft + 20, this.guiTop + 180, false));
        this.updateButtons();
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        this.func_146276_q_();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.indicator);
        this.func_73729_b(this.guiLeft, this.guiTop + 8, 0, 0, this.xSize, this.ySize);
        this.func_73729_b(this.guiLeft + 4, this.guiTop + 8, 56, 0, 200, this.ySize);
        if (this.playerFactions.isEmpty()) {
            final String noFaction = I18n.func_74838_a("faction.nostanding");
            this.field_146289_q.func_78276_b(noFaction, this.guiLeft + (this.xSize - this.field_146289_q.func_78256_a(noFaction)) / 2, this.guiTop + 80, CustomNpcResourceListener.DefaultTextColor);
        }
        else {
            this.renderScreen();
        }
        super.func_73863_a(i, j, f);
    }
    
    private void renderScreen() {
        int size = 5;
        if (this.playerFactions.size() % 5 != 0 && this.page == this.pages) {
            size = this.playerFactions.size() % 5;
        }
        for (int id = 0; id < size; ++id) {
            this.func_73730_a(this.guiLeft + 2, this.guiLeft + this.xSize, this.guiTop + 14 + id * 30, -16777216 + CustomNpcResourceListener.DefaultTextColor);
            final Faction faction = this.playerFactions.get((this.page - 1) * 5 + id);
            final String name = faction.name;
            String points = " : " + faction.defaultPoints;
            String standing = I18n.func_74838_a("faction.friendly");
            int color = 65280;
            if (faction.defaultPoints < faction.neutralPoints) {
                standing = I18n.func_74838_a("faction.unfriendly");
                color = 16711680;
                points = points + "/" + faction.neutralPoints;
            }
            else if (faction.defaultPoints < faction.friendlyPoints) {
                standing = I18n.func_74838_a("faction.neutral");
                color = 15924992;
                points = points + "/" + faction.friendlyPoints;
            }
            else {
                points += "/-";
            }
            this.field_146289_q.func_78276_b(name, this.guiLeft + (this.xSize - this.field_146289_q.func_78256_a(name)) / 2, this.guiTop + 19 + id * 30, faction.color);
            this.field_146289_q.func_78276_b(standing, this.field_146294_l / 2 - this.field_146289_q.func_78256_a(standing) - 1, this.guiTop + 33 + id * 30, color);
            this.field_146289_q.func_78276_b(points, this.field_146294_l / 2, this.guiTop + 33 + id * 30, CustomNpcResourceListener.DefaultTextColor);
        }
        this.func_73730_a(this.guiLeft + 2, this.guiLeft + this.xSize, this.guiTop + 14 + size * 30, -16777216 + CustomNpcResourceListener.DefaultTextColor);
        if (this.pages > 1) {
            final String s = this.page + "/" + this.pages;
            this.field_146289_q.func_78276_b(s, this.guiLeft + (this.xSize - this.field_146289_q.func_78256_a(s)) / 2, this.guiTop + 203, CustomNpcResourceListener.DefaultTextColor);
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        if (!(guibutton instanceof GuiButtonNextPage)) {
            return;
        }
        final int id = guibutton.field_146127_k;
        if (id == 1) {
            ++this.page;
        }
        if (id == 2) {
            --this.page;
        }
        this.updateButtons();
    }
    
    private void updateButtons() {
        this.buttonNextPage.setVisible(this.page < this.pages);
        this.buttonPreviousPage.setVisible(this.page > 1);
    }
    
    protected void drawGuiContainerBackgroundLayer(final float f, final int i, final int j) {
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
        this.playerFactions = new ArrayList<Faction>();
        final NBTTagList list = compound.func_150295_c("FactionList", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final Faction faction = new Faction();
            faction.readNBT(list.func_150305_b(i));
            this.playerFactions.add(faction);
        }
        final PlayerFactionData data = new PlayerFactionData();
        data.loadNBTData(compound);
        for (final int id : data.factionData.keySet()) {
            final int points = data.factionData.get(id);
            for (final Faction faction2 : this.playerFactions) {
                if (faction2.id == id) {
                    faction2.defaultPoints = points;
                }
            }
        }
        this.pages = (this.playerFactions.size() - 1) / 5;
        ++this.pages;
        this.page = 1;
        this.updateButtons();
    }
}
