// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import java.awt.Rectangle;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.Collection;
import net.minecraft.inventory.Slot;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.IFluidTank;
import java.util.Iterator;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.gui.widgets.Widget;
import net.minecraftforge.fluids.FluidStack;
import java.io.IOException;
import forestry.api.gui.IGuiElement;
import forestry.api.gui.events.GuiElementEvent;
import forestry.api.gui.events.GuiEventDestination;
import forestry.api.gui.events.GuiEvent;
import net.minecraft.client.gui.FontRenderer;
import forestry.core.gui.ledgers.OwnerLedger;
import forestry.core.owner.IOwnedTile;
import forestry.core.gui.ledgers.HintLedger;
import java.util.List;
import forestry.core.gui.ledgers.PowerLedger;
import forestry.core.config.Config;
import forestry.energy.EnergyManager;
import forestry.core.gui.ledgers.Ledger;
import forestry.core.gui.ledgers.ClimateLedger;
import forestry.core.tiles.IClimatised;
import forestry.api.core.IErrorLogicSource;
import forestry.api.core.IErrorSource;
import net.minecraft.client.Minecraft;
import forestry.core.render.ColourProperties;
import forestry.core.render.ForestryResource;
import forestry.core.gui.elements.Window;
import forestry.core.gui.ledgers.LedgerManager;
import forestry.core.gui.widgets.WidgetManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.Container;

public abstract class GuiForestry<C extends Container> extends GuiContainer implements IGuiSizable
{
    protected final C container;
    public final ResourceLocation textureFile;
    protected final WidgetManager widgetManager;
    protected final LedgerManager ledgerManager;
    protected final TextLayoutHelper textLayout;
    protected final Window window;
    
    protected GuiForestry(final String texture, final C container) {
        this(new ForestryResource(texture), container);
    }
    
    protected GuiForestry(final ResourceLocation texture, final C container) {
        super((Container)container);
        this.widgetManager = new WidgetManager(this);
        this.ledgerManager = new LedgerManager(this);
        this.window = new Window(this.field_146999_f, this.field_147000_g, (G)this);
        this.textureFile = texture;
        this.container = container;
        this.textLayout = new TextLayoutHelper(this, ColourProperties.INSTANCE);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final int maxLedgerWidth = (this.field_146294_l - this.field_146999_f) / 2;
        this.ledgerManager.setMaxWidth(maxLedgerWidth);
        this.ledgerManager.clear();
        this.window.init(this.field_147003_i, this.field_147009_r);
        this.addLedgers();
    }
    
    public void func_146280_a(final Minecraft mc, final int width, final int height) {
        this.window.setSize(width, height);
        super.func_146280_a(mc, width, height);
    }
    
    public void func_73876_c() {
        this.window.updateClient();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.window.setMousePosition(mouseX, mouseY);
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected abstract void addLedgers();
    
    protected final void addErrorLedger(final IErrorSource errorSource) {
        this.ledgerManager.add(errorSource);
    }
    
    protected final void addErrorLedger(final IErrorLogicSource errorSource) {
        this.ledgerManager.add(errorSource.getErrorLogic());
    }
    
    protected final void addClimateLedger(final IClimatised climatised) {
        this.ledgerManager.add(new ClimateLedger(this.ledgerManager, climatised));
    }
    
    protected final void addPowerLedger(final EnergyManager energyManager) {
        if (Config.enableEnergyStat) {
            this.ledgerManager.add(new PowerLedger(this.ledgerManager, energyManager));
        }
    }
    
    protected final void addHintLedger(final String hintsKey) {
        if (Config.enableHints) {
            final List<String> hints = Config.hints.get((Object)hintsKey);
            this.addHintLedger(hints);
        }
    }
    
    protected final void addHintLedger(final List<String> hints) {
        if (Config.enableHints && !hints.isEmpty()) {
            this.ledgerManager.add(new HintLedger(this.ledgerManager, hints));
        }
    }
    
    protected final void addOwnerLedger(final IOwnedTile ownedTile) {
        this.ledgerManager.add(new OwnerLedger(this.ledgerManager, ownedTile));
    }
    
    public void func_146281_b() {
        super.func_146281_b();
        this.ledgerManager.onGuiClosed();
    }
    
    public ColourProperties getFontColor() {
        return ColourProperties.INSTANCE;
    }
    
    public FontRenderer getFontRenderer() {
        return this.field_146289_q;
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.ledgerManager.handleMouseClicked(mouseX, mouseY, mouseButton);
        this.widgetManager.handleMouseClicked(mouseX, mouseY, mouseButton);
        final IGuiElement origin = (this.window.getMousedOverElement() == null) ? this.window : this.window.getMousedOverElement();
        this.window.postEvent((GuiElementEvent)new GuiEvent.DownEvent(origin, mouseX, mouseY, mouseButton), GuiEventDestination.ALL);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int mouseButton) {
        if (this.widgetManager.handleMouseRelease(mouseX, mouseY, mouseButton)) {
            return;
        }
        final IGuiElement origin = (this.window.getMousedOverElement() == null) ? this.window : this.window.getMousedOverElement();
        this.window.postEvent((GuiElementEvent)new GuiEvent.UpEvent(origin, mouseX, mouseY, mouseButton), GuiEventDestination.ALL);
        super.func_146286_b(mouseX, mouseY, mouseButton);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 1 || (keyCode == this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i() && this.window.getFocusedElement() == null)) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
        final IGuiElement origin = (this.window.getFocusedElement() == null) ? this.window : this.window.getFocusedElement();
        this.window.postEvent((GuiElementEvent)new GuiEvent.KeyEvent(origin, typedChar, keyCode), GuiEventDestination.ALL);
    }
    
    @Nullable
    public FluidStack getFluidStackAtPosition(final int mouseX, final int mouseY) {
        for (final Widget widget : this.widgetManager.getWidgets()) {
            if (widget instanceof TankWidget && widget.isMouseOver(mouseX - this.field_147003_i, mouseY - this.field_147009_r)) {
                final TankWidget tankWidget = (TankWidget)widget;
                final IFluidTank tank = tankWidget.getTank();
                if (tank != null) {
                    return tank.getFluid();
                }
                continue;
            }
        }
        return null;
    }
    
    @Nullable
    protected Slot func_146975_c(final int mouseX, final int mouseY) {
        for (int k = 0; k < this.field_147002_h.field_75151_b.size(); ++k) {
            final Slot slot = this.field_147002_h.field_75151_b.get(k);
            if (this.isMouseOverSlot(slot, mouseX, mouseY)) {
                return slot;
            }
        }
        return null;
    }
    
    private boolean isMouseOverSlot(final Slot par1Slot, final int mouseX, final int mouseY) {
        return this.func_146978_c(par1Slot.field_75223_e, par1Slot.field_75221_f, 16, 16, mouseX, mouseY);
    }
    
    protected boolean func_193983_c(final int mouseX, final int mouseY, final int guiLeft, final int guiTop) {
        return !this.window.isMouseOver(mouseX, mouseY) && super.func_193983_c(mouseX, mouseY, guiLeft, guiTop);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.ledgerManager.drawTooltips(mouseX, mouseY);
        final InventoryPlayer playerInv = this.field_146297_k.field_71439_g.field_71071_by;
        if (playerInv.func_70445_o().func_190926_b()) {
            GuiUtil.drawToolTips(this, this.widgetManager.getWidgets(), mouseX, mouseY);
            GuiUtil.drawToolTips(this, this.field_146292_n, mouseX, mouseY);
            GuiUtil.drawToolTips(this, this.field_147002_h.field_75151_b, mouseX, mouseY);
            this.window.drawTooltip(mouseX, mouseY);
        }
    }
    
    protected void func_146976_a(final float f, final int mouseX, final int mouseY) {
        this.drawBackground();
        this.widgetManager.updateWidgets(mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        RenderHelper.func_74520_c();
        GlStateManager.func_179140_f();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.field_147003_i, (float)this.field_147009_r, 0.0f);
        this.drawWidgets();
        GlStateManager.func_179121_F();
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        this.window.draw(mouseX, mouseY);
        this.bindTexture(this.textureFile);
    }
    
    protected void drawBackground() {
        this.bindTexture(this.textureFile);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    protected void drawWidgets() {
        this.ledgerManager.drawLedgers();
        this.widgetManager.drawWidgets();
    }
    
    protected void bindTexture(final ResourceLocation texturePath) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(texturePath);
    }
    
    public void setZLevel(final float level) {
        this.field_73735_i = level;
    }
    
    public int getSizeX() {
        return this.field_146999_f;
    }
    
    public int getSizeY() {
        return this.field_147000_g;
    }
    
    public int getGuiLeft() {
        return this.field_147003_i;
    }
    
    public int getGuiTop() {
        return this.field_147009_r;
    }
    
    public Minecraft getMC() {
        return this.field_146297_k;
    }
    
    public void func_73733_a(final int par1, final int par2, final int par3, final int par4, final int par5, final int par6) {
        super.func_73733_a(par1, par2, par3, par4, par5, par6);
    }
    
    public List<Rectangle> getExtraGuiAreas() {
        return this.ledgerManager.getLedgerAreas();
    }
    
    public TextLayoutHelper getTextLayout() {
        return this.textLayout;
    }
}
