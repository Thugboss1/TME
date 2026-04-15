// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft;

import binnie.core.gui.KeyBindings;
import org.lwjgl.input.Keyboard;
import net.minecraft.entity.player.EntityPlayer;
import java.io.IOException;
import org.lwjgl.input.Mouse;
import binnie.core.gui.events.EventKey;
import javax.annotation.Nullable;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.events.Event;
import binnie.core.gui.events.EventMouse;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTException;
import binnie.core.util.Log;
import net.minecraft.nbt.JsonToNBT;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import net.minecraftforge.fml.client.config.GuiUtils;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.entity.player.InventoryPlayer;
import binnie.core.gui.Tooltip;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.renderer.RenderUtil;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import binnie.core.api.gui.IPoint;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.Container;
import java.util.regex.Pattern;
import net.minecraft.item.ItemStack;
import binnie.core.gui.geometry.Point;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiCraftGUI extends GuiContainer
{
    private final Point mousePos;
    private final Window window;
    private ItemStack draggedItem;
    private static final Pattern PATTERN_NBT_CONTENT;
    
    public GuiCraftGUI(final Window window) {
        super((Container)window.getContainer());
        this.mousePos = Point.ZERO;
        this.window = window;
        this.draggedItem = ItemStack.field_190927_a;
        this.resize(window.getSize());
    }
    
    public void func_73876_c() {
        this.window.updateClient();
    }
    
    public Minecraft getMinecraft() {
        return this.field_146297_k;
    }
    
    protected void func_146976_a(final float var1, final int var2, final int var3) {
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146297_k.field_71439_g.field_71070_bA = this.field_147002_h;
        this.field_147003_i = (this.field_146294_l - this.field_146999_f) / 2;
        this.field_147009_r = (this.field_146295_m - this.field_147000_g) / 2;
        this.window.setSize(new Point(this.field_146999_f, this.field_147000_g));
        this.window.setPosition(new Point(this.field_147003_i, this.field_147009_r));
        this.window.initGui();
    }
    
    public ItemStack getDraggedItem() {
        return this.draggedItem;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.window.setMousePosition(mouseX - this.window.getPosition().xPos(), mouseY - this.window.getPosition().yPos());
        this.func_146276_q_();
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        this.field_73735_i = 10.0f;
        this.window.render(this.field_146294_l, this.field_146295_m);
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        final InventoryPlayer playerInventory = this.field_146297_k.field_71439_g.field_71071_by;
        this.draggedItem = playerInventory.func_70445_o();
        if (!this.draggedItem.func_190926_b()) {
            GlStateManager.func_179109_b(0.0f, 0.0f, 200.0f);
            RenderUtil.drawItem(new Point(mouseX - 8, mouseY - 8), this.draggedItem, false);
        }
        RenderHelper.func_74520_c();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        if (this.draggedItem.func_190926_b()) {
            final ITooltipFlag tooltipFlag = (ITooltipFlag)(this.field_146297_k.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL);
            final MinecraftTooltip tooltip = new MinecraftTooltip();
            final boolean helpMode = this.isHelpMode();
            if (helpMode || this.showBasicHelpTooltips()) {
                tooltip.setType(Tooltip.Type.HELP);
                final ITooltipFlag helpTooltipFlag = (ITooltipFlag)(helpMode ? ITooltipFlag.TooltipFlags.ADVANCED : tooltipFlag);
                if (!this.window.getHelpTooltip(tooltip, helpTooltipFlag)) {
                    this.window.getTooltip(tooltip, tooltipFlag);
                }
            }
            else {
                tooltip.setType(Tooltip.Type.STANDARD);
                this.window.getTooltip(tooltip, tooltipFlag);
            }
            if (tooltip.exists()) {
                this.renderTooltip(new Point(mouseX, mouseY), tooltip);
            }
        }
        this.field_73735_i = 0.0f;
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
    }
    
    public void renderTooltip(final Point mousePosition, final MinecraftTooltip tooltip) {
        final int mouseX = mousePosition.xPos();
        final int mouseY = mousePosition.yPos();
        final FontRenderer font = this.getFontRenderer();
        final ItemStack itemStack = tooltip.getItemStack();
        boolean containsItemRender = false;
        final List<String> textLines = new ArrayList<String>();
        for (final String string : tooltip.getList()) {
            if (string != null) {
                if (!string.contains("~~~")) {
                    textLines.addAll(font.func_78271_c(string, tooltip.getMaxWidth()));
                }
                else {
                    textLines.add(string);
                    containsItemRender = true;
                }
            }
        }
        int tooltipTextWidth = 0;
        for (final String textLine : textLines) {
            int textLineWidth = font.func_78256_a(textLine);
            if (textLine.contains("~~~")) {
                textLineWidth = 12 + font.func_78256_a(GuiCraftGUI.PATTERN_NBT_CONTENT.matcher(textLine).replaceAll(""));
            }
            if (textLineWidth > tooltipTextWidth) {
                tooltipTextWidth = textLineWidth;
            }
        }
        if (!containsItemRender) {
            GuiUtils.drawHoveringText(itemStack, (List)textLines, mouseX, mouseY, this.field_146294_l, this.field_146295_m, tooltip.getMaxWidth(), font);
        }
        else {
            this.drawHoveringText(itemStack, textLines, mouseX, mouseY, font, tooltipTextWidth, tooltip);
        }
    }
    
    private void drawHoveringText(@Nonnull final ItemStack itemStack, List<String> textLines, final int mouseX, final int mouseY, final FontRenderer font, int tooltipTextWidth, final MinecraftTooltip tooltip) {
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        boolean needsWrap = false;
        final int maxTextWidth = tooltip.getMaxWidth();
        int titleLinesCount = 1;
        int tooltipX = mouseX + 12;
        if (tooltipX + tooltipTextWidth + 4 > this.field_146294_l) {
            tooltipX = mouseX - 16 - tooltipTextWidth;
            if (tooltipX < 4) {
                if (mouseX > this.field_146294_l / 2) {
                    tooltipTextWidth = mouseX - 12 - 8;
                }
                else {
                    tooltipTextWidth = this.field_146294_l - 16 - mouseX;
                }
                needsWrap = true;
            }
        }
        if (maxTextWidth > 0 && tooltipTextWidth > maxTextWidth) {
            tooltipTextWidth = maxTextWidth;
            needsWrap = true;
        }
        if (needsWrap) {
            int wrappedTooltipWidth = 0;
            final List<String> wrappedTextLines = new ArrayList<String>();
            for (int i = 0; i < textLines.size(); ++i) {
                final String textLine = textLines.get(i);
                final List<String> wrappedLine = font.func_78271_c(textLine, tooltipTextWidth);
                if (i == 0) {
                    titleLinesCount = wrappedLine.size();
                }
                for (final String line : wrappedLine) {
                    int lineWidth = font.func_78256_a(line);
                    if (textLine.contains("~~~")) {
                        lineWidth = 12 + font.func_78256_a(GuiCraftGUI.PATTERN_NBT_CONTENT.matcher(textLine).replaceAll(""));
                    }
                    if (lineWidth > wrappedTooltipWidth) {
                        wrappedTooltipWidth = lineWidth;
                    }
                    wrappedTextLines.add(line);
                }
            }
            tooltipTextWidth = wrappedTooltipWidth;
            textLines = wrappedTextLines;
            if (mouseX > this.field_146294_l / 2) {
                tooltipX = mouseX - 16 - tooltipTextWidth;
            }
            else {
                tooltipX = mouseX + 12;
            }
        }
        int tooltipY = mouseY - 12;
        int tooltipHeight = 8;
        if (textLines.size() > 1) {
            tooltipHeight += 2 + (textLines.size() - 1) * 10;
            if (textLines.size() > titleLinesCount) {
                tooltipHeight += 2;
            }
        }
        if (tooltipY + tooltipHeight + 6 > this.field_146295_m) {
            tooltipY = this.field_146295_m - tooltipHeight - 6;
        }
        this.field_73735_i = 300.0f;
        final int backgroundColor = -267386864;
        this.func_73733_a(tooltipX - 3, tooltipY - 4, tooltipX + tooltipTextWidth + 3, tooltipY - 3, -267386864, -267386864);
        this.func_73733_a(tooltipX - 3, tooltipY + tooltipHeight + 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 4, -267386864, -267386864);
        this.func_73733_a(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, -267386864, -267386864);
        this.func_73733_a(tooltipX - 4, tooltipY - 3, tooltipX - 3, tooltipY + tooltipHeight + 3, -267386864, -267386864);
        this.func_73733_a(tooltipX + tooltipTextWidth + 3, tooltipY - 3, tooltipX + tooltipTextWidth + 4, tooltipY + tooltipHeight + 3, -267386864, -267386864);
        final int borderColorStart = 1342177280 + MinecraftTooltip.getOutline(tooltip.getType());
        final int borderColorEnd = (borderColorStart & 0xFEFEFE) >> 1 | (borderColorStart & 0xFF000000);
        this.func_73733_a(tooltipX - 3, tooltipY - 3 + 1, tooltipX - 3 + 1, tooltipY + tooltipHeight + 3 - 1, borderColorStart, borderColorEnd);
        this.func_73733_a(tooltipX + tooltipTextWidth + 2, tooltipY - 3 + 1, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3 - 1, borderColorStart, borderColorEnd);
        this.func_73733_a(tooltipX - 3, tooltipY - 3, tooltipX + tooltipTextWidth + 3, tooltipY - 3 + 1, borderColorStart, borderColorStart);
        this.func_73733_a(tooltipX - 3, tooltipY + tooltipHeight + 2, tooltipX + tooltipTextWidth + 3, tooltipY + tooltipHeight + 3, borderColorEnd, borderColorEnd);
        for (int lineNumber = 0; lineNumber < textLines.size(); ++lineNumber) {
            String line = textLines.get(lineNumber);
            if (lineNumber == 0) {
                line = MinecraftTooltip.getTitle(tooltip.getType()) + line;
            }
            else {
                line = MinecraftTooltip.getBody(tooltip.getType()) + line;
            }
            if (line.contains("~~~")) {
                this.drawItem(line, tooltipX, tooltipY);
                line = "   " + GuiCraftGUI.PATTERN_NBT_CONTENT.matcher(line).replaceAll("");
            }
            font.func_175063_a(line, (float)tooltipX, (float)tooltipY, -1);
            if (lineNumber + 1 == titleLinesCount) {
                tooltipY += 2;
            }
            tooltipY += 10;
        }
        this.field_73735_i = 0.0f;
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        RenderHelper.func_74519_b();
        GlStateManager.func_179091_B();
    }
    
    private void drawItem(final String line, final int tooltipX, final int tooltipY) {
        final String itemTag = line.split("~~~")[1];
        try {
            final NBTTagCompound nbt = JsonToNBT.func_180713_a(itemTag);
            final ItemStack stack = new ItemStack(nbt);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)tooltipX, tooltipY - 1.5f, 0.0f);
            GlStateManager.func_179152_a(0.6f, 0.6f, 1.0f);
            RenderUtil.drawItem(Point.ZERO, stack, false);
            GlStateManager.func_179121_F();
        }
        catch (final NBTException e) {
            Log.error("Failed to draw item for line: '{}'", line, e);
        }
    }
    
    protected void func_73864_a(final int x, final int y, final int button) {
        IWidget origin = this.window;
        if (this.window.getMousedOverWidget() != null) {
            origin = this.window.getMousedOverWidget();
        }
        this.window.callEvent(new EventMouse.Down(origin, x, y, button));
    }
    
    @Nullable
    public IWidget getWidgetUnderMouse() {
        return this.window.getMousedOverWidget();
    }
    
    protected void func_73869_a(final char c, final int key) {
        if (key == 1 || (key == this.field_146297_k.field_71474_y.field_151445_Q.func_151463_i() && this.window.getFocusedWidget() == null)) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
        final IWidget origin = (this.window.getFocusedWidget() == null) ? this.window : this.window.getFocusedWidget();
        this.window.callEvent(new EventKey.Down(origin, c, key));
    }
    
    protected void func_146273_a(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        this.mouseMovedOrUp(mouseX, mouseY, clickedMouseButton);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        this.mouseMovedOrUp(mouseX, mouseY, -1);
    }
    
    protected void mouseMovedOrUp(final int x, final int y, final int button) {
        final IWidget origin = (this.window.getMousedOverWidget() == null) ? this.window : this.window.getMousedOverWidget();
        if (button != 0) {
            this.window.callEvent(new EventMouse.Up(origin, x, y, button));
        }
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int dWheel = Mouse.getDWheel();
        if (dWheel != 0) {
            this.window.callEvent(new EventMouse.Wheel(this.window, dWheel));
        }
    }
    
    public void func_146281_b() {
        this.window.onClose();
        if (this.field_146297_k.field_71439_g != null) {
            this.field_147002_h.func_75134_a((EntityPlayer)this.field_146297_k.field_71439_g);
        }
    }
    
    public boolean isHelpMode() {
        return (Keyboard.getEventKeyState() && KeyBindings.holdForHelpTooltips.isActiveAndMatches(Keyboard.getEventKey())) || (Mouse.getEventButtonState() && KeyBindings.holdForHelpTooltips.isActiveAndMatches(Mouse.getEventButton() - 100));
    }
    
    public boolean showBasicHelpTooltips() {
        final IWidget widgetUnderMouse = this.getWidgetUnderMouse();
        return widgetUnderMouse != null && widgetUnderMouse.showBasicHelpTooltipsByDefault();
    }
    
    public FontRenderer getFontRenderer() {
        return this.field_146289_q;
    }
    
    public void resize(final IPoint size) {
        this.field_146999_f = size.xPos();
        this.field_147000_g = size.yPos();
        this.field_147003_i = (this.field_146294_l - this.field_146999_f) / 2;
        this.field_147009_r = (this.field_146295_m - this.field_147000_g) / 2;
        this.window.setPosition(new Point(this.field_147003_i, this.field_147009_r));
    }
    
    static {
        PATTERN_NBT_CONTENT = Pattern.compile("~~~(.*?)~~~");
    }
}
