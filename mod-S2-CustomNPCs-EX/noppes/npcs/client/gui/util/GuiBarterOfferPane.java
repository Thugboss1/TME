// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.Iterator;
import net.minecraft.client.renderer.RenderHelper;
import java.util.ArrayList;
import org.lwjgl.util.Rectangle;
import noppes.npcs.client.gui.player.GuiNPCBarterTrader;
import net.minecraft.util.ResourceLocation;
import noppes.npcs.trade.TradeOffer;
import noppes.npcs.util.EconomyHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.item.ItemStack;
import com.mojang.realmsclient.gui.ChatFormatting;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.trade.TradeTransaction;
import noppes.npcs.util.item.ItemMaterial;
import java.util.Optional;
import java.util.List;
import org.lwjgl.util.ReadableDimension;
import noppes.npcs.trade.TradeOfferBarter;
import org.lwjgl.util.Dimension;

public class GuiBarterOfferPane extends GuiComp
{
    private static final Dimension DIM;
    public static final Icon ICON_CURRENCY;
    private static final Icon[] ICON_BACKGROUND;
    private TradeOfferBarter offer;
    private final MaterialGrid inGrid;
    private final MaterialGrid outGrid;
    private boolean showCostUnconditionally;
    
    public GuiBarterOfferPane() {
        this.offer = null;
        this.showCostUnconditionally = false;
        this.getRect().setSize((ReadableDimension)GuiBarterOfferPane.DIM);
        this.inGrid = new MaterialGrid();
        this.inGrid.getRect().setLocation(2, 2);
        this.outGrid = new MaterialGrid();
        this.outGrid.getRect().setLocation(this.getRect().getWidth() - (this.outGrid.getRect().getWidth() + 2), this.inGrid.getRect().getY());
    }
    
    public TradeOfferBarter getOffer() {
        return this.offer;
    }
    
    public void setOffer(final TradeOfferBarter offer) {
        this.offer = offer;
        if (offer != null) {
            this.inGrid.setCells((List<MaterialGrid.Cell>)offer.getInMats().stream().map(material -> new MaterialGrid.Cell(material) {
                private Optional count;
                
                {
                    this.count = Optional.empty();
                }
                
                @Override
                public void update() {
                    this.count = Optional.empty();
                }
                
                @Override
                public String getCount() {
                    if (!this.count.isPresent()) {
                        final ItemStack stack = this.getMaterial().getIcon();
                        final int prev = stack.func_190916_E();
                        stack.func_190920_e(1);
                        final int count = TradeTransaction.builder((EntityPlayer)GuiComp.minecraft.field_71439_g).countOf(stack);
                        stack.func_190920_e(prev);
                        this.count = Optional.of(((count >= this.getIcon().func_190916_E()) ? ChatFormatting.YELLOW : ChatFormatting.RED) + ((count > 999) ? "999+" : Integer.toString(count)) + ChatFormatting.GRAY + "/" + Integer.toString(stack.func_190916_E()));
                    }
                    return this.count.get();
                }
            }).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            this.outGrid.setCells((List<MaterialGrid.Cell>)offer.getOutMats().stream().map(material -> new MaterialGrid.Cell(material) {
                @Override
                public String getCount() {
                    return Integer.toString(this.getIcon().func_190916_E());
                }
            }).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        else {
            this.inGrid.setCells(null);
            this.outGrid.setCells(null);
        }
    }
    
    public boolean isShowCostUnconditionally() {
        return this.showCostUnconditionally;
    }
    
    public void setShowCostUnconditionally(final boolean showCostUnconditionally) {
        this.showCostUnconditionally = showCostUnconditionally;
    }
    
    public void update() {
        this.inGrid.update();
        this.outGrid.update();
    }
    
    public void draw(int mouseX, int mouseY, final float tickLength) {
        if (this.offer != null) {
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)this.getRect().getX(), (float)this.getRect().getY(), 0.0f);
            GuiBarterOfferPane.ICON_BACKGROUND[this.getRect().contains(mouseX, mouseY)].draw(0, 0, this.getRect().getWidth(), this.getRect().getHeight());
            mouseX -= this.getRect().getX();
            mouseY -= this.getRect().getY();
            this.inGrid.draw(mouseX, mouseY, tickLength);
            this.outGrid.draw(mouseX, mouseY, tickLength);
            GlStateManager.func_179098_w();
            if (this.offer.getCost() > 0 || this.isShowCostUnconditionally()) {
                final String text = Integer.toString(this.offer.getCost());
                GuiBarterOfferPane.fontRenderer.func_175063_a(text, (float)((this.getRect().getWidth() - GuiBarterOfferPane.fontRenderer.func_78256_a(text)) / 2), 8.0f, (EconomyHelper.getAccount((EntityPlayer)GuiBarterOfferPane.minecraft.field_71439_g).getBalance() >= this.offer.getCost()) ? -1 : -43691);
                GuiBarterOfferPane.ICON_CURRENCY.draw((this.getRect().getWidth() - 16) / 2, 13, 16, 16);
            }
            GlStateManager.func_179121_F();
        }
    }
    
    public List<String> getTooltips(int mouseX, int mouseY) {
        List<String> tooltips = null;
        if (this.offer != null && this.getRect().contains(mouseX, mouseY)) {
            mouseX -= this.getRect().getX();
            mouseY -= this.getRect().getY();
            tooltips = this.inGrid.getTooltips(mouseX, mouseY);
            if (tooltips == null) {
                tooltips = this.outGrid.getTooltips(mouseX, mouseY);
            }
        }
        return tooltips;
    }
    
    static {
        DIM = new Dimension(230, 54);
        ICON_CURRENCY = Icon.texture(Texture.of(new ResourceLocation("customnpcs", "textures/gui/barter_trader_currency.png")));
        ICON_BACKGROUND = new Icon[] { Icon.sprite(GuiNPCBarterTrader.TEXTURE, Sprite.region(256, 512, 3, 168 + GuiBarterOfferPane.DIM.getHeight() * 0, GuiBarterOfferPane.DIM.getWidth(), GuiBarterOfferPane.DIM.getHeight())), Icon.sprite(GuiNPCBarterTrader.TEXTURE, Sprite.region(256, 512, 3, 168 + GuiBarterOfferPane.DIM.getHeight() * 1, GuiBarterOfferPane.DIM.getWidth(), GuiBarterOfferPane.DIM.getHeight())) };
    }
    
    public static class MaterialGrid
    {
        private List<Cell> cells;
        private final Rectangle rect;
        private Icon background;
        
        public MaterialGrid() {
            this.cells = new ArrayList<Cell>();
            this.rect = new Rectangle();
            this.background = null;
            this.getRect().setSize(90, 50);
        }
        
        public Rectangle getRect() {
            return this.rect;
        }
        
        public Icon getBackground() {
            return this.background;
        }
        
        public void setBackground(final Icon background) {
            this.background = background;
        }
        
        public void setCells(final List<Cell> cells) {
            if (cells == null) {
                this.cells.clear();
            }
            else {
                this.cells = cells;
                final int count = cells.size();
                final int rows = (count > 4) ? 2 : 1;
                final int cols = Math.min(count, 4);
                final int scale = (count <= 2) ? 2 : 1;
                final int w = 22 * scale;
                final int h = 23 * scale;
                for (int i = 0; i < count; ++i) {
                    final Cell cell = cells.get(i);
                    final int r = i / cols;
                    final int c = i % cols;
                    cell.scale = (float)scale;
                    cell.getRect().setSize(w, h);
                    cell.getRect().setLocation((this.getRect().getWidth() - ((i < 4) ? cols : (count - 4)) * w) / 2 + c * w, (this.getRect().getHeight() - rows * h) / 2 - Math.round(1.25f * scale) + r * h);
                }
            }
        }
        
        public void update() {
            this.cells.forEach(Cell::update);
        }
        
        public void draw(final int mouseX, final int mouseY, final float tickLength) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)this.getRect().getX(), (float)this.getRect().getY(), 0.0f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179098_w();
            if (this.background != null) {
                this.background.draw(0, 0, this.getRect().getWidth(), this.getRect().getHeight());
            }
            for (final Cell cell : this.cells) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)cell.getRect().getX(), (float)cell.getRect().getY(), 0.0f);
                RenderHelper.func_74520_c();
                GlStateManager.func_179091_B();
                GlStateManager.func_179142_g();
                GlStateManager.func_179145_e();
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)(cell.getRect().getWidth() / 2), (float)(cell.getRect().getHeight() / 2), 0.0f);
                GlStateManager.func_179152_a(cell.scale, cell.scale, cell.scale);
                GuiComp.minecraft.func_175599_af().func_180450_b(cell.getIcon(), -8, -8);
                GlStateManager.func_179121_F();
                final String text = cell.getCount();
                if (text != null && !text.isEmpty()) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b((float)(cell.getRect().getWidth() / 2), (float)(cell.getRect().getHeight() / 2 + Math.round(8.0f * cell.scale)), 0.0f);
                    final float s = 0.5f * cell.scale;
                    GlStateManager.func_179152_a(s, s, s);
                    GuiComp.minecraft.field_71466_p.func_175063_a(text, (float)(-Math.round((float)GuiComp.minecraft.field_71466_p.func_78256_a(text)) / 2), 0.0f, -723724);
                    GlStateManager.func_179121_F();
                }
                GlStateManager.func_179126_j();
                RenderHelper.func_74518_a();
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179121_F();
        }
        
        public List<String> getTooltips(int mouseX, int mouseY) {
            mouseX -= this.getRect().getX();
            mouseY -= this.getRect().getY();
            for (final Cell cell : this.cells) {
                if (cell.getRect().contains(mouseX, mouseY)) {
                    final ItemStack stack = cell.getIcon();
                    final List<String> list = stack.func_82840_a((EntityPlayer)GuiComp.minecraft.field_71439_g, (ITooltipFlag)(GuiComp.minecraft.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
                    for (int i = 0; i < list.size(); ++i) {
                        if (i == 0) {
                            list.set(i, stack.func_77973_b().getForgeRarity(stack).getColor() + list.get(i));
                        }
                        else {
                            list.set(i, TextFormatting.GRAY + list.get(i));
                        }
                    }
                    return list;
                }
            }
            return null;
        }
        
        public static class Cell
        {
            private final ItemMaterial material;
            private final Rectangle rect;
            private float scale;
            
            public Cell(final ItemMaterial material) {
                this.rect = new Rectangle();
                this.scale = 1.0f;
                this.material = material;
            }
            
            public ItemMaterial getMaterial() {
                return this.material;
            }
            
            public ItemStack getIcon() {
                return this.getMaterial().getIcon();
            }
            
            public String getCount() {
                return Integer.toString(this.getIcon().func_190916_E());
            }
            
            public Rectangle getRect() {
                return this.rect;
            }
            
            public void update() {
            }
        }
    }
}
