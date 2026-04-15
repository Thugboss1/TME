// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui;

import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import cofh.core.util.helpers.RenderHelper;
import org.lwjgl.opengl.GL11;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.gui.FontRenderer;
import cofh.core.init.CoreTextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.gui.element.tab.TabTracker;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.ClickType;
import cofh.core.gui.slot.SlotFalseCopy;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.util.helpers.StringHelper;
import java.util.LinkedList;
import net.minecraft.inventory.Container;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.audio.ISound;
import cofh.core.audio.SoundBase;
import net.minecraft.util.SoundCategory;
import java.util.List;
import cofh.core.gui.element.ElementBase;
import cofh.core.gui.element.tab.TabBase;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.inventory.GuiContainer;

public abstract class GuiContainerCore extends GuiContainer
{
    public static final SoundHandler guiSoundManager;
    public static final float CLICK_VOLUME = 0.3f;
    public static final int NONE = 0;
    public static final int INPUT_ALL = 1;
    public static final int OUTPUT_PRIMARY = 2;
    public static final int OUTPUT_SECONDARY = 3;
    public static final int OUTPUT_ALL = 4;
    public static final int INPUT_PRIMARY = 5;
    public static final int INPUT_SECONDARY = 6;
    public static final int OPEN = 7;
    public static final int OMNI = 8;
    public static final String TEX_INFO_INPUT = "cofh:textures/gui/elements/info_input.png";
    public static final String TEX_INFO_OUTPUT = "cofh:textures/gui/elements/info_output.png";
    public static final String TEX_ARROW_LEFT = "cofh:textures/gui/elements/progress_arrow_left.png";
    public static final String TEX_ARROW_RIGHT = "cofh:textures/gui/elements/progress_arrow_right.png";
    public static final String TEX_ARROW_FLUID_LEFT = "cofh:textures/gui/elements/progress_arrow_fluid_left.png";
    public static final String TEX_ARROW_FLUID_RIGHT = "cofh:textures/gui/elements/progress_arrow_fluid_right.png";
    public static final String TEX_DROP_LEFT = "cofh:textures/gui/elements/progress_fluid_left.png";
    public static final String TEX_DROP_RIGHT = "cofh:textures/gui/elements/progress_fluid_right.png";
    public static final String TEX_ALCHEMY = "cofh:textures/gui/elements/scale_alchemy.png";
    public static final String TEX_BOOK = "cofh:textures/gui/elements/scale_book.png";
    public static final String TEX_BUBBLE = "cofh:textures/gui/elements/scale_bubble.png";
    public static final String TEX_COMPACT = "cofh:textures/gui/elements/scale_compact.png";
    public static final String TEX_CRUSH = "cofh:textures/gui/elements/scale_crush.png";
    public static final String TEX_FLAME = "cofh:textures/gui/elements/scale_flame.png";
    public static final String TEX_FLAME_GREEN = "cofh:textures/gui/elements/scale_flame_green.png";
    public static final String TEX_FLUX = "cofh:textures/gui/elements/scale_flux.png";
    public static final String TEX_SAW = "cofh:textures/gui/elements/scale_saw.png";
    public static final String TEX_SPIN = "cofh:textures/gui/elements/scale_spin.png";
    public static final String TEX_SUN = "cofh:textures/gui/elements/scale_sun.png";
    public static final String TEX_SNOWFLAKE = "cofh:textures/gui/elements/scale_snowflake.png";
    public static final String TEX_BUTTONS = "cofh:textures/gui/elements/buttons.png";
    public static final int PROGRESS = 24;
    public static final int SPEED = 16;
    protected String myInfo;
    protected boolean drawTitle;
    protected boolean drawInventory;
    protected int mouseX;
    protected int mouseY;
    protected int lastIndex;
    protected String name;
    protected ResourceLocation texture;
    public ArrayList<TabBase> tabs;
    protected ArrayList<ElementBase> elements;
    protected List<String> tooltip;
    protected boolean tooltips;
    
    public static void playSound(final String name, final SoundCategory category, final float volume, final float pitch) {
        GuiContainerCore.guiSoundManager.func_147682_a((ISound)new SoundBase(name, category, volume, pitch));
    }
    
    public static void playClickSound(final float pitch) {
        GuiContainerCore.guiSoundManager.func_147682_a((ISound)new SoundBase(SoundEvents.field_187909_gi, SoundCategory.MASTER, 0.3f, pitch));
    }
    
    public GuiContainerCore(final Container container) {
        super(container);
        this.myInfo = "";
        this.drawTitle = true;
        this.drawInventory = true;
        this.mouseX = 0;
        this.mouseY = 0;
        this.lastIndex = -1;
        this.tabs = new ArrayList<TabBase>();
        this.elements = new ArrayList<ElementBase>();
        this.tooltip = new LinkedList<String>();
        this.tooltips = true;
    }
    
    public GuiContainerCore(final Container container, final ResourceLocation texture) {
        super(container);
        this.myInfo = "";
        this.drawTitle = true;
        this.drawInventory = true;
        this.mouseX = 0;
        this.mouseY = 0;
        this.lastIndex = -1;
        this.tabs = new ArrayList<TabBase>();
        this.elements = new ArrayList<ElementBase>();
        this.tooltip = new LinkedList<String>();
        this.tooltips = true;
        this.texture = texture;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.tabs.clear();
        this.elements.clear();
    }
    
    public void func_73863_a(final int x, final int y, final float partialTick) {
        this.updateElementInformation();
        this.func_146276_q_();
        super.func_73863_a(x, y, partialTick);
        this.func_191948_b(x, y);
        if (this.tooltips && this.field_146297_k.field_71439_g.field_71071_by.func_70445_o().func_190926_b()) {
            this.addTooltips(this.tooltip);
            this.drawTooltip(this.tooltip);
        }
        this.mouseX = x - this.field_147003_i;
        this.mouseY = y - this.field_147009_r;
        this.updateElements();
    }
    
    protected void func_146979_b(final int x, final int y) {
        if (this.drawTitle & this.name != null) {
            this.field_146289_q.func_78276_b(StringHelper.localize(this.name), this.getCenteredOffset(StringHelper.localize(this.name)), 6, 4210752);
        }
        if (this.drawInventory) {
            this.field_146289_q.func_78276_b(StringHelper.localize("container.inventory"), 8, this.field_147000_g - 96 + 3, 4210752);
        }
        this.drawElements(0.0f, true);
        this.drawTabs(0.0f, true);
    }
    
    protected void func_146976_a(final float partialTick, final int x, final int y) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.bindTexture(this.texture);
        if (this.field_146999_f > 256 || this.field_147000_g > 256) {
            this.drawSizedTexturedModalRect(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g, 512.0f, 512.0f);
        }
        else {
            this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        }
        this.mouseX = x - this.field_147003_i;
        this.mouseY = y - this.field_147009_r;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.field_147003_i, (float)this.field_147009_r, 0.0f);
        this.drawElements(partialTick, false);
        this.drawTabs(partialTick, false);
        GlStateManager.func_179121_F();
    }
    
    protected void func_73869_a(final char characterTyped, final int keyPressed) throws IOException {
        int i = this.elements.size();
        while (i-- > 0) {
            final ElementBase c = this.elements.get(i);
            if (c.isVisible()) {
                if (!c.isEnabled()) {
                    continue;
                }
                if (c.onKeyTyped(characterTyped, keyPressed)) {
                    return;
                }
                continue;
            }
        }
        super.func_73869_a(characterTyped, keyPressed);
    }
    
    public void func_146274_d() throws IOException {
        final int x = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
        final int y = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
        this.mouseX = x - this.field_147003_i;
        this.mouseY = y - this.field_147009_r;
        final int wheelMovement = Mouse.getEventDWheel();
        if (wheelMovement != 0) {
            int i = this.elements.size();
            while (i-- > 0) {
                final ElementBase c = this.elements.get(i);
                if (c.isVisible() && c.isEnabled()) {
                    if (!c.intersectsWith(this.mouseX, this.mouseY)) {
                        continue;
                    }
                    if (c.onMouseWheel(this.mouseX, this.mouseY, wheelMovement)) {
                        return;
                    }
                    continue;
                }
            }
            final TabBase tab = this.getTabAtPosition(this.mouseX, this.mouseY);
            if (tab != null && tab.onMouseWheel(this.mouseX, this.mouseY, wheelMovement)) {
                return;
            }
            if (this.onMouseWheel(this.mouseX, this.mouseY, wheelMovement)) {
                return;
            }
        }
        super.func_146274_d();
    }
    
    protected boolean onMouseWheel(final int mouseX, final int mouseY, final int wheelMovement) {
        return false;
    }
    
    protected void generateInfo(final String tileString) {
        int i = 0;
        for (String line = tileString + "." + i; StringHelper.canLocalize(line); line = tileString + "." + i) {
            if (i > 0) {
                this.myInfo += "\n\n";
            }
            this.myInfo += StringHelper.localize(line);
            ++i;
        }
    }
    
    protected void func_73864_a(int mX, int mY, final int mouseButton) throws IOException {
        mX -= this.field_147003_i;
        mY -= this.field_147009_r;
        int i = this.elements.size();
        while (i-- > 0) {
            final ElementBase c = this.elements.get(i);
            if (c.isVisible() && c.isEnabled()) {
                if (!c.intersectsWith(mX, mY)) {
                    continue;
                }
                if (c.onMousePressed(mX, mY, mouseButton)) {
                    return;
                }
                continue;
            }
        }
        final TabBase tab = this.getTabAtPosition(mX, mY);
        if (tab != null && !tab.onMousePressed(mX, mY, mouseButton)) {
            int j = this.tabs.size();
            while (j-- > 0) {
                final TabBase other = this.tabs.get(j);
                if (other != tab && other.open && other.side == tab.side) {
                    other.toggleOpen();
                }
            }
            tab.toggleOpen();
            return;
        }
        mX += this.field_147003_i;
        mY += this.field_147009_r;
        if (tab != null) {
            switch (tab.side) {
                case 1: {
                    this.field_146999_f += tab.currentWidth;
                    break;
                }
            }
        }
        super.func_73864_a(mX, mY, mouseButton);
        if (tab != null) {
            switch (tab.side) {
                case 1: {
                    this.field_146999_f -= tab.currentWidth;
                    break;
                }
            }
        }
    }
    
    protected void func_146286_b(int mX, int mY, final int mouseButton) {
        mX -= this.field_147003_i;
        mY -= this.field_147009_r;
        if (mouseButton >= 0 && mouseButton <= 2) {
            int i = this.elements.size();
            while (i-- > 0) {
                final ElementBase c = this.elements.get(i);
                if (c.isVisible()) {
                    if (!c.isEnabled()) {
                        continue;
                    }
                    c.onMouseReleased(mX, mY);
                }
            }
        }
        mX += this.field_147003_i;
        mY += this.field_147009_r;
        super.func_146286_b(mX, mY, mouseButton);
    }
    
    protected void func_146273_a(final int mX, final int mY, final int lastClick, final long timeSinceClick) {
        final Slot slot = this.func_146975_c(mX, mY);
        final ItemStack itemstack = this.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
        if (this.field_147007_t && slot != null && !itemstack.func_190926_b() && slot instanceof SlotFalseCopy) {
            if (this.lastIndex != slot.field_75222_d) {
                this.lastIndex = slot.field_75222_d;
                this.func_184098_a(slot, slot.field_75222_d, 0, ClickType.PICKUP);
            }
        }
        else {
            this.lastIndex = -1;
            super.func_146273_a(mX, mY, lastClick, timeSinceClick);
        }
    }
    
    public Slot func_146975_c(final int xCoord, final int yCoord) {
        for (int k = 0; k < this.field_147002_h.field_75151_b.size(); ++k) {
            final Slot slot = this.field_147002_h.field_75151_b.get(k);
            if (this.func_146981_a(slot, xCoord, yCoord)) {
                return slot;
            }
        }
        return null;
    }
    
    public boolean func_146981_a(final Slot theSlot, final int xCoord, final int yCoord) {
        return this.func_146978_c(theSlot.field_75223_e, theSlot.field_75221_f, 16, 16, xCoord, yCoord);
    }
    
    protected void drawElements(final float partialTick, final boolean foreground) {
        if (foreground) {
            for (final ElementBase element : this.elements) {
                if (element.isVisible()) {
                    element.drawForeground(this.mouseX, this.mouseY);
                }
            }
        }
        else {
            for (final ElementBase element : this.elements) {
                if (element.isVisible()) {
                    element.drawBackground(this.mouseX, this.mouseY, partialTick);
                }
            }
        }
    }
    
    protected void drawTabs(final float partialTick, final boolean foreground) {
        int yPosRight = 4;
        int yPosLeft = 4;
        if (foreground) {
            for (final TabBase tab : this.tabs) {
                tab.update();
                if (!tab.isVisible()) {
                    continue;
                }
                if (tab.side == 0) {
                    tab.drawForeground(this.mouseX, this.mouseY);
                    yPosLeft += tab.currentHeight;
                }
                else {
                    tab.drawForeground(this.mouseX, this.mouseY);
                    yPosRight += tab.currentHeight;
                }
            }
        }
        else {
            for (final TabBase tab : this.tabs) {
                tab.update();
                if (!tab.isVisible()) {
                    continue;
                }
                if (tab.side == 0) {
                    tab.setPosition(0, yPosLeft);
                    tab.drawBackground(this.mouseX, this.mouseY, partialTick);
                    yPosLeft += tab.currentHeight;
                }
                else {
                    tab.setPosition(this.field_146999_f, yPosRight);
                    tab.drawBackground(this.mouseX, this.mouseY, partialTick);
                    yPosRight += tab.currentHeight;
                }
            }
        }
    }
    
    public void addTooltips(final List<String> tooltip) {
        final TabBase tab = this.getTabAtPosition(this.mouseX, this.mouseY);
        if (tab != null) {
            tab.addTooltip(tooltip);
        }
        final ElementBase element = this.getElementAtPosition(this.mouseX, this.mouseY);
        if (element != null && element.isVisible()) {
            element.addTooltip(tooltip);
        }
    }
    
    public ElementBase addElement(final ElementBase element) {
        this.elements.add(element);
        return element;
    }
    
    public TabBase addTab(final TabBase tab) {
        int yOffset = 4;
        for (final TabBase tab2 : this.tabs) {
            if (tab2.side == tab.side && tab2.isVisible()) {
                yOffset += tab2.currentHeight;
            }
        }
        tab.setPosition((tab.side == 0) ? 0 : this.field_146999_f, yOffset);
        this.tabs.add(tab);
        if (TabTracker.getOpenedLeftTab() != null && tab.getClass().equals(TabTracker.getOpenedLeftTab())) {
            tab.setFullyOpen();
        }
        else if (TabTracker.getOpenedRightTab() != null && tab.getClass().equals(TabTracker.getOpenedRightTab())) {
            tab.setFullyOpen();
        }
        return tab;
    }
    
    public TabBase addTab(final TabBase tab, final int index) {
        int yOffset = 4;
        for (final TabBase tab2 : this.tabs) {
            if (tab2.side == tab.side && tab2.isVisible()) {
                yOffset += tab2.currentHeight;
            }
        }
        tab.setPosition((tab.side == 0) ? 0 : this.field_146999_f, yOffset);
        this.tabs.add(index, tab);
        if (TabTracker.getOpenedLeftTab() != null && tab.getClass().equals(TabTracker.getOpenedLeftTab())) {
            tab.setFullyOpen();
        }
        else if (TabTracker.getOpenedRightTab() != null && tab.getClass().equals(TabTracker.getOpenedRightTab())) {
            tab.setFullyOpen();
        }
        return tab;
    }
    
    protected ElementBase getElementAtPosition(final int mX, final int mY) {
        int i = this.elements.size();
        while (i-- > 0) {
            final ElementBase element = this.elements.get(i);
            if (element.intersectsWith(mX, mY)) {
                return element;
            }
        }
        return null;
    }
    
    protected TabBase getTabAtPosition(final int mX, final int mY) {
        int xShift = 0;
        int yShift = 4;
        for (final TabBase tab : this.tabs) {
            if (tab.isVisible()) {
                if (tab.side == 1) {
                    continue;
                }
                tab.setCurrentShift(xShift, yShift);
                if (tab.intersectsWith(mX, mY, xShift, yShift)) {
                    return tab;
                }
                yShift += tab.currentHeight;
            }
        }
        xShift = this.field_146999_f;
        yShift = 4;
        for (final TabBase tab : this.tabs) {
            if (tab.isVisible()) {
                if (tab.side == 0) {
                    continue;
                }
                tab.setCurrentShift(xShift, yShift);
                if (tab.intersectsWith(mX, mY, xShift, yShift)) {
                    return tab;
                }
                yShift += tab.currentHeight;
            }
        }
        return null;
    }
    
    protected final void updateElements() {
        int i = this.elements.size();
        while (i-- > 0) {
            final ElementBase c = this.elements.get(i);
            if (c.isVisible() && c.isEnabled()) {
                c.update(this.mouseX, this.mouseY);
            }
        }
    }
    
    protected void updateElementInformation() {
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
    }
    
    public void bindTexture(final ResourceLocation texture) {
        this.field_146297_k.field_71446_o.func_110577_a(texture);
    }
    
    public void drawButton(final TextureAtlasSprite icon, final int x, final int y, final int mode) {
        switch (mode) {
            case 0: {
                this.drawIcon(CoreTextures.ICON_BUTTON, x, y);
                break;
            }
            case 1: {
                this.drawIcon(CoreTextures.ICON_BUTTON_HIGHLIGHT, x, y);
                break;
            }
            default: {
                this.drawIcon(CoreTextures.ICON_BUTTON_INACTIVE, x, y);
                break;
            }
        }
        this.drawIcon(icon, x, y);
    }
    
    public void drawGuiLabel(final TextureAtlasSprite icon, final int x, final int y, final int mode) {
        switch (mode) {
            case 0: {
                this.drawIcon(CoreTextures.ICON_BUTTON, x, y);
                break;
            }
            case 1: {
                this.drawIcon(CoreTextures.ICON_BUTTON_HIGHLIGHT, x, y);
                break;
            }
            default: {
                this.drawIcon(CoreTextures.ICON_BUTTON_INACTIVE, x, y);
                break;
            }
        }
        this.drawIcon(icon, x, y);
    }
    
    public void drawItemStack(final ItemStack stack, final int x, final int y, final boolean drawOverlay, final String overlayTxt) {
        GlStateManager.func_179126_j();
        GlStateManager.func_179145_e();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, 32.0f);
        this.field_73735_i = 200.0f;
        this.field_146296_j.field_77023_b = 200.0f;
        FontRenderer font = null;
        if (!stack.func_190926_b()) {
            font = stack.func_77973_b().getFontRenderer(stack);
        }
        if (font == null) {
            font = this.field_146289_q;
        }
        this.field_146296_j.func_180450_b(stack, x, y);
        if (drawOverlay) {
            this.field_146296_j.func_180453_a(font, stack, x, y - (this.field_147012_x.func_190926_b() ? 0 : 8), overlayTxt);
        }
        this.field_73735_i = 0.0f;
        this.field_146296_j.field_77023_b = 0.0f;
        GlStateManager.func_179121_F();
        GlStateManager.func_179140_f();
    }
    
    public void drawFluid(final int x, final int y, final FluidStack fluid, final int width, final int height) {
        if (fluid == null) {
            return;
        }
        GL11.glPushMatrix();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        RenderHelper.setBlockTextureSheet();
        final int color = fluid.getFluid().getColor(fluid);
        RenderHelper.setGLColorFromInt(color);
        this.drawTiledTexture(x, y, RenderHelper.getTexture(fluid.getFluid().getStill(fluid)), width, height);
        GL11.glPopMatrix();
    }
    
    public void drawTiledTexture(final int x, final int y, final TextureAtlasSprite icon, final int width, final int height) {
        for (int i = 0; i < width; i += 16) {
            for (int j = 0; j < height; j += 16) {
                final int drawWidth = Math.min(width - i, 16);
                final int drawHeight = Math.min(height - j, 16);
                this.drawScaledTexturedModelRectFromIcon(x + i, y + j, icon, drawWidth, drawHeight);
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public void drawIcon(final TextureAtlasSprite icon, final int x, final int y) {
        RenderHelper.setBlockTextureSheet();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_175175_a(x, y, icon, 16, 16);
    }
    
    public void drawColorIcon(final TextureAtlasSprite icon, final int x, final int y) {
        this.func_175175_a(x, y, icon, 16, 16);
    }
    
    public void drawSizedModalRect(int x1, int y1, int x2, int y2, final int color) {
        if (x1 < x2) {
            final int temp = x1;
            x1 = x2;
            x2 = temp;
        }
        if (y1 < y2) {
            final int temp = y1;
            y1 = y2;
            y2 = temp;
        }
        final float a = (color >> 24 & 0xFF) / 255.0f;
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color & 0xFF) / 255.0f;
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(r, g, b, a);
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        buffer.func_181662_b((double)x1, (double)y2, (double)this.field_73735_i).func_181675_d();
        buffer.func_181662_b((double)x2, (double)y2, (double)this.field_73735_i).func_181675_d();
        buffer.func_181662_b((double)x2, (double)y1, (double)this.field_73735_i).func_181675_d();
        buffer.func_181662_b((double)x1, (double)y1, (double)this.field_73735_i).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    public void drawSizedRect(int x1, int y1, int x2, int y2, final int color) {
        if (x1 < x2) {
            final int temp = x1;
            x1 = x2;
            x2 = temp;
        }
        if (y1 < y2) {
            final int temp = y1;
            y1 = y2;
            y2 = temp;
        }
        final float a = (color >> 24 & 0xFF) / 255.0f;
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179131_c(r, g, b, a);
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        buffer.func_181662_b((double)x1, (double)y2, (double)this.field_73735_i).func_181675_d();
        buffer.func_181662_b((double)x2, (double)y2, (double)this.field_73735_i).func_181675_d();
        buffer.func_181662_b((double)x2, (double)y1, (double)this.field_73735_i).func_181675_d();
        buffer.func_181662_b((double)x1, (double)y1, (double)this.field_73735_i).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179098_w();
    }
    
    public void drawSizedTexturedModalRect(final int x, final int y, final int u, final int v, final int width, final int height, final float texW, final float texH) {
        final float texU = 1.0f / texW;
        final float texV = 1.0f / texH;
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)x, (double)(y + height), (double)this.field_73735_i).func_187315_a((double)(u * texU), (double)((v + height) * texV)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), (double)this.field_73735_i).func_187315_a((double)((u + width) * texU), (double)((v + height) * texV)).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, (double)this.field_73735_i).func_187315_a((double)((u + width) * texU), (double)(v * texV)).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, (double)this.field_73735_i).func_187315_a((double)(u * texU), (double)(v * texV)).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
    }
    
    public void drawScaledTexturedModelRectFromIcon(final int x, final int y, final TextureAtlasSprite icon, final int width, final int height) {
        if (icon == null) {
            return;
        }
        final double minU = icon.func_94209_e();
        final double maxU = icon.func_94212_f();
        final double minV = icon.func_94206_g();
        final double maxV = icon.func_94210_h();
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)x, (double)(y + height), (double)this.field_73735_i).func_187315_a(minU, minV + (maxV - minV) * height / 16.0).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), (double)this.field_73735_i).func_187315_a(minU + (maxU - minU) * width / 16.0, minV + (maxV - minV) * height / 16.0).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, (double)this.field_73735_i).func_187315_a(minU + (maxU - minU) * width / 16.0, minV).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, (double)this.field_73735_i).func_187315_a(minU, minV).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
    }
    
    public void drawTooltip(final List<String> list) {
        this.drawTooltipHoveringText(list, this.mouseX + this.field_147003_i, this.mouseY + this.field_147009_r, this.field_146289_q);
        this.tooltip.clear();
    }
    
    protected void drawTooltipHoveringText(final List<String> list, final int x, final int y, final FontRenderer font) {
        if (list == null || list.isEmpty()) {
            return;
        }
        GlStateManager.func_179101_C();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        int k = 0;
        for (final String s : list) {
            final int l = font.func_78256_a(s);
            if (l > k) {
                k = l;
            }
        }
        int i1 = x + 12;
        int j1 = y - 12;
        int k2 = 8;
        if (list.size() > 1) {
            k2 += 2 + (list.size() - 1) * 10;
        }
        if (i1 + k > this.field_146294_l) {
            i1 -= 28 + k;
        }
        if (j1 + k2 + 6 > this.field_146295_m) {
            j1 = this.field_146295_m - k2 - 6;
        }
        this.field_73735_i = 300.0f;
        this.field_146296_j.field_77023_b = 300.0f;
        final int l2 = -267386864;
        this.func_73733_a(i1 - 3, j1 - 4, i1 + k + 3, j1 - 3, l2, l2);
        this.func_73733_a(i1 - 3, j1 + k2 + 3, i1 + k + 3, j1 + k2 + 4, l2, l2);
        this.func_73733_a(i1 - 3, j1 - 3, i1 + k + 3, j1 + k2 + 3, l2, l2);
        this.func_73733_a(i1 - 4, j1 - 3, i1 - 3, j1 + k2 + 3, l2, l2);
        this.func_73733_a(i1 + k + 3, j1 - 3, i1 + k + 4, j1 + k2 + 3, l2, l2);
        final int i2 = 1347420415;
        final int j2 = (i2 & 0xFEFEFE) >> 1 | (i2 & 0xFF000000);
        this.func_73733_a(i1 - 3, j1 - 3 + 1, i1 - 3 + 1, j1 + k2 + 3 - 1, i2, j2);
        this.func_73733_a(i1 + k + 2, j1 - 3 + 1, i1 + k + 3, j1 + k2 + 3 - 1, i2, j2);
        this.func_73733_a(i1 - 3, j1 - 3, i1 + k + 3, j1 - 3 + 1, i2, i2);
        this.func_73733_a(i1 - 3, j1 + k2 + 2, i1 + k + 3, j1 + k2 + 3, j2, j2);
        for (int k3 = 0; k3 < list.size(); ++k3) {
            final String s2 = list.get(k3);
            font.func_175063_a(s2, (float)i1, (float)j1, -1);
            if (k3 == 0) {
                j1 += 2;
            }
            j1 += 10;
        }
        this.field_73735_i = 0.0f;
        this.field_146296_j.field_77023_b = 0.0f;
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        GlStateManager.func_179091_B();
    }
    
    public FontRenderer getFontRenderer() {
        return this.field_146289_q;
    }
    
    protected int getCenteredOffset(final String string) {
        return this.getCenteredOffset(string, this.field_146999_f / 2);
    }
    
    protected int getCenteredOffset(final String string, final int xPos) {
        return (xPos * 2 - this.field_146289_q.func_78256_a(string)) / 2;
    }
    
    public int getMouseX() {
        return this.mouseX;
    }
    
    public int getMouseY() {
        return this.mouseY;
    }
    
    static {
        guiSoundManager = FMLClientHandler.instance().getClient().func_147118_V();
    }
}
