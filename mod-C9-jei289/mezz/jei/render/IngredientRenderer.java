// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.render;

import java.awt.Color;
import mezz.jei.color.ColorNamer;
import java.util.Collection;
import com.google.common.base.Joiner;
import mezz.jei.Internal;
import mezz.jei.util.Translator;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import mezz.jei.util.Log;
import net.minecraft.client.util.ITooltipFlag;
import java.util.Iterator;
import mezz.jei.startup.ForgeModIdHelper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredientHelper;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import mezz.jei.gui.TooltipRenderer;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.client.renderer.GlStateManager;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.util.ErrorUtil;
import net.minecraft.client.Minecraft;
import mezz.jei.config.Config;
import mezz.jei.gui.ingredients.IIngredientListElement;
import java.awt.Rectangle;

public class IngredientRenderer<T>
{
    private static final int BLACKLIST_COLOR;
    private static final Rectangle DEFAULT_AREA;
    protected final IIngredientListElement<T> element;
    protected Rectangle area;
    protected int padding;
    
    public IngredientRenderer(final IIngredientListElement<T> element) {
        this.area = IngredientRenderer.DEFAULT_AREA;
        this.element = element;
    }
    
    public void setArea(final Rectangle area) {
        this.area = area;
    }
    
    public void setPadding(final int padding) {
        this.padding = padding;
    }
    
    public IIngredientListElement<T> getElement() {
        return this.element;
    }
    
    public Rectangle getArea() {
        return this.area;
    }
    
    public void renderSlow() {
        if (Config.isEditModeEnabled()) {
            renderEditMode(this.element, this.area, this.padding);
        }
        try {
            final IIngredientRenderer<T> ingredientRenderer = this.element.getIngredientRenderer();
            final T ingredient = this.element.getIngredient();
            ingredientRenderer.render(Minecraft.func_71410_x(), this.area.x + this.padding, this.area.y + this.padding, ingredient);
        }
        catch (final RuntimeException | LinkageError e) {
            throw ErrorUtil.createRenderIngredientException(e, this.element.getIngredient());
        }
    }
    
    public void drawHighlight() {
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        GlStateManager.func_179135_a(true, true, true, false);
        GuiUtils.drawGradientRect(0, this.area.x, this.area.y, this.area.x + this.area.width, this.area.y + this.area.height, -2130706433, -2130706433);
        GlStateManager.func_179135_a(true, true, true, true);
        GlStateManager.func_179126_j();
    }
    
    public void drawTooltip(final Minecraft minecraft, final int mouseX, final int mouseY) {
        final T ingredient = this.element.getIngredient();
        final IIngredientRenderer<T> ingredientRenderer = this.element.getIngredientRenderer();
        final List<String> tooltip = getTooltip(minecraft, this.element);
        final FontRenderer fontRenderer = ingredientRenderer.getFontRenderer(minecraft, ingredient);
        final IIngredientHelper<T> ingredientHelper = this.element.getIngredientHelper();
        final ItemStack itemStack = ingredientHelper.getCheatItemStack(ingredient);
        TooltipRenderer.drawHoveringText(itemStack, minecraft, tooltip, mouseX, mouseY, fontRenderer);
    }
    
    protected static <V> void renderEditMode(final IIngredientListElement<V> element, final Rectangle area, final int padding) {
        final V ingredient = element.getIngredient();
        final IIngredientHelper<V> ingredientHelper = element.getIngredientHelper();
        if (Config.isIngredientOnConfigBlacklist(ingredient, ingredientHelper)) {
            GuiScreen.func_73734_a(area.x + padding, area.y + padding, area.x + 16 + padding, area.y + 16 + padding, IngredientRenderer.BLACKLIST_COLOR);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    private static <V> List<String> getTooltip(final Minecraft minecraft, final IIngredientListElement<V> element) {
        List<String> tooltip = getIngredientTooltipSafe(minecraft, (IIngredientListElement<Object>)element);
        final V ingredient = element.getIngredient();
        final IIngredientHelper<V> ingredientHelper = element.getIngredientHelper();
        tooltip = ForgeModIdHelper.getInstance().addModNameToIngredientTooltip(tooltip, ingredient, ingredientHelper);
        int maxWidth = 150;
        for (final String tooltipLine : tooltip) {
            final int width = minecraft.field_71466_p.func_78256_a(tooltipLine);
            if (width > maxWidth) {
                maxWidth = width;
            }
        }
        if (Config.getColorSearchMode() != Config.SearchMode.DISABLED) {
            addColorSearchInfoToTooltip(minecraft, element, tooltip, maxWidth);
        }
        if (Config.isEditModeEnabled()) {
            addEditModeInfoToTooltip(minecraft, tooltip, maxWidth);
        }
        return tooltip;
    }
    
    private static <V> List<String> getIngredientTooltipSafe(final Minecraft minecraft, final IIngredientListElement<V> element) {
        final IIngredientRenderer<V> ingredientRenderer = element.getIngredientRenderer();
        final V ingredient = element.getIngredient();
        try {
            final ITooltipFlag.TooltipFlags tooltipFlag = minecraft.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL;
            return ingredientRenderer.getTooltip(minecraft, ingredient, (ITooltipFlag)tooltipFlag);
        }
        catch (final RuntimeException | LinkageError e) {
            Log.get().error("Tooltip crashed.", e);
            final List<String> tooltip = new ArrayList<String>();
            tooltip.add(TextFormatting.RED + Translator.translateToLocal("jei.tooltip.error.crash"));
            return tooltip;
        }
    }
    
    private static <V> void addColorSearchInfoToTooltip(final Minecraft minecraft, final IIngredientListElement<V> element, final List<String> tooltip, final int maxWidth) {
        final ColorNamer colorNamer = Internal.getColorNamer();
        final V ingredient = element.getIngredient();
        final IIngredientHelper<V> ingredientHelper = element.getIngredientHelper();
        final Iterable<Color> colors = ingredientHelper.getColors(ingredient);
        final Collection<String> colorNames = colorNamer.getColorNames(colors, false);
        if (!colorNames.isEmpty()) {
            final String colorNamesString = Joiner.on(", ").join((Iterable)colorNames);
            final String colorNamesLocalizedString = TextFormatting.GRAY + Translator.translateToLocalFormatted("jei.tooltip.item.colors", colorNamesString);
            tooltip.addAll(minecraft.field_71466_p.func_78271_c(colorNamesLocalizedString, maxWidth));
        }
    }
    
    private static void addEditModeInfoToTooltip(final Minecraft minecraft, final List<String> tooltip, final int maxWidth) {
        tooltip.add("");
        tooltip.add(TextFormatting.DARK_GREEN + Translator.translateToLocal("gui.jei.editMode.description"));
        final String controlKeyLocalization = Translator.translateToLocal(Minecraft.field_142025_a ? "key.jei.ctrl.mac" : "key.jei.ctrl");
        final String hideMessage = TextFormatting.GRAY + Translator.translateToLocal("gui.jei.editMode.description.hide").replace("%CTRL", controlKeyLocalization);
        tooltip.addAll(minecraft.field_71466_p.func_78271_c(hideMessage, maxWidth));
        final String hideWildMessage = TextFormatting.GRAY + Translator.translateToLocal("gui.jei.editMode.description.hide.wild").replace("%CTRL", controlKeyLocalization);
        tooltip.addAll(minecraft.field_71466_p.func_78271_c(hideWildMessage, maxWidth));
    }
    
    static {
        BLACKLIST_COLOR = Color.red.getRGB();
        DEFAULT_AREA = new Rectangle(0, 0, 16, 16);
    }
}
