// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.roles;

import noppes.npcs.client.gui.util.Insets;
import noppes.npcs.client.gui.util.GuiTexturedButton;
import java.util.Iterator;
import org.lwjgl.util.Point;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import noppes.npcs.client.gui.util.GuiViewScrollbar;
import noppes.npcs.client.gui.util.Sprite;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.roles.RoleBarterTrader;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.client.gui.util.GuiBarterOfferPane;
import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import noppes.npcs.client.gui.util.GuiNpcButtonYesNo;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.player.GuiNPCBarterTrader;
import net.minecraft.client.Minecraft;
import java.util.List;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import org.lwjgl.util.ReadableDimension;
import net.minecraft.inventory.Container;
import noppes.npcs.trade.TradeOffer;
import java.util.Optional;
import noppes.npcs.trade.TradeOfferBarter;
import java.util.function.Consumer;
import org.lwjgl.util.Rectangle;
import noppes.npcs.containers.ContainerNPCBarterTraderSetup;
import noppes.npcs.client.gui.util.Icon;
import noppes.npcs.client.gui.util.Texture;
import org.lwjgl.util.Dimension;
import noppes.npcs.client.gui.util.ITextfieldListener;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface2;

public class GuiNpcBarterTraderSetup extends GuiContainerNPCInterface2 implements ITextfieldListener
{
    private static final Dimension FRAME_DIM;
    private static final Texture TEXTURE_FRAME;
    private static final Texture TEXTURE_CONTAINER;
    private static final Icon BACKGROUND;
    private static final Icon CONTAINER;
    private static final Icon SELECTOR;
    private final ContainerNPCBarterTraderSetup container;
    private final GuiOfferList winOfferList;
    private final Rectangle rect;
    private final Rectangle winRect;
    private final Rectangle slotRect;
    private Consumer<TradeOfferBarter> consumer;
    private Optional<Integer> selectedSlot;
    private TradeOffer.SimpleItemMatcher[] matchers;
    private int cost;
    
    public GuiNpcBarterTraderSetup(final ContainerNPCBarterTraderSetup cont) {
        super(cont.getNpc(), cont);
        this.rect = new Rectangle();
        this.winRect = new Rectangle();
        this.slotRect = new Rectangle();
        this.consumer = null;
        this.selectedSlot = Optional.empty();
        this.matchers = null;
        this.cost = 0;
        this.container = cont;
        this.winOfferList = new GuiOfferList(cont);
        this.setBackground(null);
        this.setDefaeultBackground(null);
        this.rect.setSize((ReadableDimension)GuiNpcBarterTraderSetup.FRAME_DIM);
        this.field_146999_f = this.rect.getWidth();
        this.field_147000_g = this.rect.getHeight();
        this.slotRect.setSize(32, 32);
    }
    
    private void validate() {
        boolean result = false;
        for (int i = 0; i < 8; ++i) {
            if (!this.container.func_75139_a(0 + i).func_75211_c().func_190926_b()) {
                result = true;
                break;
            }
        }
        if (result) {
            result = false;
            for (int i = 0; i < 8; ++i) {
                if (!this.container.func_75139_a(8 + i).func_75211_c().func_190926_b()) {
                    result = true;
                    break;
                }
            }
        }
        this.getButton(0).setEnabled(result);
    }
    
    @Override
    public void func_73863_a(final int i, final int j, final float f) {
        if (this.consumer == null) {
            this.winOfferList.func_73863_a(i, j, f);
        }
        else {
            this.validate();
            super.func_73863_a(i, j, f);
        }
    }
    
    private void setSelectedSlot(final Integer slot) {
        final boolean exists = slot != null && this.container.func_75139_a((int)slot).func_75216_d();
        this.selectedSlot = Optional.ofNullable(exists ? slot : null);
        final TradeOffer.SimpleItemMatcher matcher = (exists && slot < 8) ? this.matchers[slot] : null;
        this.getLabel(2).enabled = exists;
        this.getButton(2).setVisible(exists);
        this.getButton(2).setEnabled(matcher != null);
        this.getButton(2).setDisplay((matcher != null && matcher.isIgnoreDamage()) ? 1 : 0);
        this.getLabel(3).enabled = exists;
        this.getButton(3).setVisible(exists);
        this.getButton(3).setEnabled(matcher != null);
        this.getButton(3).setDisplay((matcher != null && matcher.isIgnoreNBT()) ? 1 : 0);
    }
    
    public void setupOffer(final TradeOfferBarter offer, final Consumer<TradeOfferBarter> consumer) {
        if (offer == null) {
            Client.sendData(EnumPacketServer.BarterMarketCleanMaterials, -1);
            this.container.cleanMaterial(-1);
            this.cost = 0;
        }
        else {
            Client.sendData(EnumPacketServer.BarterMarketSetMaterials, TradeOfferBarter.writeToNBT(offer));
            this.cost = offer.getCost();
            this.container.setMaterials(offer);
        }
        this.consumer = consumer;
        this.matchers = new TradeOffer.SimpleItemMatcher[8];
        if (offer != null) {
            final List<TradeOffer.SimpleItemMaterial> materials = offer.getInMats();
            for (int i = 0; i < materials.size(); ++i) {
                this.matchers[i] = materials.get(i).getMatcher();
            }
        }
        this.getTextField(0).func_146180_a(Integer.toString(this.cost));
        this.setSelectedSlot(null);
        this.validate();
    }
    
    @Override
    public void func_146280_a(final Minecraft mc, final int width, final int height) {
        this.winOfferList.func_146280_a(mc, width, height);
        super.func_146280_a(mc, width, height);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.rect.setLocation(this.field_147003_i, this.field_147009_r);
        this.winRect.setSize((ReadableDimension)GuiNPCBarterTrader.DIM);
        this.winRect.setLocation(this.rect.getX() + 10, this.rect.getY() + 8);
        final GuiNpcButton saveBtn = new GuiNpcButton(0, 0, 0, "gui.barter_trader.offer.save");
        saveBtn.field_146120_f = 80;
        saveBtn.field_146128_h = this.winRect.getX() + (this.winRect.getWidth() - 165) / 2;
        saveBtn.field_146129_i = this.winRect.getY() + this.winRect.getHeight() + 5;
        this.addButton(saveBtn);
        final GuiNpcButton cancelBtn = new GuiNpcButton(1, 0, 0, "gui.barter_trader.offer.cancel");
        cancelBtn.field_146120_f = 80;
        cancelBtn.field_146128_h = this.winRect.getX() + (this.winRect.getWidth() - 165) / 2 + 85;
        cancelBtn.field_146129_i = this.winRect.getY() + this.winRect.getHeight() + 5;
        this.addButton(cancelBtn);
        final GuiNpcTextField textField = new GuiNpcTextField(0, (GuiScreen)this, this.winRect.getX() + 42, this.winRect.getY() + 52, 50, 16, "0");
        textField.func_146180_a(Integer.toString(this.cost));
        textField.numbersOnly = true;
        this.addTextField(textField);
        this.slotRect.setLocation(this.winRect.getX() + this.winRect.getWidth() + 10, this.winRect.getY());
        this.addLabel(new GuiNpcLabel(2, "gui.ignoreDamage", this.slotRect.getX(), this.slotRect.getY() + 35 + 5));
        this.addButton(new GuiNpcButtonYesNo(2, this.slotRect.getX() + 80, this.slotRect.getY() + 35, false));
        this.addLabel(new GuiNpcLabel(3, "gui.ignoreNBT", this.slotRect.getX(), this.slotRect.getY() + 35 + 27));
        this.addButton(new GuiNpcButtonYesNo(3, this.slotRect.getX() + 80, this.slotRect.getY() + 35 + 22, false));
        this.validate();
        this.setSelectedSlot(this.selectedSlot.orElse(null));
    }
    
    protected void func_184098_a(final Slot slotIn, int slotId, final int mouseButton, final ClickType type) {
        if (slotIn != null) {
            slotId = slotIn.field_75222_d;
        }
        if (slotId >= 0 && slotId < 16) {
            if (type == ClickType.PICKUP) {
                if (this.player.field_71071_by.func_70445_o().func_190926_b()) {
                    if (mouseButton == 0) {
                        this.setSelectedSlot(slotId);
                    }
                    else if (mouseButton == 1) {
                        Client.sendData(EnumPacketServer.BarterMarketCleanMaterials, slotId);
                        this.container.cleanMaterial(slotId);
                        this.setSelectedSlot(null);
                    }
                }
                else {
                    this.field_146297_k.field_71442_b.func_187098_a(this.field_147002_h.field_75152_c, slotId, mouseButton, ClickType.PICKUP, (EntityPlayer)this.field_146297_k.field_71439_g);
                    if (slotId < 8) {
                        this.matchers[slotId] = new TradeOffer.SimpleItemMatcher(false, false);
                    }
                    this.setSelectedSlot(slotId);
                }
            }
        }
        else {
            super.func_184098_a(slotIn, slotId, mouseButton, type);
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        if (guibutton.field_146127_k == 0 || guibutton.field_146127_k == 1) {
            TradeOfferBarter offer = null;
            if (guibutton.field_146127_k == 0) {
                this.validate();
                if (!guibutton.field_146124_l) {
                    return;
                }
                final TradeOfferBarter.Builder builder = TradeOfferBarter.builder();
                for (int i = 0; i < 8; ++i) {
                    final ItemStack stack = this.container.func_75139_a(0 + i).func_75211_c();
                    if (!stack.func_190926_b()) {
                        builder.inner(new TradeOffer.SimpleItemMaterial(stack.func_77946_l(), this.matchers[i]));
                    }
                }
                for (int i = 0; i < 8; ++i) {
                    final ItemStack stack = this.container.func_75139_a(8 + i).func_75211_c();
                    if (!stack.func_190926_b()) {
                        builder.outter(new TradeOffer.SimpleItemMaterial(stack.func_77946_l()));
                    }
                }
                builder.cost(this.cost);
                offer = builder.build();
            }
            this.consumer.accept(offer);
            this.consumer = null;
            this.setSelectedSlot(null);
        }
        else if (guibutton.field_146127_k == 2) {
            if (this.selectedSlot.isPresent() && this.selectedSlot.get() < 8) {
                TradeOffer.SimpleItemMatcher matcher = this.matchers[this.selectedSlot.get()];
                if (matcher != null) {
                    matcher = new TradeOffer.SimpleItemMatcher(((GuiNpcButtonYesNo)guibutton).getBoolean(), matcher.isIgnoreNBT());
                    this.matchers[this.selectedSlot.get()] = matcher;
                }
            }
        }
        else if (guibutton.field_146127_k == 3 && this.selectedSlot.isPresent() && this.selectedSlot.get() < 8) {
            TradeOffer.SimpleItemMatcher matcher = this.matchers[this.selectedSlot.get()];
            if (matcher != null) {
                matcher = new TradeOffer.SimpleItemMatcher(matcher.isIgnoreDamage(), ((GuiNpcButtonYesNo)guibutton).getBoolean());
                this.matchers[this.selectedSlot.get()] = matcher;
            }
        }
        super.func_146284_a(guibutton);
    }
    
    public void func_146274_d() throws IOException {
        if (this.consumer == null) {
            this.winOfferList.func_146274_d();
        }
        else {
            super.func_146274_d();
        }
    }
    
    public void func_146282_l() throws IOException {
        if (this.consumer == null) {
            this.winOfferList.func_146282_l();
        }
        else {
            super.func_146282_l();
        }
    }
    
    @Override
    protected void drawGuiBackground(final float partialTicks, final int mouseX, final int mouseY) {
        super.drawGuiBackground(partialTicks, mouseX, mouseY);
        GuiNpcBarterTraderSetup.BACKGROUND.draw(this.rect.getX(), this.rect.getY(), this.rect.getWidth(), this.rect.getHeight());
        GuiNpcBarterTraderSetup.CONTAINER.draw(this.winRect.getX(), this.winRect.getY(), this.winRect.getWidth(), this.winRect.getHeight());
        GuiBarterOfferPane.ICON_CURRENCY.draw(this.winRect.getX() + 96, this.winRect.getY() + 52, 16, 16);
        if (this.selectedSlot.isPresent()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)this.slotRect.getX(), (float)this.slotRect.getY(), 0.0f);
            GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
            RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            GlStateManager.func_179142_g();
            GlStateManager.func_179145_e();
            final ItemStack itemStack = this.container.func_75139_a((int)this.selectedSlot.get()).func_75211_c();
            this.field_146297_k.func_175599_af().func_180450_b(itemStack, 0, 0);
            this.field_146297_k.func_175599_af().func_180453_a(this.field_146297_k.field_71466_p, itemStack, 0, 0, (String)null);
            GlStateManager.func_179126_j();
            RenderHelper.func_74518_a();
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        super.func_146979_b(mouseX, mouseY);
        this.field_73735_i = 200.0f;
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        if (this.selectedSlot.isPresent()) {
            GlStateManager.func_179097_i();
            int slot = this.selectedSlot.get();
            final int y = 11;
            int x;
            if (slot < 8) {
                x = 41;
            }
            else {
                slot %= 8;
                x = 131;
            }
            GuiNpcBarterTraderSetup.SELECTOR.draw(this.winRect.getX() - this.field_147003_i + x + slot % 4 * 18 - 1, this.winRect.getY() - this.field_147009_r + y + slot / 4 * 18 - 1, 20, 20);
            GlStateManager.func_179126_j();
        }
        this.field_73735_i = 0.0f;
    }
    
    @Override
    public void unFocused(final GuiNpcTextField textField) {
        if (textField.func_175206_d() == 0) {
            this.cost = (textField.isInteger() ? Math.max(0, textField.getInteger()) : 0);
        }
    }
    
    @Override
    public void save() {
        final RoleBarterTrader role = this.container.getRole();
        role.setOffers(this.winOfferList.offers.toArray(new TradeOfferBarter[this.winOfferList.offers.size()]));
        Client.sendData(EnumPacketServer.RoleSave, role.writeToNBT(new NBTTagCompound()));
        Client.sendData(EnumPacketServer.TraderMarketSave, role.marketName, false);
    }
    
    private void moveCursor(int x, int y) {
        x = Math.round(this.field_146297_k.field_71443_c * (float)x / this.field_146294_l);
        y = Math.round(this.field_146297_k.field_71440_d * (1.0f - y / (float)(this.field_146295_m - 1)));
        Mouse.setCursorPosition(x, y);
    }
    
    static {
        FRAME_DIM = new Dimension(420, 208);
        TEXTURE_FRAME = Texture.of(new ResourceLocation("customnpcs", "textures/gui/barter_trader_setup.png"));
        TEXTURE_CONTAINER = Texture.of(new ResourceLocation("customnpcs", "textures/gui/barter_trader_container.png"));
        BACKGROUND = Icon.sprite(GuiNpcBarterTraderSetup.TEXTURE_FRAME, Sprite.region(512, 256, 0, 0, GuiNpcBarterTraderSetup.FRAME_DIM.getWidth(), GuiNpcBarterTraderSetup.FRAME_DIM.getHeight()));
        CONTAINER = Icon.sprite(GuiNpcBarterTraderSetup.TEXTURE_CONTAINER, Sprite.region(256, 256, 0, 0, GuiNPCBarterTrader.DIM.getWidth(), GuiNPCBarterTrader.DIM.getHeight()));
        SELECTOR = Icon.sprite(GuiNpcBarterTraderSetup.TEXTURE_CONTAINER, Sprite.region(256, 256, 0, 168, 20, 20));
    }
    
    private class GuiOfferList extends GuiContainerNPCInterface2 implements ITextfieldListener
    {
        private final Rectangle rect;
        private final Rectangle winRect;
        private final List<GuiBarterOfferPane> offerPanes;
        private final GuiViewScrollbar scrollbar;
        private final List<TradeOfferBarter> offers;
        
        public GuiOfferList(final ContainerNPCBarterTraderSetup cont) {
            super(cont.getNpc(), new Container() {
                public boolean func_75145_c(final EntityPlayer playerIn) {
                    return true;
                }
            });
            this.rect = new Rectangle();
            this.winRect = new Rectangle();
            this.setBackground(null);
            this.setDefaeultBackground(null);
            this.rect.setSize((ReadableDimension)GuiNpcBarterTraderSetup.FRAME_DIM);
            this.field_146999_f = this.rect.getWidth();
            this.field_147000_g = this.rect.getHeight();
            this.offers = Arrays.stream(cont.getOffers()).collect((Collector<? super TradeOfferBarter, ?, List<TradeOfferBarter>>)Collectors.toList());
            final int rows = 3;
            this.scrollbar = new GuiNPCBarterTrader.TexturedScrollbar(new GuiViewScrollbar.ViewLayout() {
                @Override
                public int getLength() {
                    return GuiOfferList.this.offers.size();
                }
                
                @Override
                public int getView() {
                    return rows;
                }
                
                @Override
                public void updateView() {
                    GuiOfferList.this.updateVisibleArea();
                }
            });
            this.offerPanes = new ArrayList<GuiBarterOfferPane>(rows);
            for (int i = 0; i < rows; ++i) {
                final GuiBarterOfferPane offerPane = new GuiBarterOfferPane();
                offerPane.setShowCostUnconditionally(true);
                this.offerPanes.add(offerPane);
            }
        }
        
        @Override
        public void close() {
            GuiNpcBarterTraderSetup.this.close();
        }
        
        @Override
        public void func_73866_w_() {
            super.func_73866_w_();
            this.rect.setLocation(this.field_147003_i, this.field_147009_r);
            this.winRect.setSize((ReadableDimension)GuiNPCBarterTrader.DIM);
            this.winRect.setLocation(this.rect.getX() + 10, this.rect.getY() + 8);
            this.scrollbar.getRect().setLocation(this.winRect.getX() + this.winRect.getWidth() - (this.scrollbar.getRect().getWidth() + 5) + 1, this.winRect.getY() + 5);
            final Point point = new Point(this.winRect.getX() + 3, this.winRect.getY() + 3);
            for (int i = 0; i < this.offerPanes.size(); ++i) {
                final GuiBarterOfferPane pane = this.offerPanes.get(i);
                pane.getRect().setLocation(point.getX(), point.getY());
                point.setY(point.getY() + pane.getRect().getHeight());
                int w = 44;
                int h = 12;
                this.addButton(new SpecificButton(i * 10 + 0, pane.getRect().getX() + (pane.getRect().getWidth() - w) / 2, pane.getRect().getY() + 27, w, h, "gui.barter_trader.list.edit"));
                this.addButton(new SpecificButton(i * 10 + 1, pane.getRect().getX() + (pane.getRect().getWidth() - w) / 2, pane.getRect().getY() + 40, w, h, "gui.barter_trader.list.delete"));
                w = 10;
                h = 14;
                this.addButton(new SpecificButton(i * 10 + 2, pane.getRect().getX() - 3, pane.getRect().getY() + pane.getRect().getHeight() / 2 - (h + 1), w, h, "gui.barter_trader.list.up"));
                this.addButton(new SpecificButton(i * 10 + 3, pane.getRect().getX() - 3, pane.getRect().getY() + pane.getRect().getHeight() / 2 + 1, w, h, "gui.barter_trader.list.down"));
            }
            final GuiNpcButton addBtn = new GuiNpcButton(100, 0, 0, "gui.barter_trader.list.add");
            addBtn.field_146128_h = this.winRect.getX() + (this.winRect.getWidth() - addBtn.field_146120_f) / 2;
            addBtn.field_146129_i = this.winRect.getY() + this.winRect.getHeight() + 5;
            this.addButton(addBtn);
            this.addLabel(new GuiNpcLabel(0, "role.marketname", this.winRect.getX() + this.winRect.getWidth() + 5, this.winRect.getY() + 0));
            this.addTextField(new GuiNpcTextField(0, (GuiScreen)this, this.winRect.getX() + this.winRect.getWidth() + 5, this.winRect.getY() + 10, 150, 20, GuiNpcBarterTraderSetup.this.container.getRole().marketName));
            this.scrollbar.init();
        }
        
        private void updateVisibleArea() {
            for (int i = 0; i < this.offerPanes.size(); ++i) {
                final GuiBarterOfferPane pane = this.offerPanes.get(i);
                final int offerIndex = this.scrollbar.getOffset() + i;
                final TradeOfferBarter offer = (offerIndex >= 0 && offerIndex < this.offers.size()) ? this.offers.get(offerIndex) : null;
                pane.setOffer(offer);
                for (int j = 0; j < 4; ++j) {
                    final GuiNpcButton btn = this.getButton(i * 10 + j);
                    if (btn != null) {
                        btn.setVisible(offer != null);
                    }
                    if (j == 2) {
                        btn.setEnabled(offerIndex > 0);
                    }
                    else if (j == 3) {
                        btn.setEnabled(offerIndex < this.offers.size() - 1);
                    }
                }
            }
        }
        
        @Override
        public void func_73876_c() {
            super.func_73876_c();
            this.offerPanes.forEach(GuiBarterOfferPane::update);
        }
        
        @Override
        protected void drawGuiBackground(final float partialTicks, final int mouseX, final int mouseY) {
            super.drawGuiBackground(partialTicks, mouseX, mouseY);
            GuiNpcBarterTraderSetup.BACKGROUND.draw(this.rect.getX(), this.rect.getY(), this.rect.getWidth(), this.rect.getHeight());
            GuiNPCBarterTrader.FRAME_BACKGROUND.draw(this.winRect.getX(), this.winRect.getY(), this.winRect.getWidth(), this.winRect.getHeight());
            this.scrollbar.draw(mouseX, mouseY, partialTicks);
            for (final GuiBarterOfferPane offerPane : this.offerPanes) {
                offerPane.draw(mouseX, mouseY, partialTicks);
            }
        }
        
        @Override
        protected void func_146979_b(final int mouseX, final int mouseY) {
            super.func_146979_b(mouseX, mouseY);
            this.field_73735_i = 200.0f;
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            this.field_73735_i = 0.0f;
            List<String> toolTip = null;
            for (final GuiBarterOfferPane offerPane : this.offerPanes) {
                toolTip = offerPane.getTooltips(mouseX, mouseY);
                if (toolTip != null) {
                    break;
                }
            }
            if (toolTip != null) {
                this.func_146283_a((List)toolTip, mouseX - this.field_147003_i, mouseY - this.field_147009_r);
            }
        }
        
        @Override
        protected void func_146284_a(final GuiButton guibutton) {
            if (guibutton.field_146127_k < 100) {
                final int idx = guibutton.field_146127_k / 10;
                if (idx >= 0 && idx < this.offerPanes.size()) {
                    final int offerIndex = this.scrollbar.getOffset() + idx;
                    final TradeOfferBarter offer = (offerIndex >= 0 && offerIndex < this.offers.size()) ? this.offers.get(offerIndex) : null;
                    if (offer != null) {
                        switch (guibutton.field_146127_k % 10) {
                            case 0: {
                                GuiNpcBarterTraderSetup.this.setupOffer(offer, out -> {
                                    if (out != null) {
                                        this.offers.set(offerIndex, out);
                                        this.updateVisibleArea();
                                    }
                                    return;
                                });
                                break;
                            }
                            case 1: {
                                this.offers.remove(offerIndex);
                                if (!this.scrollbar.setOffset(this.scrollbar.getOffset())) {
                                    this.updateVisibleArea();
                                    break;
                                }
                                break;
                            }
                            case 2: {
                                if (offerIndex > 0) {
                                    final TradeOfferBarter prevOffer = this.offers.get(offerIndex - 1);
                                    this.offers.set(offerIndex - 1, offer);
                                    this.offers.set(offerIndex, prevOffer);
                                    if (!this.scrollbar.setOffset(Math.min(this.scrollbar.getOffset(), offerIndex - 1))) {
                                        this.updateVisibleArea();
                                    }
                                    if (idx > 0) {
                                        GuiNpcBarterTraderSetup.this.moveCursor(this.mouseX, this.mouseY - this.offerPanes.get(idx).getRect().getHeight());
                                    }
                                    break;
                                }
                                break;
                            }
                            case 3: {
                                if (offerIndex >= this.offers.size() - 1) {
                                    break;
                                }
                                final TradeOfferBarter prevOffer = this.offers.get(offerIndex + 1);
                                this.offers.set(offerIndex + 1, offer);
                                this.offers.set(offerIndex, prevOffer);
                                if (!this.scrollbar.setOffset(Math.max(this.scrollbar.getOffset(), offerIndex - 1))) {
                                    this.updateVisibleArea();
                                }
                                if (idx < this.offerPanes.size() - 1) {
                                    GuiNpcBarterTraderSetup.this.moveCursor(this.mouseX, this.mouseY + this.offerPanes.get(idx).getRect().getHeight());
                                    break;
                                }
                                break;
                            }
                        }
                    }
                }
            }
            else if (guibutton.field_146127_k == 100) {
                final TradeOfferBarter offer;
                GuiNpcBarterTraderSetup.this.setupOffer(null, offer -> {
                    if (offer != null) {
                        this.offers.add(offer);
                        if (!this.scrollbar.setOffset(this.scrollbar.getLength())) {
                            this.updateVisibleArea();
                        }
                    }
                    return;
                });
            }
            super.func_146284_a(guibutton);
        }
        
        public void func_146274_d() throws IOException {
            super.func_146274_d();
            final int i = Mouse.getEventDWheel();
            if (i != 0) {
                this.scrollbar.setOffset(this.scrollbar.getOffset() - ((i > 0) ? 1 : -1));
            }
        }
        
        @Override
        protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
            this.scrollbar.handleMouseClicked(mouseX, mouseY, button);
            super.func_73864_a(mouseX, mouseY, button);
        }
        
        protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
            this.scrollbar.handleMouseReleased(mouseX, mouseY, state);
            super.func_146286_b(mouseX, mouseY, state);
        }
        
        @Override
        public void unFocused(final GuiNpcTextField guiNpcTextField) {
            if (guiNpcTextField.func_175206_d() == 0) {
                final String name = guiNpcTextField.func_146179_b();
                if (!name.equalsIgnoreCase(GuiNpcBarterTraderSetup.this.container.getRole().marketName)) {
                    GuiNpcBarterTraderSetup.this.container.getRole().marketName = name;
                    Client.sendData(EnumPacketServer.TraderMarketSave, name, true);
                }
            }
        }
        
        @Override
        public void save() {
        }
    }
    
    private static class SpecificButton extends GuiTexturedButton
    {
        private static final Dimension TEXTURE_DIM;
        private static final Insets TEXTURE_INSETS;
        private static final Icon[] ICONS;
        
        public SpecificButton(final int id, final int x, final int y, final int width, final int height, final String text) {
            super(id, x, y, width, height, text);
            for (int i = 0; i < SpecificButton.ICONS.length; ++i) {
                this.setIcon(i, SpecificButton.ICONS[i]);
            }
        }
        
        static {
            TEXTURE_DIM = new Dimension(92, 16);
            TEXTURE_INSETS = new Insets(2, 2, 3, 2);
            ICONS = new Icon[] { Icon.stretched(GuiNpcBarterTraderSetup.TEXTURE_FRAME, Sprite.region(512, 256, 420, 3 + SpecificButton.TEXTURE_DIM.getHeight() * 0, SpecificButton.TEXTURE_DIM.getWidth(), SpecificButton.TEXTURE_DIM.getHeight()), SpecificButton.TEXTURE_DIM, SpecificButton.TEXTURE_INSETS), Icon.stretched(GuiNpcBarterTraderSetup.TEXTURE_FRAME, Sprite.region(512, 256, 420, 3 + SpecificButton.TEXTURE_DIM.getHeight() * 1, SpecificButton.TEXTURE_DIM.getWidth(), SpecificButton.TEXTURE_DIM.getHeight()), SpecificButton.TEXTURE_DIM, SpecificButton.TEXTURE_INSETS), Icon.stretched(GuiNpcBarterTraderSetup.TEXTURE_FRAME, Sprite.region(512, 256, 420, 3 + SpecificButton.TEXTURE_DIM.getHeight() * 2, SpecificButton.TEXTURE_DIM.getWidth(), SpecificButton.TEXTURE_DIM.getHeight()), SpecificButton.TEXTURE_DIM, SpecificButton.TEXTURE_INSETS) };
        }
    }
}
