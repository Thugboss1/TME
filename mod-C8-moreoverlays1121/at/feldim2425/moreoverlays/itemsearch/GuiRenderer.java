// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.itemsearch;

import at.feldim2425.moreoverlays.config.Config;
import com.google.common.collect.UnmodifiableIterator;
import at.feldim2425.moreoverlays.api.itemsearch.SlotHandler;
import net.minecraft.inventory.Slot;
import com.google.common.collect.HashBiMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import java.lang.reflect.Field;
import at.feldim2425.moreoverlays.MoreOverlays;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.GuiScreen;
import at.feldim2425.moreoverlays.api.itemsearch.IViewSlot;
import com.google.common.collect.BiMap;

public class GuiRenderer
{
    public static final GuiRenderer INSTANCE;
    private static final float OVERLAY_ZLEVEL = 299.0f;
    private static final int TEXT_FADEOUT = 20;
    private static final int FRAME_RADIUS = 1;
    private static boolean enabled;
    private static String lastFilterText;
    private static boolean emptyFilter;
    private static BiMap<Integer, IViewSlot> views;
    private static int highlightTicks;
    private boolean isCreative;
    private boolean allowRender;
    private int guiOffsetX;
    private int guiOffsetY;
    
    public GuiRenderer() {
        this.isCreative = false;
        this.allowRender = false;
        this.guiOffsetX = 0;
        this.guiOffsetY = 0;
    }
    
    public void guiInit(final GuiScreen gui) {
        if (!this.canShowIn(gui)) {
            return;
        }
        GuiRenderer.highlightTicks = 0;
        try {
            final Field left = ReflectionHelper.findField((Class)GuiContainer.class, new String[] { "field_147003_i", "guiLeft" });
            left.setAccessible(true);
            this.guiOffsetX = left.getInt(gui);
            final Field top = ReflectionHelper.findField((Class)GuiContainer.class, new String[] { "field_147009_r", "guiTop" });
            top.setAccessible(true);
            this.guiOffsetY = top.getInt(gui);
        }
        catch (final Exception e) {
            MoreOverlays.logger.error("Something went wrong. Tried to load gui coords with java reflection. Gui class: " + gui.getClass().getName());
            e.printStackTrace();
        }
    }
    
    public void guiOpen(final GuiScreen gui) {
        this.isCreative = (gui instanceof GuiContainerCreative);
    }
    
    public void preDraw() {
        final GuiScreen guiscr = Minecraft.func_71410_x().field_71462_r;
        final GuiTextField textField = JeiModule.getJEITextField();
        if (this.canShowIn(guiscr)) {
            this.allowRender = true;
            if (textField != null && GuiRenderer.enabled) {
                this.drawSearchFrame(textField);
            }
        }
    }
    
    public void postDraw() {
        final GuiScreen guiscr = Minecraft.func_71410_x().field_71462_r;
        if (this.allowRender && this.canShowIn(guiscr)) {
            this.allowRender = false;
            this.drawSlotOverlay((GuiContainer)guiscr);
        }
    }
    
    private void drawSearchFrame(final GuiTextField textField) {
        RenderHelper.func_74518_a();
        GlStateManager.func_179141_d();
        GlStateManager.func_179126_j();
        GlStateManager.func_179090_x();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder buffer = tess.func_178180_c();
        GlStateManager.func_179131_c(1.0f, 1.0f, 0.0f, 1.0f);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        buffer.func_181662_b((double)(textField.field_146209_f + textField.field_146218_h + 1), (double)(textField.field_146210_g - 1), 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f - 1), (double)(textField.field_146210_g - 1), 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f - 1), (double)textField.field_146210_g, 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f + textField.field_146218_h + 1), (double)textField.field_146210_g, 1000.0).func_181675_d();
        buffer.func_181662_b((double)textField.field_146209_f, (double)textField.field_146210_g, 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f - 1), (double)textField.field_146210_g, 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f - 1), (double)(textField.field_146210_g + textField.field_146219_i), 1000.0).func_181675_d();
        buffer.func_181662_b((double)textField.field_146209_f, (double)(textField.field_146210_g + textField.field_146219_i), 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f + textField.field_146218_h + 1), (double)(textField.field_146210_g + textField.field_146219_i), 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f - 1), (double)(textField.field_146210_g + textField.field_146219_i), 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f - 1), (double)(textField.field_146210_g + textField.field_146219_i + 1), 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f + textField.field_146218_h + 1), (double)(textField.field_146210_g + textField.field_146219_i + 1), 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f + textField.field_146218_h + 1), (double)textField.field_146210_g, 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f + textField.field_146218_h), (double)textField.field_146210_g, 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f + textField.field_146218_h), (double)(textField.field_146210_g + textField.field_146219_i), 1000.0).func_181675_d();
        buffer.func_181662_b((double)(textField.field_146209_f + textField.field_146218_h + 1), (double)(textField.field_146210_g + textField.field_146219_i), 1000.0).func_181675_d();
        tess.func_78381_a();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179084_k();
        GlStateManager.func_179121_F();
        GlStateManager.func_179098_w();
    }
    
    public void renderTooltip(final ItemStack stack) {
        final GuiScreen guiscr = Minecraft.func_71410_x().field_71462_r;
        if (this.allowRender && this.canShowIn(guiscr)) {
            final GuiContainer gui = (GuiContainer)guiscr;
            if (gui.getSlotUnderMouse() != null && gui.getSlotUnderMouse().func_75216_d() && gui.getSlotUnderMouse().func_75211_c().equals(stack)) {
                this.allowRender = false;
                this.drawSlotOverlay((GuiContainer)guiscr);
            }
        }
    }
    
    private void drawSlotOverlay(final GuiContainer gui) {
        RenderHelper.func_74518_a();
        GlStateManager.func_179141_d();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (!GuiRenderer.enabled || this.isCreative || GuiRenderer.views == null || GuiRenderer.views.isEmpty()) {
            return;
        }
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder renderer = tess.func_178180_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 0.5f);
        renderer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        for (final Map.Entry<Integer, IViewSlot> slot : GuiRenderer.views.entrySet()) {
            final int px = slot.getValue().getRenderPosX(this.guiOffsetX, this.guiOffsetY);
            final int py = slot.getValue().getRenderPosY(this.guiOffsetX, this.guiOffsetY);
            renderer.func_181662_b((double)(px + 16 + this.guiOffsetX), (double)(py + this.guiOffsetY), 299.0).func_181675_d();
            renderer.func_181662_b((double)(px + this.guiOffsetX), (double)(py + this.guiOffsetY), 299.0).func_181675_d();
            renderer.func_181662_b((double)(px + this.guiOffsetX), (double)(py + 16 + this.guiOffsetY), 299.0).func_181675_d();
            renderer.func_181662_b((double)(px + 16 + this.guiOffsetX), (double)(py + 16 + this.guiOffsetY), 299.0).func_181675_d();
        }
        tess.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179084_k();
    }
    
    public boolean canShowIn(final GuiScreen gui) {
        return gui instanceof GuiContainer && !this.isCreative && ((GuiContainer)gui).field_147002_h != null && !((GuiContainer)gui).field_147002_h.field_75151_b.isEmpty();
    }
    
    private void checkSlots(final GuiContainer container) {
        if (GuiRenderer.views == null) {
            GuiRenderer.views = (BiMap<Integer, IViewSlot>)HashBiMap.create();
        }
        else {
            GuiRenderer.views.clear();
        }
        for (final Slot slot : container.field_147002_h.field_75151_b) {
            final IViewSlot slotv = SlotHandler.INSTANCE.getViewSlot(container, slot);
            if (slotv.canSearch()) {
                if (this.isSearchedItem(slot.func_75211_c())) {
                    continue;
                }
                GuiRenderer.views.forcePut((Object)slot.field_75222_d, (Object)slotv);
            }
        }
    }
    
    private boolean isSearchedItem(final ItemStack stack) {
        if (GuiRenderer.emptyFilter) {
            return true;
        }
        if (stack.func_190926_b()) {
            return false;
        }
        for (final Object ingredient : JeiModule.filter.getFilteredIngredients()) {
            if (ingredient instanceof ItemStack) {
                final ItemStack stack2 = (ItemStack)ingredient;
                if ((stack2.func_77969_a(stack) || (stack2.func_185136_b(stack2) && stack2.func_77973_b().func_77645_m())) && this.matchNBT(stack, stack2)) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    private boolean matchNBT(final ItemStack a, final ItemStack b) {
        return !Config.itemsearch_matchNbt.contains((a.func_77973_b().getRegistryName() == null) ? "" : a.func_77973_b().getRegistryName().toString()) || (a.func_77942_o() == b.func_77942_o() && (!a.func_77942_o() || a.func_77978_p().equals((Object)b.func_77978_p())));
    }
    
    public void tick() {
        if (!this.canShowIn(Minecraft.func_71410_x().field_71462_r)) {
            return;
        }
        if (GuiRenderer.enabled && !JeiModule.filter.getFilterText().equals(GuiRenderer.lastFilterText)) {
            GuiRenderer.lastFilterText = JeiModule.filter.getFilterText();
            GuiRenderer.emptyFilter = GuiRenderer.lastFilterText.replace(" ", "").isEmpty();
        }
        if (GuiRenderer.enabled && Minecraft.func_71410_x().field_71462_r instanceof GuiContainer) {
            this.checkSlots((GuiContainer)Minecraft.func_71410_x().field_71462_r);
        }
        else if (GuiRenderer.views != null) {
            GuiRenderer.views.clear();
        }
        if (GuiRenderer.highlightTicks > 0) {
            --GuiRenderer.highlightTicks;
        }
    }
    
    public void toggleMode() {
        GuiRenderer.enabled = !GuiRenderer.enabled;
        if (GuiRenderer.enabled) {
            GuiRenderer.lastFilterText = JeiModule.filter.getFilterText();
            GuiRenderer.emptyFilter = GuiRenderer.lastFilterText.replace(" ", "").isEmpty();
        }
        else {
            GuiRenderer.lastFilterText = "";
        }
        GuiRenderer.highlightTicks = 20;
    }
    
    public boolean isEnabled() {
        return GuiRenderer.enabled;
    }
    
    static {
        INSTANCE = new GuiRenderer();
        GuiRenderer.enabled = false;
        GuiRenderer.lastFilterText = "";
        GuiRenderer.emptyFilter = true;
        GuiRenderer.views = (BiMap<Integer, IViewSlot>)HashBiMap.create();
        GuiRenderer.highlightTicks = 0;
    }
}
