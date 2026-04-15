// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core;

import ic2.core.network.NetworkManager;
import net.minecraft.tileentity.TileEntity;
import ic2.core.gui.IClickHandler;
import ic2.core.util.StackUtil;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import ic2.core.gui.MouseButton;
import java.io.IOException;
import ic2.core.gui.ScrollDirection;
import org.lwjgl.input.Mouse;
import ic2.api.upgrade.UpgradableProperty;
import java.util.Set;
import ic2.api.upgrade.IUpgradeItem;
import ic2.api.upgrade.UpgradeRegistry;
import net.minecraft.item.ItemStack;
import ic2.core.init.Localization;
import net.minecraft.util.ResourceLocation;
import ic2.api.upgrade.IUpgradableBlock;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import org.lwjgl.input.Keyboard;
import ic2.core.gui.IKeyboardDependent;
import java.util.ArrayList;
import java.util.ArrayDeque;
import net.minecraft.inventory.Container;
import ic2.core.gui.GuiElement;
import java.util.List;
import java.util.Queue;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.inventory.IInventory;

public abstract class GuiIC2<T extends ContainerBase<? extends IInventory>> extends GuiContainer
{
    private boolean fixKeyEvents;
    private boolean tick;
    private boolean background;
    private boolean mouseClick;
    private boolean mouseRelease;
    private boolean mouseScroll;
    private boolean key;
    private final Queue<Tooltip> queuedTooltips;
    protected final T container;
    protected final List<GuiElement<?>> elements;
    public static final int textHeight = 8;
    
    public GuiIC2(final T container) {
        this(container, 176, 166);
    }
    
    public GuiIC2(final T container, final int ySize) {
        this(container, 176, ySize);
    }
    
    public GuiIC2(final T container, final int xSize, final int ySize) {
        super((Container)container);
        this.fixKeyEvents = false;
        this.tick = false;
        this.background = false;
        this.mouseClick = false;
        this.mouseRelease = false;
        this.mouseScroll = false;
        this.key = false;
        this.queuedTooltips = new ArrayDeque<Tooltip>();
        this.elements = new ArrayList<GuiElement<?>>();
        this.container = container;
        this.field_147000_g = ySize;
        this.field_146999_f = xSize;
    }
    
    public T getContainer() {
        return this.container;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        for (final GuiElement<?> element : this.elements) {
            if (element instanceof IKeyboardDependent) {
                Keyboard.enableRepeatEvents(true);
                this.fixKeyEvents = true;
                break;
            }
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.tick) {
            for (final GuiElement<?> element : this.elements) {
                if (element.isEnabled()) {
                    element.tick();
                }
            }
        }
    }
    
    protected void func_146976_a(final float partialTicks, int mouseX, int mouseY) {
        mouseX -= this.field_147003_i;
        mouseY -= this.field_147009_r;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.drawBackgroundAndTitle(partialTicks, mouseX, mouseY);
        if (this.container.base instanceof IUpgradableBlock) {
            this.field_146297_k.func_110434_K().func_110577_a(new ResourceLocation("ic2", "textures/gui/infobutton.png"));
            this.drawTexturedRect(3.0, 3.0, 10.0, 10.0, 0.0, 0.0);
        }
        if (this.background) {
            for (final GuiElement<?> element : this.elements) {
                if (element.isEnabled()) {
                    element.drawBackground(mouseX, mouseY);
                }
            }
        }
    }
    
    protected void drawBackgroundAndTitle(final float partialTicks, final int mouseX, final int mouseY) {
        this.bindTexture();
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        final String name = Localization.translate(this.container.base.func_70005_c_());
        this.drawXCenteredString(this.field_146999_f / 2, 6, name, 4210752, false);
    }
    
    protected final void func_146979_b(final int mouseX, final int mouseY) {
        this.drawForegroundLayer(mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        this.flushTooltips();
    }
    
    protected void drawForegroundLayer(final int mouseX, final int mouseY) {
        if (this.container.base instanceof IUpgradableBlock) {
            this.handleUpgradeTooltip(mouseX, mouseY);
        }
        for (final GuiElement<?> element : this.elements) {
            if (element.isEnabled()) {
                element.drawForeground(mouseX, mouseY);
            }
        }
    }
    
    private void handleUpgradeTooltip(final int mouseX, final int mouseY) {
        final int areaSize = 12;
        if (mouseX < 0 || mouseX > 12 || mouseY < 0 || mouseY > 12) {
            return;
        }
        final List<String> text = new ArrayList<String>();
        text.add(Localization.translate("ic2.generic.text.upgrade"));
        for (final ItemStack stack : getCompatibleUpgrades((IUpgradableBlock)this.container.base)) {
            text.add(stack.func_82833_r());
        }
        this.drawTooltip(mouseX, mouseY, text);
    }
    
    private static List<ItemStack> getCompatibleUpgrades(final IUpgradableBlock block) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        final Set<UpgradableProperty> properties = block.getUpgradableProperties();
        for (final ItemStack stack : UpgradeRegistry.getUpgrades()) {
            final IUpgradeItem item = (IUpgradeItem)stack.func_77973_b();
            if (item.isSuitableFor(stack, properties)) {
                ret.add(stack);
            }
        }
        return ret;
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        if (this.mouseScroll) {
            final int mouseX = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c - this.field_147003_i;
            final int mouseY = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1 - this.field_147009_r;
            ScrollDirection direction;
            if (Mouse.getEventDWheel() != 0) {
                direction = ((Mouse.getDWheel() > 0) ? ScrollDirection.down : ScrollDirection.up);
            }
            else {
                direction = ScrollDirection.stopped;
            }
            for (final GuiElement<?> element : this.elements) {
                if (element.isEnabled() && element.contains(mouseX, mouseY)) {
                    element.onMouseScroll(mouseX, mouseY, direction);
                }
            }
        }
    }
    
    protected void func_73864_a(int mouseX, int mouseY, final int mouseButton) throws IOException {
        boolean handled = false;
        if (this.mouseClick) {
            final MouseButton button = MouseButton.get(mouseButton);
            if (button != null) {
                mouseX -= this.field_147003_i;
                mouseY -= this.field_147009_r;
                for (final GuiElement<?> element : this.elements) {
                    if (element.isEnabled()) {
                        handled |= element.onMouseClick(mouseX, mouseY, button, element.contains(mouseX, mouseY));
                    }
                }
                if (!handled) {
                    mouseX += this.field_147003_i;
                    mouseY += this.field_147009_r;
                }
                else {
                    this.mouseHandled = true;
                }
            }
        }
        if (!handled) {
            super.func_73864_a(mouseX, mouseY, mouseButton);
        }
    }
    
    protected void func_146286_b(int mouseX, int mouseY, final int state) {
        boolean handled = false;
        if (this.mouseRelease) {
            final MouseButton button = MouseButton.get(state);
            if (button != null) {
                mouseX -= this.field_147003_i;
                mouseY -= this.field_147009_r;
                for (final GuiElement<?> element : this.elements) {
                    if (element.isEnabled()) {
                        handled |= element.onMouseRelease(mouseX, mouseY, button, element.contains(mouseX, mouseY));
                    }
                }
                if (!handled) {
                    mouseX += this.field_147003_i;
                    mouseY += this.field_147009_r;
                }
                else {
                    this.mouseHandled = true;
                }
            }
        }
        if (!handled) {
            super.func_146286_b(mouseX, mouseY, state);
        }
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        boolean handled = false;
        if (this.key) {
            for (final GuiElement<?> element : this.elements) {
                if (element.isEnabled()) {
                    handled |= element.onKeyTyped(typedChar, keyCode);
                }
            }
            this.keyHandled = handled;
        }
        if (!handled) {
            super.func_73869_a(typedChar, keyCode);
        }
    }
    
    public void func_146281_b() {
        super.func_146281_b();
        if (this.fixKeyEvents) {
            Keyboard.enableRepeatEvents(false);
        }
    }
    
    public void drawTexturedRect(final double x, final double y, final double width, final double height, final double texX, final double texY) {
        this.drawTexturedRect(x, y, width, height, texX, texY, false);
    }
    
    public void drawTexturedRect(final double x, final double y, final double width, final double height, final double texX, final double texY, final boolean mirrorX) {
        this.drawTexturedRect(x, y, width, height, texX / 256.0, texY / 256.0, (texX + width) / 256.0, (texY + height) / 256.0, mirrorX);
    }
    
    public void drawTexturedRect(double x, double y, final double width, final double height, double uS, final double vS, double uE, final double vE, final boolean mirrorX) {
        x += this.field_147003_i;
        y += this.field_147009_r;
        final double xE = x + width;
        final double yE = y + height;
        if (mirrorX) {
            final double tmp = uS;
            uS = uE;
            uE = tmp;
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldrenderer = tessellator.func_178180_c();
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b(x, y, (double)this.field_73735_i).func_187315_a(uS, vS).func_181675_d();
        worldrenderer.func_181662_b(x, yE, (double)this.field_73735_i).func_187315_a(uS, vE).func_181675_d();
        worldrenderer.func_181662_b(xE, yE, (double)this.field_73735_i).func_187315_a(uE, vE).func_181675_d();
        worldrenderer.func_181662_b(xE, y, (double)this.field_73735_i).func_187315_a(uE, vS).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawSprite(double x, double y, final double width, final double height, TextureAtlasSprite sprite, final int color, double scale, final boolean fixRight, final boolean fixBottom) {
        if (sprite == null) {
            sprite = this.field_146297_k.func_147117_R().func_174944_f();
        }
        x += this.field_147003_i;
        y += this.field_147009_r;
        scale *= 16.0;
        final double spriteUS = sprite.func_94209_e();
        final double spriteVS = sprite.func_94206_g();
        final double spriteWidth = sprite.func_94212_f() - spriteUS;
        final double spriteHeight = sprite.func_94210_h() - spriteVS;
        final int a = color >>> 24 & 0xFF;
        final int r = color >>> 16 & 0xFF;
        final int g = color >>> 8 & 0xFF;
        final int b = color & 0xFF;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        double maxWidth;
        for (double xS = x; xS < x + width; xS += maxWidth) {
            double uS;
            if (xS == x && fixRight && (maxWidth = width % scale) > 0.0) {
                uS = spriteUS + spriteWidth * (1.0 - maxWidth / scale);
            }
            else {
                maxWidth = scale;
                uS = spriteUS;
            }
            final double xE = Math.min(xS + maxWidth, x + width);
            final double uE = uS + (xE - xS) / scale * spriteWidth;
            double maxHeight;
            for (double yS = y; yS < y + height; yS += maxHeight) {
                double vS;
                if (yS == y && fixBottom && (maxHeight = height % scale) > 0.0) {
                    vS = spriteVS + spriteHeight * (1.0 - maxHeight / scale);
                }
                else {
                    maxHeight = scale;
                    vS = spriteVS;
                }
                final double yE = Math.min(yS + maxHeight, y + height);
                final double vE = vS + (yE - yS) / scale * spriteHeight;
                buffer.func_181662_b(xS, yS, (double)this.field_73735_i).func_187315_a(uS, vS).func_181669_b(r, g, b, a).func_181675_d();
                buffer.func_181662_b(xS, yE, (double)this.field_73735_i).func_187315_a(uS, vE).func_181669_b(r, g, b, a).func_181675_d();
                buffer.func_181662_b(xE, yE, (double)this.field_73735_i).func_187315_a(uE, vE).func_181669_b(r, g, b, a).func_181675_d();
                buffer.func_181662_b(xE, yS, (double)this.field_73735_i).func_187315_a(uE, vS).func_181669_b(r, g, b, a).func_181675_d();
            }
        }
        tessellator.func_78381_a();
    }
    
    public void drawItem(final int x, final int y, final ItemStack stack) {
        this.field_146296_j.func_175042_a(stack, this.field_147003_i + x, this.field_147009_r + y);
    }
    
    public void drawItemStack(final int x, final int y, final ItemStack stack) {
        this.drawItem(x, y, stack);
        this.field_146296_j.func_180453_a(this.field_146289_q, stack, this.field_147003_i + x, this.field_147009_r + y, (String)null);
    }
    
    public void drawColoredRect(int x, int y, final int width, final int height, final int color) {
        x += this.field_147003_i;
        y += this.field_147009_r;
        func_73734_a(x, y, x + width, y + height, color);
    }
    
    public int drawString(final int x, final int y, final String text, final int color, final boolean shadow) {
        return this.field_146289_q.func_175065_a(text, (float)(this.field_147003_i + x), (float)(this.field_147009_r + y), color, shadow) - this.field_147003_i;
    }
    
    public void drawXCenteredString(final int x, final int y, final String text, final int color, final boolean shadow) {
        this.drawCenteredString(x, y, text, color, shadow, true, false);
    }
    
    public void drawXYCenteredString(final int x, final int y, final String text, final int color, final boolean shadow) {
        this.drawCenteredString(x, y, text, color, shadow, true, true);
    }
    
    public void drawCenteredString(int x, int y, final String text, final int color, final boolean shadow, final boolean centerX, final boolean centerY) {
        if (centerX) {
            x -= this.getStringWidth(text) / 2;
        }
        if (centerY) {
            y -= 4;
        }
        this.field_146289_q.func_78276_b(text, this.field_147003_i + x, this.field_147009_r + y, color);
    }
    
    public int getStringWidth(final String text) {
        return this.field_146289_q.func_78256_a(text);
    }
    
    public String trimStringToWidth(final String text, final int width) {
        return this.field_146289_q.func_78262_a(text, width, false);
    }
    
    public String trimStringToWidthReverse(final String text, final int width) {
        return this.field_146289_q.func_78262_a(text, width, true);
    }
    
    public void drawTooltip(final int x, final int y, final List<String> text) {
        this.queuedTooltips.add(new Tooltip(text, x, y));
    }
    
    public void drawTooltip(final int x, final int y, final ItemStack stack) {
        assert !StackUtil.isEmpty(stack);
        this.func_146285_a(stack, x, y);
    }
    
    protected void flushTooltips() {
        for (final Tooltip tooltip : this.queuedTooltips) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.func_146283_a((List)tooltip.text, tooltip.x, tooltip.y);
            GlStateManager.func_179140_f();
        }
        this.queuedTooltips.clear();
    }
    
    protected void addElement(final GuiElement<?> element) {
        this.elements.add(element);
        if (!this.tick || !this.background || !this.mouseClick || !this.mouseRelease || !this.mouseScroll || !this.key) {
            final GuiElement.Subscriptions subs = element.getSubscriptions();
            if (!this.tick) {
                this.tick = subs.tick;
            }
            if (!this.background) {
                this.background = subs.background;
            }
            if (!this.mouseClick) {
                this.mouseClick = subs.mouseClick;
            }
            if (!this.mouseRelease) {
                this.mouseRelease = subs.mouseRelease;
            }
            if (!this.mouseScroll) {
                this.mouseScroll = subs.mouseScroll;
            }
            if (!this.key) {
                this.key = subs.key;
            }
        }
    }
    
    protected final void bindTexture() {
        this.field_146297_k.func_110434_K().func_110577_a(this.getTexture());
    }
    
    protected IClickHandler createEventSender(final int event) {
        if (this.container.base instanceof TileEntity) {
            return new IClickHandler() {
                @Override
                public void onClick(final MouseButton button) {
                    IC2.network.get(false).initiateClientTileEntityEvent((TileEntity)GuiIC2.this.container.base, event);
                }
            };
        }
        throw new IllegalArgumentException("not applicable for " + this.container.base);
    }
    
    protected abstract ResourceLocation getTexture();
    
    private static class Tooltip
    {
        final int x;
        final int y;
        final List<String> text;
        
        Tooltip(final List<String> text, final int x, final int y) {
            this.text = text;
            this.x = x;
            this.y = y;
        }
    }
}
