// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei;

import net.minecraft.client.gui.Gui;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mekanism.client.jei.gas.GasStackRenderer;
import mekanism.api.gas.GasStack;
import mezz.jei.api.gui.IGuiIngredientGroup;
import java.util.Collections;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.Minecraft;
import mekanism.common.util.LangUtils;
import mekanism.client.gui.element.gauge.GuiGauge;
import mekanism.common.util.MekanismUtils;
import java.util.HashSet;
import mekanism.client.gui.element.GuiElement;
import java.util.Set;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.ITickTimer;
import javax.annotation.Nullable;
import mekanism.client.gui.element.GuiProgress;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.IGuiHelper;
import mekanism.client.gui.IGuiWrapper;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeWrapper;

public abstract class BaseRecipeCategory<WRAPPER extends IRecipeWrapper> implements IRecipeCategory<WRAPPER>, IGuiWrapper
{
    private static final GuiDummy gui;
    private IGuiHelper guiHelper;
    protected ResourceLocation guiLocation;
    @Nullable
    protected GuiProgress.ProgressBar progressBar;
    protected ITickTimer timer;
    protected int xOffset;
    protected int yOffset;
    protected IDrawable fluidOverlayLarge;
    protected IDrawable fluidOverlaySmall;
    protected Set<GuiElement> guiElements;
    private String recipeName;
    private String unlocalizedName;
    private final IDrawable background;
    
    protected BaseRecipeCategory(final IGuiHelper helper, final String guiTexture, final String name, final String unlocalized, @Nullable final GuiProgress.ProgressBar progress, final int xOffset, final int yOffset, final int width, final int height) {
        this.guiElements = new HashSet<GuiElement>();
        this.guiHelper = helper;
        this.guiLocation = new ResourceLocation(guiTexture);
        this.progressBar = progress;
        this.recipeName = name;
        this.unlocalizedName = unlocalized;
        this.timer = helper.createTickTimer(20, 20, false);
        final ResourceLocation resource = MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, GuiGauge.Type.STANDARD.textureLocation);
        this.fluidOverlayLarge = (IDrawable)this.guiHelper.createDrawable(resource, 19, 1, 16, 59);
        this.fluidOverlaySmall = (IDrawable)this.guiHelper.createDrawable(resource, 19, 1, 16, 29);
        this.addGuiElements();
        this.xOffset = xOffset;
        this.yOffset = yOffset;
        this.background = (IDrawable)this.guiHelper.createDrawable(this.guiLocation, xOffset, yOffset, width, height);
    }
    
    public String getUid() {
        return this.recipeName;
    }
    
    public String getTitle() {
        return LangUtils.localize(this.unlocalizedName);
    }
    
    public String getModName() {
        return "Mekanism";
    }
    
    public void drawExtras(final Minecraft minecraft) {
        minecraft.field_71446_o.func_110577_a(this.guiLocation);
        this.guiElements.forEach(e -> e.renderBackground(0, 0, -this.xOffset, -this.yOffset));
    }
    
    public void drawTexturedRect(final int x, final int y, final int u, final int v, final int w, final int h) {
        BaseRecipeCategory.gui.func_73729_b(x, y, u, v, w, h);
    }
    
    public void drawTexturedRectFromIcon(final int x, final int y, final TextureAtlasSprite icon, final int w, final int h) {
        BaseRecipeCategory.gui.func_175175_a(x, y, icon, w, h);
    }
    
    public void displayTooltip(final String s, final int xAxis, final int yAxis) {
    }
    
    public void displayTooltips(final List<String> list, final int xAxis, final int yAxis) {
    }
    
    public FontRenderer getFont() {
        return null;
    }
    
    protected void addGuiElements() {
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public IDrawable getIcon() {
        return null;
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return Collections.emptyList();
    }
    
    protected void initGas(final IGuiIngredientGroup<GasStack> group, final int slot, final boolean input, final int x, final int y, final int width, final int height, @Nullable final GasStack stack, final boolean overlay) {
        if (stack == null) {
            return;
        }
        final IDrawable fluidOverlay = (height > 50) ? this.fluidOverlayLarge : this.fluidOverlaySmall;
        final GasStackRenderer renderer = new GasStackRenderer(stack.amount, false, width, height, overlay ? fluidOverlay : null);
        group.init(slot, input, (IIngredientRenderer)renderer, x, y, width, height, 0, 0);
        group.set(slot, (Object)stack);
    }
    
    static {
        gui = new GuiDummy();
    }
    
    public static class GuiDummy extends Gui
    {
    }
}
