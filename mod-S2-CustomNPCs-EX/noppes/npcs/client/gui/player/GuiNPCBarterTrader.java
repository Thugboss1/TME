// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import noppes.npcs.client.gui.util.GuiTexturedButton;
import net.minecraft.client.gui.FontRenderer;
import noppes.npcs.client.gui.util.Color;
import noppes.npcs.client.gui.util.RenderUtils;
import net.minecraft.client.Minecraft;
import noppes.npcs.client.gui.util.Insets;
import noppes.npcs.client.gui.util.GuiComp;
import noppes.npcs.client.gui.util.Sprite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import java.io.IOException;
import org.lwjgl.input.Mouse;
import noppes.npcs.trade.TradeOffer;
import noppes.npcs.client.Client;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.util.Point;
import noppes.npcs.trade.TradeOfferBarter;
import org.lwjgl.util.ReadableDimension;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import noppes.npcs.containers.ContainerNPCBarterTrader;
import noppes.npcs.client.gui.util.GuiViewScrollbar;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiBarterOfferPane;
import org.lwjgl.util.Rectangle;
import java.util.List;
import noppes.npcs.client.gui.util.Icon;
import noppes.npcs.client.gui.util.Texture;
import org.lwjgl.util.Dimension;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface;

public class GuiNPCBarterTrader extends GuiContainerNPCInterface
{
    public static final Dimension DIM;
    public static final Texture TEXTURE;
    public static final Icon FRAME_BACKGROUND;
    private final List<Reference> offerReferences;
    private final Rectangle rect;
    private final List<GuiBarterOfferPane> offerPanes;
    private final List<GuiNpcButton> acceptBtns;
    private final GuiViewScrollbar scrollbar;
    private final GuiActionLogger actionLogger;
    
    public GuiNPCBarterTrader(final ContainerNPCBarterTrader cont) {
        super(cont.getNpc(), cont);
        this.rect = new Rectangle();
        this.title = "gui.barter_trader.title";
        this.closeOnEsc = true;
        final TradeOfferBarter[] offers = cont.getOffers();
        this.offerReferences = new ArrayList<Reference>();
        for (int i = 0; i < offers.length; ++i) {
            final TradeOfferBarter offer = offers[i];
            this.offerReferences.add(new Reference(offer, i));
        }
        final int rows = 3;
        this.rect.setSize((ReadableDimension)GuiNPCBarterTrader.DIM);
        this.field_147000_g = this.rect.getHeight();
        this.field_146999_f = this.rect.getWidth();
        this.scrollbar = new TexturedScrollbar(new GuiViewScrollbar.ViewLayout() {
            @Override
            public int getLength() {
                return GuiNPCBarterTrader.this.offerReferences.size();
            }
            
            @Override
            public int getView() {
                return rows;
            }
            
            @Override
            public void updateView() {
                GuiNPCBarterTrader.this.updateVisibleArea();
            }
        });
        this.offerPanes = new ArrayList<GuiBarterOfferPane>(rows);
        this.acceptBtns = new ArrayList<GuiNpcButton>(rows);
        for (int j = 0; j < rows; ++j) {
            final GuiBarterOfferPane offerPane = new GuiBarterOfferPane();
            this.offerPanes.add(offerPane);
            this.acceptBtns.add(new ExchangeButton(j));
        }
        this.actionLogger = new GuiActionLogger(5);
        this.actionLogger.getRect().setSize(this.rect.getWidth(), 10);
    }
    
    @Override
    public void func_73876_c() {
        super.func_73876_c();
        this.offerPanes.forEach(GuiBarterOfferPane::update);
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.rect.setLocation((this.field_146294_l - this.rect.getWidth()) / 2, (this.field_146295_m - (this.rect.getHeight() + 20)) / 2);
        this.field_147003_i = this.rect.getX();
        this.field_147009_r = this.rect.getY();
        this.scrollbar.getRect().setLocation(this.rect.getX() + this.rect.getWidth() - (this.scrollbar.getRect().getWidth() + 5) + 1, this.rect.getY() + 5);
        this.actionLogger.getRect().setLocation(this.rect.getX(), this.rect.getY() + this.rect.getHeight() + 2);
        final Point point = new Point(this.rect.getX() + 3, this.rect.getY() + 3);
        for (int i = 0; i < this.offerPanes.size(); ++i) {
            final GuiBarterOfferPane pane = this.offerPanes.get(i);
            final GuiNpcButton btn = this.acceptBtns.get(i);
            pane.getRect().setLocation(point.getX(), point.getY());
            btn.field_146128_h = pane.getRect().getX() + (pane.getRect().getWidth() - btn.field_146120_f) / 2;
            point.setY(point.getY() + pane.getRect().getHeight());
            this.addButton(btn);
        }
        this.scrollbar.init();
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        super.func_146284_a(guibutton);
        int i = 0;
        while (i < this.acceptBtns.size()) {
            if (this.acceptBtns.get(i) == guibutton) {
                final int offerIndex = this.scrollbar.getOffset() + i;
                final Reference reference = (offerIndex >= 0 && offerIndex < this.offerReferences.size()) ? this.offerReferences.get(offerIndex) : null;
                if (reference != null) {
                    final TradeOffer.Result result = reference.getSource().prepare((EntityPlayer)this.field_146297_k.field_71439_g);
                    this.actionLogger.add(result.isSuccess() ? GuiActionLogger.Level.INFO : GuiActionLogger.Level.WARN, I18n.func_74838_a(result.getMessage()));
                    if (result.isSuccess()) {
                        result.apply();
                        Client.sendData(EnumPacketServer.BarterMarketConfirm, reference.index);
                    }
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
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
    
    public void updateVisibleArea() {
        for (int i = 0; i < this.offerPanes.size(); ++i) {
            final GuiBarterOfferPane pane = this.offerPanes.get(i);
            final GuiNpcButton btn = this.acceptBtns.get(i);
            final int offerIndex = this.scrollbar.getOffset() + i;
            final TradeOfferBarter offer = (offerIndex >= 0 && offerIndex < this.offerReferences.size()) ? this.offerReferences.get(offerIndex).getSource() : null;
            pane.setOffer(offer);
            btn.setVisible(pane.getOffer() != null);
            btn.field_146129_i = pane.getRect().getY() + ((pane.getOffer() != null && pane.getOffer().getCost() > 0) ? 28 : ((pane.getRect().getHeight() - btn.field_146121_g) / 2));
        }
    }
    
    @Override
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.func_146270_b(0);
        super.func_146976_a(partialTicks, mouseX, mouseY);
        GuiNPCBarterTrader.FRAME_BACKGROUND.draw(this.rect.getX(), this.rect.getY(), this.rect.getWidth(), this.rect.getHeight());
        this.scrollbar.draw(mouseX, mouseY, partialTicks);
        for (final GuiBarterOfferPane offerPane : this.offerPanes) {
            offerPane.draw(mouseX, mouseY, partialTicks);
        }
        this.actionLogger.draw(mouseX, mouseY, partialTicks);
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
    public void save() {
    }
    
    static {
        DIM = new Dimension(244, 168);
        TEXTURE = Texture.of(new ResourceLocation("customnpcs", "textures/gui/barter_trader.png"));
        FRAME_BACKGROUND = Icon.sprite(GuiNPCBarterTrader.TEXTURE, Sprite.region(256, 512, 0, 0, GuiNPCBarterTrader.DIM.getWidth(), GuiNPCBarterTrader.DIM.getHeight()));
    }
    
    private static class GuiActionLogger extends GuiComp
    {
        private final List<Record> queue;
        private final List<Record> active;
        private final int capacity;
        private Insets messageInsets;
        private int messageGap;
        
        public GuiActionLogger(final int capacity) {
            this.messageInsets = new Insets(0, 10, 0, 10);
            this.messageGap = 1;
            this.queue = new ArrayList<Record>();
            this.active = new ArrayList<Record>();
            this.capacity = capacity;
        }
        
        public void add(final Level level, final String text) {
            this.queue.add(new Record(level, text));
        }
        
        public void draw(final int mouseX, final int mouseY, final float tickLength) {
            final long time = System.currentTimeMillis();
            GlStateManager.func_179092_a(516, 0.0f);
            int y = this.getRect().getY();
            if (!this.queue.isEmpty() && (this.active.isEmpty() || time - this.active.get(0).getTimestamp() > 100L)) {
                final Record message = this.queue.remove(0);
                message.timestamp = time;
                this.active.add(0, message);
                if (this.active.size() > this.capacity) {
                    this.active.remove(this.capacity);
                }
            }
            final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
            final Iterator<Record> iterator = this.active.iterator();
            while (iterator.hasNext()) {
                final Record record = iterator.next();
                final long delay = time - record.getTimestamp();
                if (delay < 4000L) {
                    final int width = font.func_78256_a(record.getText()) + this.messageInsets.getLeft() + this.messageInsets.getRight();
                    final int height = 9 + this.messageInsets.getTop() + this.messageInsets.getBottom();
                    final int x = this.getRect().getX() + (this.getRect().getWidth() - width) / 2;
                    float alpha = 1.0f;
                    if (delay < 300L) {
                        if (delay < 100L) {
                            y -= (int)((100L - delay) / 100.0f * height + this.messageGap);
                        }
                        alpha = delay / 300.0f;
                    }
                    else if (delay > 3000L) {
                        alpha = (1000L - (delay - 3000L)) / 1000.0f;
                    }
                    GlStateManager.func_179131_c(record.level.background.getRed(), record.level.background.getGreen(), record.level.background.getBlue(), alpha * record.level.background.getAlpha());
                    GlStateManager.func_179090_x();
                    RenderUtils.drawRect((float)x, (float)y, (float)width, (float)height);
                    GlStateManager.func_179098_w();
                    if (alpha > 0.05f) {
                        font.func_78276_b(record.getText(), x + this.messageInsets.getLeft(), y + this.messageInsets.getTop(), new Color(record.level.font.getRed(), record.level.font.getGreen(), record.level.font.getBlue(), alpha * record.level.font.getAlpha()).getARGB());
                    }
                    y += height + this.messageGap;
                }
                else {
                    iterator.remove();
                }
            }
            Color.WHITE.bind();
            GlStateManager.func_179092_a(516, 0.1f);
        }
        
        protected enum Level
        {
            INFO(Color.WHITE, new Color(0, 190, 0, 150)), 
            WARN(Color.WHITE, new Color(190, 0, 0, 150)), 
            TRACE(Color.WHITE, new Color(140, 140, 140, 150));
            
            private final Color font;
            private final Color background;
            
            private Level(final Color font, final Color background) {
                this.font = font;
                this.background = background;
            }
            
            public Color getFont() {
                return this.font;
            }
            
            public Color getBackground() {
                return this.background;
            }
        }
        
        protected static class Record
        {
            private final String text;
            private final Level level;
            private long timestamp;
            
            public Record(final Level level, final String text) {
                this.text = text;
                this.level = level;
            }
            
            public String getText() {
                return this.text;
            }
            
            public Level getLevel() {
                return this.level;
            }
            
            public long getTimestamp() {
                return this.timestamp;
            }
        }
    }
    
    private static class Reference
    {
        private final TradeOfferBarter source;
        private final int index;
        
        public Reference(final TradeOfferBarter source, final int index) {
            this.source = source;
            this.index = index;
        }
        
        public TradeOfferBarter getSource() {
            return this.source;
        }
        
        public int getIndex() {
            return this.index;
        }
    }
    
    public static class TexturedScrollbar extends GuiViewScrollbar
    {
        public TexturedScrollbar(final ViewLayout layout) {
            super(layout);
            this.getRect().setSize(6, 158);
            this.setBackground(Icon.sprite(GuiNPCBarterTrader.TEXTURE, Sprite.region(256, 512, 244, 5, this.getRect().getWidth(), this.getRect().getHeight())));
            this.setCaret(Icon.stretched(GuiNPCBarterTrader.TEXTURE, Sprite.region(256, 512, 250, 5, this.getRect().getWidth(), this.getRect().getHeight()), new Dimension(this.getRect().getWidth(), this.getRect().getHeight()), new Insets(2, 2, 2, 2)));
        }
    }
    
    private static class ExchangeButton extends GuiTexturedButton
    {
        private static final Dimension DIM;
        private static final Icon ICON_IDLE;
        private static final Icon ICON_ROLLOVER;
        
        public ExchangeButton(final int id) {
            super(id, 0, 0, ExchangeButton.DIM.getWidth(), ExchangeButton.DIM.getHeight(), "");
            this.setIdleIcon(ExchangeButton.ICON_IDLE);
            this.setRolloverIcon(ExchangeButton.ICON_ROLLOVER);
        }
        
        static {
            DIM = new Dimension(40, 20);
            ICON_IDLE = Icon.sprite(GuiNPCBarterTrader.TEXTURE, Sprite.region(256, 512, 98, 276 + ExchangeButton.DIM.getHeight() * 0, ExchangeButton.DIM.getWidth(), ExchangeButton.DIM.getHeight()));
            ICON_ROLLOVER = Icon.sprite(GuiNPCBarterTrader.TEXTURE, Sprite.region(256, 512, 98, 276 + ExchangeButton.DIM.getHeight() * 1, ExchangeButton.DIM.getWidth(), ExchangeButton.DIM.getHeight()));
        }
    }
}
