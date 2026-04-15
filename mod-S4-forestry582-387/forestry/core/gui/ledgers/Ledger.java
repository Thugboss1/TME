// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.ledgers;

import forestry.core.render.ForestryResource;
import java.util.Iterator;
import java.util.List;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import forestry.core.config.SessionVars;
import forestry.core.config.Config;
import forestry.core.gui.GuiForestry;
import java.awt.Rectangle;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class Ledger
{
    protected static final int minWidth = 24;
    public static final int minHeight = 24;
    protected final int maxWidth;
    protected final int maxTextWidth;
    protected int maxHeight;
    private static final ResourceLocation ledgerTextureRight;
    private static final ResourceLocation ledgerTextureLeft;
    protected final LedgerManager manager;
    private final int fontColorHeader;
    private final int fontColorText;
    private final int fontColorSubheader;
    private final int overlayColor;
    private boolean open;
    public int currentShiftX;
    public int currentShiftY;
    protected float currentWidth;
    protected float currentHeight;
    private int x;
    private int y;
    private final ResourceLocation texture;
    private static final float msPerUpdate = 16.667f;
    private long lastUpdateTime;
    
    protected Ledger(final LedgerManager manager, final String name) {
        this(manager, name, true);
    }
    
    protected Ledger(final LedgerManager manager, final String name, final boolean rightSide) {
        this.maxHeight = 24;
        this.currentShiftX = 0;
        this.currentShiftY = 0;
        this.currentWidth = 24.0f;
        this.currentHeight = 24.0f;
        this.lastUpdateTime = 0L;
        this.manager = manager;
        if (rightSide) {
            this.texture = Ledger.ledgerTextureRight;
        }
        else {
            this.texture = Ledger.ledgerTextureLeft;
        }
        this.fontColorHeader = manager.gui.getFontColor().get("ledger." + name + ".header");
        this.fontColorSubheader = manager.gui.getFontColor().get("ledger." + name + ".subheader");
        this.fontColorText = manager.gui.getFontColor().get("ledger." + name + ".text");
        this.overlayColor = manager.gui.getFontColor().get("ledger." + name + ".background");
        this.maxWidth = Math.min(124, manager.getMaxWidth());
        this.maxTextWidth = this.maxWidth - 18;
    }
    
    public Rectangle getArea() {
        final GuiForestry gui = this.manager.gui;
        return new Rectangle(gui.getGuiLeft() + this.x, gui.getGuiTop() + this.y, (int)this.currentWidth, (int)this.currentHeight);
    }
    
    public void update() {
        long updateTime;
        if (this.lastUpdateTime == 0L) {
            this.lastUpdateTime = System.currentTimeMillis();
            updateTime = this.lastUpdateTime + Math.round(16.667f);
        }
        else {
            updateTime = System.currentTimeMillis();
        }
        final float moveAmount = Config.guiTabSpeed * (updateTime - this.lastUpdateTime) / 16.667f;
        this.lastUpdateTime = updateTime;
        if (this.open && this.currentWidth < this.maxWidth) {
            this.currentWidth += moveAmount;
            if (this.currentWidth > this.maxWidth) {
                this.currentWidth = (float)this.maxWidth;
            }
        }
        else if (!this.open && this.currentWidth > 24.0f) {
            this.currentWidth -= moveAmount;
            if (this.currentWidth < 24.0f) {
                this.currentWidth = 24.0f;
            }
        }
        if (this.open && this.currentHeight < this.maxHeight) {
            this.currentHeight += moveAmount;
            if (this.currentHeight > this.maxHeight) {
                this.currentHeight = (float)this.maxHeight;
            }
        }
        else if (!this.open && this.currentHeight > 24.0f) {
            this.currentHeight -= moveAmount;
            if (this.currentHeight < 24.0f) {
                this.currentHeight = 24.0f;
            }
        }
    }
    
    public int getHeight() {
        return Math.round(this.currentHeight);
    }
    
    public int getWidth() {
        return Math.round(this.currentWidth);
    }
    
    public void setPosition(final int x, final int y) {
        this.x = x;
        this.y = y;
    }
    
    @SideOnly(Side.CLIENT)
    public final void draw() {
        this.draw(this.x, this.y);
    }
    
    @SideOnly(Side.CLIENT)
    public abstract void draw(final int p0, final int p1);
    
    public abstract String getTooltip();
    
    public boolean handleMouseClicked(final int x, final int y, final int mouseButton) {
        return false;
    }
    
    public boolean intersects(final int mouseX, final int mouseY) {
        return mouseX >= this.currentShiftX && mouseX <= this.currentShiftX + this.currentWidth && mouseY >= this.currentShiftY && mouseY <= this.currentShiftY + this.getHeight();
    }
    
    public void setFullyOpen() {
        this.open = true;
        this.currentWidth = (float)this.maxWidth;
        this.currentHeight = (float)this.maxHeight;
    }
    
    public void toggleOpen() {
        if (this.open) {
            this.open = false;
            SessionVars.setOpenedLedger(null);
        }
        else {
            this.open = true;
            SessionVars.setOpenedLedger(this.getClass());
        }
    }
    
    public boolean isVisible() {
        return true;
    }
    
    public boolean isOpen() {
        return this.open;
    }
    
    protected boolean isFullyOpened() {
        return this.currentWidth >= this.maxWidth;
    }
    
    public void onGuiClosed() {
    }
    
    protected void drawBackground(final int x, final int y) {
        final float colorR = (this.overlayColor >> 16 & 0xFF) / 255.0f;
        final float colorG = (this.overlayColor >> 8 & 0xFF) / 255.0f;
        final float colorB = (this.overlayColor & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(colorR, colorG, colorB, 1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.texture);
        final int height = this.getHeight();
        final int width = this.getWidth();
        this.manager.gui.func_73729_b(x, y + 4, 0, 256 - height + 4, 4, height - 4);
        this.manager.gui.func_73729_b(x + 4, y, 256 - width + 4, 0, width - 4, 4);
        this.manager.gui.func_73729_b(x, y, 0, 0, 4, 4);
        this.manager.gui.func_73729_b(x + 4, y + 4, 256 - width + 4, 256 - height + 4, width - 4, height - 4);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    protected void drawSprite(final TextureAtlasSprite sprite, final int x, final int y) {
        this.drawSprite(TextureManagerForestry.getInstance().getGuiTextureMap(), sprite, x, y);
    }
    
    protected void drawSprite(final ResourceLocation textureMap, final TextureAtlasSprite sprite, final int x, final int y) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(textureMap);
        this.manager.gui.func_175175_a(x, y, sprite, 16, 16);
    }
    
    protected int drawHeader(final String string, final int x, final int y) {
        return this.drawShadowText(string, x, y, this.fontColorHeader);
    }
    
    protected int drawSubheader(final String string, final int x, final int y) {
        return this.drawShadowText(string, x, y, this.fontColorSubheader);
    }
    
    protected int drawShadowText(final String string, final int x, final int y, final int color) {
        return this.drawSplitText(string, x, y, this.maxTextWidth, color, true);
    }
    
    protected int drawSplitText(final String string, final int x, final int y, final int width) {
        return this.drawSplitText(string, x, y, width, this.fontColorText, false);
    }
    
    protected int drawSplitText(final String string, final int x, int y, final int width, final int color, final boolean shadow) {
        final int originalY = y;
        final Minecraft minecraft = Minecraft.func_71410_x();
        final List strings = minecraft.field_71466_p.func_78271_c(string, width);
        for (final Object obj : strings) {
            if (obj instanceof String) {
                minecraft.field_71466_p.func_175065_a((String)obj, (float)x, (float)y, color, shadow);
                y += minecraft.field_71466_p.field_78288_b;
            }
        }
        return y - originalY;
    }
    
    protected int drawText(final String string, final int x, final int y) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        minecraft.field_71466_p.func_78276_b(string, x, y, this.fontColorText);
        return minecraft.field_71466_p.field_78288_b;
    }
    
    static {
        ledgerTextureRight = new ForestryResource("textures/gui/ledger.png");
        ledgerTextureLeft = new ForestryResource("textures/gui/ledger_left.png");
    }
}
