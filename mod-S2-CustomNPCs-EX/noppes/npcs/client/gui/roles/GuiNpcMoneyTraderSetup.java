// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.roles;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.text.translation.I18n;
import noppes.npcs.trade.TradeOffer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.item.ItemStack;
import noppes.npcs.client.gui.util.GuiNpcButtonYesNo;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.player.GuiNPCMoneyTrader;
import net.minecraft.inventory.Container;
import org.lwjgl.util.Rectangle;
import noppes.npcs.trade.TradeOfferFinance;
import noppes.npcs.containers.ContainerNPCMoneyTraderSetup;
import noppes.npcs.roles.RoleMoneyTrader;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.gui.util.ITextfieldListener;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface2;

public class GuiNpcMoneyTraderSetup extends GuiContainerNPCInterface2 implements ITextfieldListener
{
    private static final ResourceLocation TEXTURE;
    private RoleMoneyTrader role;
    private ContainerNPCMoneyTraderSetup container;
    private TradeOfferFinance.Type tab;
    private TradeOfferFinance offer;
    private int selected;
    private Rectangle areaOffer;
    private Rectangle areaOfferItem;
    
    public GuiNpcMoneyTraderSetup(final ContainerNPCMoneyTraderSetup cont) {
        super(cont.getNpc(), cont);
        this.offer = null;
        this.selected = -1;
        this.field_147000_g = 230;
        this.menuYOffset = 10;
        this.container = cont;
        this.role = (RoleMoneyTrader)cont.role;
        this.tab = TradeOfferFinance.Type.BUY;
        this.updateContainerContent();
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.setBackground("money_trader_setup.png");
        this.areaOffer = new Rectangle(this.field_147003_i + 172 - 3 + 40, this.field_147009_r + 25, 74, 125);
        this.areaOfferItem = new Rectangle(this.areaOffer.getX() + 19, this.field_147009_r + 32, 38, 38);
        this.addButton(new GuiNPCMoneyTrader.TabButton(0, this.field_147003_i + 10, this.field_147009_r + 25, TradeOfferFinance.Type.BUY));
        this.addButton(new GuiNPCMoneyTrader.TabButton(1, this.field_147003_i + 10, this.field_147009_r + 25 + 28, TradeOfferFinance.Type.SELL));
        final GuiNpcTextField textField = new GuiNpcTextField(0, (GuiScreen)this, this.areaOffer.getX() + 12, this.areaOffer.getY() + 90, 46, 16, "0");
        textField.numbersOnly = true;
        this.addTextField(textField);
        this.addLabel(new GuiNpcLabel(0, "gui.ignoreDamage", this.field_147003_i + 280, this.areaOfferItem.getY() + 35 + 5));
        this.addButton(new GuiNpcButtonYesNo(2, this.field_147003_i + 360, this.areaOfferItem.getY() + 35, false));
        this.addLabel(new GuiNpcLabel(1, "gui.ignoreNBT", this.field_147003_i + 280, this.areaOfferItem.getY() + 35 + 27));
        this.addButton(new GuiNpcButtonYesNo(3, this.field_147003_i + 360, this.areaOfferItem.getY() + 35 + 22, false));
        this.addLabel(new GuiNpcLabel(2, "role.marketname", textField.field_146209_f, this.field_147009_r + 190));
        this.addTextField(new GuiNpcTextField(1, (GuiScreen)this, textField.field_146209_f, this.field_147009_r + 200, 175, 20, this.role.marketName));
        ((GuiNPCMoneyTrader.TabButton)this.getButton(this.tab.ordinal())).setActive(true);
        this.updateComponents();
    }
    
    private void setTab(final TradeOfferFinance.Type type) {
        if (type != null && this.tab != type) {
            if (this.tab != null) {
                ((GuiNPCMoneyTrader.TabButton)this.getButton(this.tab.ordinal())).setActive(false);
                this.setOffer(-1);
            }
            this.tab = type;
            ((GuiNPCMoneyTrader.TabButton)this.getButton(this.tab.ordinal())).setActive(true);
            this.updateContainerContent();
        }
    }
    
    private void setOffer(final int index) {
        final TradeOfferFinance offer = (index == -1) ? null : this.container.getOffer(index, this.tab);
        if (this.offer != offer) {
            this.offer = offer;
            this.selected = ((offer == null) ? -1 : index);
            this.updateComponents();
        }
    }
    
    private void updateComponents() {
        if (this.offer != null) {
            this.getTextField(0).func_146189_e(true);
            this.getButton(2).setVisible(true);
            this.getButton(3).setVisible(true);
            this.getLabel(0).enabled = true;
            this.getLabel(1).enabled = true;
            this.getTextField(0).func_146180_a(Integer.toString(this.offer.getCost()));
            this.getButton(2).setDisplay(this.offer.getMaterial().getMatcher().isIgnoreDamage() ? 1 : 0);
            this.getButton(3).setDisplay(this.offer.getMaterial().getMatcher().isIgnoreNBT() ? 1 : 0);
        }
        else {
            this.getTextField(0).func_146189_e(false);
            this.getButton(2).setVisible(false);
            this.getButton(3).setVisible(false);
            this.getLabel(0).enabled = false;
            this.getLabel(1).enabled = false;
        }
    }
    
    private void updateContainerContent() {
        ContainerNPCMoneyTraderSetup.changeSlotUnconditionally = true;
        for (int i = 0; i < 54; ++i) {
            final TradeOfferFinance offer = this.container.getOffer(i, this.tab);
            this.container.func_75139_a(i).func_75215_d((offer == null) ? ItemStack.field_190927_a : offer.getMaterial().getIcon().func_77946_l());
        }
        ContainerNPCMoneyTraderSetup.changeSlotUnconditionally = false;
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        this.field_147009_r += 10;
        super.func_73863_a(i, j, f);
        this.field_147009_r -= 10;
    }
    
    public void func_146284_a(final GuiButton guibutton) {
        super.func_146284_a(guibutton);
        switch (guibutton.field_146127_k) {
            case 0: {
                this.setTab(TradeOfferFinance.Type.BUY);
                break;
            }
            case 1: {
                this.setTab(TradeOfferFinance.Type.SELL);
                break;
            }
            case 2: {
                this.setOffer(this.offer = new TradeOfferFinance(new TradeOffer.SimpleItemMaterial(this.offer.getMaterial().getIcon(), this.getButton(2).getValue() == 1, this.offer.getMaterial().getMatcher().isIgnoreNBT()), this.offer.getCost()), this.selected, this.tab);
                break;
            }
            case 3: {
                this.setOffer(this.offer = new TradeOfferFinance(new TradeOffer.SimpleItemMaterial(this.offer.getMaterial().getIcon(), this.offer.getMaterial().getMatcher().isIgnoreDamage(), this.getButton(3).getValue() == 1), this.offer.getCost()), this.selected, this.tab);
                break;
            }
        }
    }
    
    @Override
    protected void func_146976_a(final float f, final int i, final int j) {
        super.func_146976_a(f, i, j);
        this.field_146289_q.func_78276_b(I18n.func_74838_a((this.tab == TradeOfferFinance.Type.BUY) ? "gui.money_trader.tab.purchase" : "gui.money_trader.tab.sale"), this.field_147003_i + 46, this.field_147009_r + 6, -16777216);
        this.drawOffer();
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.field_73735_i = 200.0f;
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        if (this.selected != -1) {
            this.field_146297_k.field_71446_o.func_110577_a(GuiNpcMoneyTraderSetup.TEXTURE);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_73729_b(44 + 18 * (this.selected % 9), 25 + 18 * (this.selected / 9), 0, 220, 20, 20);
        }
        this.field_73735_i = 0.0f;
        if (this.offer != null && this.areaOfferItem.contains(mouseX, mouseY)) {
            this.func_146285_a(this.offer.getMaterial().getIcon(), mouseX - this.field_147003_i, mouseY - this.field_147009_r);
            RenderHelper.func_74520_c();
            return;
        }
        final ArrayList toolTip = new ArrayList();
        if (this.getButton(0).contains(mouseX, mouseY)) {
            toolTip.add(I18n.func_74838_a("gui.money_trader.tab.purchase"));
        }
        else if (this.getButton(1).contains(mouseX, mouseY)) {
            toolTip.add(I18n.func_74838_a("gui.money_trader.tab.sale"));
        }
        if (!toolTip.isEmpty()) {
            this.func_146283_a((List)toolTip, mouseX - this.field_147003_i, mouseY - this.field_147009_r);
            RenderHelper.func_74520_c();
        }
    }
    
    private void drawOffer() {
        if (this.offer != null) {
            this.field_146297_k.field_71446_o.func_110577_a(GuiNpcMoneyTraderSetup.TEXTURE);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_73729_b(this.areaOfferItem.getX(), this.areaOffer.getY() + 45, 172 + this.tab.ordinal() * 36, 125, 36, 45);
            RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            GlStateManager.func_179142_g();
            GlStateManager.func_179145_e();
            GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
            this.field_146296_j.func_180450_b(this.offer.getMaterial().getIcon(), (this.areaOffer.getX() + 22) / 2, (this.areaOffer.getY() + 9) / 2);
            this.field_146296_j.func_180453_a(this.field_146289_q, this.offer.getMaterial().getIcon(), (this.areaOffer.getX() + 22) / 2, (this.areaOffer.getY() + 9) / 2, (String)null);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            RenderHelper.func_74518_a();
        }
    }
    
    @Override
    public void save() {
        Client.sendData(EnumPacketServer.TraderMarketSave, this.role.marketName, false);
        Client.sendData(EnumPacketServer.RoleSave, this.role.writeToNBT(new NBTTagCompound()));
    }
    
    private void setOffer(final TradeOfferFinance offer, final int index, final TradeOfferFinance.Type type) {
        this.container.setOffer(offer, index, type);
        final NBTTagCompound nbtTagCompound = (offer == null) ? null : TradeOfferFinance.writeToNBT(offer);
        Client.sendData(EnumPacketServer.MoneyMarketOffer, index, type.ordinal(), nbtTagCompound != null, nbtTagCompound);
    }
    
    protected void func_184098_a(final Slot slotIn, int slotId, final int mouseButton, final ClickType type) {
        if (slotIn != null) {
            slotId = slotIn.field_75222_d;
        }
        if (slotId >= 0 && slotId < 54) {
            if (type == ClickType.PICKUP) {
                if (this.player.field_71071_by.func_70445_o().func_190926_b()) {
                    if (mouseButton == 0) {
                        this.setOffer(slotId);
                        return;
                    }
                    if (mouseButton == 1) {
                        this.setOffer(null, slotId, this.tab);
                        this.setOffer(-1);
                    }
                }
                else {
                    ContainerNPCMoneyTraderSetup.changeSlotUnconditionally = true;
                    this.field_146297_k.field_71442_b.func_187098_a(this.field_147002_h.field_75152_c, slotId, mouseButton, ClickType.PICKUP, (EntityPlayer)this.field_146297_k.field_71439_g);
                    this.setOffer(new TradeOfferFinance(new TradeOffer.SimpleItemMaterial(this.container.func_75139_a(slotId).func_75211_c(), false, false), 0), slotId, this.tab);
                    this.setOffer(slotId);
                    ContainerNPCMoneyTraderSetup.changeSlotUnconditionally = false;
                }
            }
            return;
        }
        super.func_184098_a(slotIn, slotId, mouseButton, type);
    }
    
    @Override
    public void unFocused(final GuiNpcTextField guiNpcTextField) {
        if (guiNpcTextField.func_175206_d() == 0 && guiNpcTextField.func_146176_q()) {
            int price = 0;
            try {
                price = Integer.parseInt(guiNpcTextField.func_146179_b());
            }
            catch (final Exception ex) {}
            this.setOffer(this.offer = new TradeOfferFinance(this.offer.getMaterial(), price), this.selected, this.tab);
        }
        else if (guiNpcTextField.func_175206_d() == 1) {
            final String name = guiNpcTextField.func_146179_b();
            if (!name.equalsIgnoreCase(this.role.marketName)) {
                this.role.marketName = name;
                Client.sendData(EnumPacketServer.TraderMarketSave, this.role.marketName, true);
            }
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("customnpcs", "textures/gui/money_trader.png");
    }
}
