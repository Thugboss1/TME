// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import net.minecraft.client.Minecraft;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import noppes.npcs.trade.TradeOffer;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.util.EconomyHelper;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.translation.I18n;
import noppes.npcs.client.gui.util.GuiNpcButton;
import net.minecraft.inventory.Container;
import org.lwjgl.util.Rectangle;
import noppes.npcs.trade.TradeOfferFinance;
import noppes.npcs.containers.ContainerNPCMoneyTrader;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface;

public class GuiNPCMoneyTrader extends GuiContainerNPCInterface
{
    private static final ResourceLocation TEXTURE;
    private ContainerNPCMoneyTrader container;
    private TradeOfferFinance.Type tab;
    private TradeOfferFinance offer;
    private int selected;
    private Rectangle areaOffer;
    private Rectangle areaOfferItem;
    private OfferMessage message;
    
    public GuiNPCMoneyTrader(final ContainerNPCMoneyTrader cont) {
        super(cont.getNpc(), cont);
        this.offer = null;
        this.selected = -1;
        this.message = null;
        this.container = cont;
        this.closeOnEsc = true;
        this.field_147000_g = 220;
        this.field_146999_f = 172;
        this.title = "gui.money_trader.title";
        this.tab = TradeOfferFinance.Type.BUY;
        this.updateContainerContent();
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.areaOffer = new Rectangle(this.field_147003_i + this.field_146999_f - 3, this.field_147009_r + 15, 74, 125);
        this.areaOfferItem = new Rectangle(this.areaOffer.getX() + 19, this.field_147009_r + 22, 38, 38);
        this.addButton(new TabButton(0, this.field_147003_i - 30, this.field_147009_r + 15, TradeOfferFinance.Type.BUY));
        this.addButton(new TabButton(1, this.field_147003_i - 30, this.field_147009_r + 15 + 28, TradeOfferFinance.Type.SELL));
        this.addButton(new GuiNpcButton(2, this.field_147003_i + this.field_146999_f + 6, this.areaOffer.getY() + 96, 56, 20, ""));
        this.updateButton();
        ((TabButton)this.getButton(this.tab.ordinal())).setActive(true);
        this.getButton(2).setVisible(this.offer != null);
    }
    
    private void setTab(final TradeOfferFinance.Type type) {
        if (type != null && this.tab != type) {
            if (this.tab != null) {
                ((TabButton)this.getButton(this.tab.ordinal())).setActive(false);
                this.setOffer(-1);
            }
            this.tab = type;
            ((TabButton)this.getButton(this.tab.ordinal())).setActive(true);
            this.updateContainerContent();
        }
    }
    
    private void setOffer(final int index) {
        final TradeOfferFinance offer = (index == -1) ? null : this.container.getOffer(index, this.tab);
        if (this.offer != offer) {
            this.offer = offer;
            this.selected = ((offer == null) ? -1 : index);
            this.updateButton();
        }
    }
    
    private void updateButton() {
        final GuiNpcButton button = this.getButton(2);
        button.setDisplayText(I18n.func_74838_a((this.tab == TradeOfferFinance.Type.BUY) ? "gui.money_trader.button.buy" : "gui.money_trader.button.sell"));
        button.setVisible(this.offer != null);
    }
    
    private void updateContainerContent() {
        for (int i = 0; i < 54; ++i) {
            final TradeOfferFinance offer = this.container.getOffer(i, this.tab);
            ((ContainerNPCMoneyTrader.MutableSlot)this.container.func_75139_a(i)).setStack((offer == null) ? ItemStack.field_190927_a : offer.getMaterial().getIcon().func_77946_l());
        }
    }
    
    @Override
    protected void func_146976_a(final float f, final int i, final int j) {
        this.func_146270_b(0);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(GuiNPCMoneyTrader.TEXTURE);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        this.field_146289_q.func_78276_b(I18n.func_74838_a((this.tab == TradeOfferFinance.Type.BUY) ? "gui.money_trader.tab.purchase" : "gui.money_trader.tab.sale"), this.field_147003_i + 6, this.field_147009_r + 6, -16777216);
        this.drawOffer();
        if (this.message != null && this.message.getTimestamp() + 5000L >= System.currentTimeMillis()) {
            this.field_146289_q.func_78276_b("§l" + I18n.func_74838_a(this.message.getText()), this.field_147003_i + 5, this.field_147009_r + 127, this.message.getColor());
        }
        super.func_146976_a(f, i, j);
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.field_73735_i = 200.0f;
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        if (this.selected != -1) {
            this.field_146297_k.field_71446_o.func_110577_a(GuiNPCMoneyTrader.TEXTURE);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_73729_b(4 + 18 * (this.selected % 9), 15 + 18 * (this.selected / 9), 0, 220, 20, 20);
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
            this.field_146297_k.field_71446_o.func_110577_a(GuiNPCMoneyTrader.TEXTURE);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_73729_b(this.areaOffer.getX(), this.areaOffer.getY(), 172, 0, this.areaOffer.getWidth(), this.areaOffer.getHeight());
            this.func_73729_b(this.areaOffer.getX() + 19, this.areaOffer.getY() + 45, 172 + this.tab.ordinal() * 36, 125, 36, 45);
            RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            GlStateManager.func_179142_g();
            GlStateManager.func_179145_e();
            GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
            this.field_146296_j.func_180450_b(this.offer.getMaterial().getIcon(), (this.areaOffer.getX() + 22) / 2, (this.areaOffer.getY() + 9) / 2);
            this.field_146296_j.func_180453_a(this.field_146289_q, this.offer.getMaterial().getIcon(), (this.areaOffer.getX() + 22) / 2, (this.areaOffer.getY() + 9) / 2, (String)null);
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            final String price = Integer.toString(this.offer.getCost());
            this.field_146289_q.func_78276_b("§l" + price, this.areaOffer.getX() + 19 + Math.round((36.0f - this.field_146289_q.func_78256_a(price) * 1.1f) / 2.0f), this.areaOffer.getY() + 85, (this.tab == TradeOfferFinance.Type.SELL || EconomyHelper.getAccount(this.field_146297_k.field_71439_g.func_70005_c_()).getBalance() >= this.offer.getCost()) ? -16777216 : -65536);
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
            RenderHelper.func_74518_a();
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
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
                final TradeOffer.Result result = this.tab.prepare((EntityPlayer)this.field_146297_k.field_71439_g, this.offer);
                this.message = new OfferMessage(result.getMessage(), result.isSuccess() ? -16744690 : -65536);
                if (result.isSuccess()) {
                    result.apply();
                    Client.sendData(EnumPacketServer.MoneyMarketConfirm, this.tab.ordinal(), this.selected);
                    break;
                }
                break;
            }
        }
    }
    
    protected void func_184098_a(final Slot slotIn, int slotId, final int mouseButton, final ClickType type) {
        if (slotIn != null) {
            slotId = slotIn.field_75222_d;
        }
        if (slotId >= 0 && slotId < 54) {
            this.setOffer(slotId);
        }
        else if ((this.offer == null || !this.areaOffer.contains(this.mouseX, this.mouseY)) && !this.getButton(0).contains(this.mouseX, this.mouseY)) {
            if (!this.getButton(1).contains(this.mouseX, this.mouseY)) {
                this.field_146297_k.field_71442_b.func_187098_a(this.field_147002_h.field_75152_c, slotId, mouseButton, type, (EntityPlayer)this.field_146297_k.field_71439_g);
            }
        }
    }
    
    @Override
    public void save() {
    }
    
    static {
        TEXTURE = new ResourceLocation("customnpcs", "textures/gui/money_trader.png");
    }
    
    private static class OfferMessage
    {
        private final String text;
        private final long timestamp;
        private final int color;
        
        public OfferMessage(final String text, final int color) {
            this.text = text;
            this.color = color;
            this.timestamp = System.currentTimeMillis();
        }
        
        public long getTimestamp() {
            return this.timestamp;
        }
        
        public String getText() {
            return this.text;
        }
        
        public int getColor() {
            return this.color;
        }
    }
    
    public static class TabButton extends GuiNpcButton
    {
        private static final ResourceLocation TEXTURE;
        private final TradeOfferFinance.Type type;
        private boolean active;
        
        public TabButton(final int id, final int x, final int y, final TradeOfferFinance.Type type) {
            super(id, x, y, 33, 28, "");
            this.active = false;
            this.type = type;
        }
        
        public TradeOfferFinance.Type getType() {
            return this.type;
        }
        
        public boolean isActive() {
            return this.active;
        }
        
        public void setActive(final boolean active) {
            this.active = active;
        }
        
        public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
            if (this.field_146125_m) {
                mc.func_110434_K().func_110577_a(TabButton.TEXTURE);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
                final int k = this.func_146114_a(this.field_146123_n);
                GlStateManager.func_179147_l();
                GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
                if (this.active) {
                    this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 0, 33, 28);
                }
                else {
                    this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 28, 33, 28);
                }
                final float c = (this.active || k == 2) ? 1.0f : 0.8f;
                GlStateManager.func_179131_c(c, c, c, 1.0f);
                this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 56 + this.type.ordinal() * 28, 33, 28);
                this.func_146119_b(mc, mouseX, mouseY);
            }
        }
        
        static {
            TEXTURE = new ResourceLocation("customnpcs", "textures/gui/money_trader_tabs.png");
        }
    }
}
