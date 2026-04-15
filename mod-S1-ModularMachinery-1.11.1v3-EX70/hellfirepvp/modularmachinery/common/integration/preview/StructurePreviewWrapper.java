// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.preview;

import hellfirepvp.modularmachinery.common.item.ItemBlueprint;
import hellfirepvp.modularmachinery.common.lib.ItemsMM;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import java.util.Map;
import net.minecraft.util.math.Vec2f;
import java.util.Iterator;
import mezz.jei.gui.recipes.RecipeLayout;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockLiquid;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import hellfirepvp.modularmachinery.common.util.BlockCompatHelper;
import net.minecraft.world.World;
import java.awt.geom.Rectangle2D;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.common.lib.BlocksMM;
import hellfirepvp.modularmachinery.common.util.BlockArray;
import net.minecraft.util.math.BlockPos;
import java.awt.Rectangle;
import hellfirepvp.modularmachinery.client.util.RenderingUtils;
import com.google.common.collect.Iterables;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import java.util.Optional;
import hellfirepvp.modularmachinery.common.modifier.ModifierReplacement;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Tuple;
import java.util.LinkedList;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.gui.ScaledResolution;
import hellfirepvp.modularmachinery.client.ClientMouseJEIGuiEventHandler;
import org.lwjgl.input.Mouse;
import mezz.jei.gui.recipes.RecipesGui;
import net.minecraft.client.gui.GuiScreen;
import hellfirepvp.modularmachinery.client.ClientProxy;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.Minecraft;
import mezz.jei.api.IGuiHelper;
import hellfirepvp.modularmachinery.common.integration.ModIntegrationJEI;
import hellfirepvp.modularmachinery.client.util.DynamicMachineRenderContext;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.util.ResourceLocation;
import java.lang.reflect.Field;
import mezz.jei.api.recipe.IRecipeWrapper;

public class StructurePreviewWrapper implements IRecipeWrapper
{
    private static final Field layouts;
    private static final Field recipeLayoutWrapper;
    private static final ResourceLocation ic2TileBlock;
    public static final ResourceLocation TEXTURE_BACKGROUND;
    private final IDrawable drawableArrowDown;
    private final IDrawable drawableArrowUp;
    private final IDrawable drawable3DDisabled;
    private final IDrawable drawable3DHover;
    private final IDrawable drawable3DActive;
    private final IDrawable drawable2DDisabled;
    private final IDrawable drawable2DHover;
    private final IDrawable drawable2DActive;
    private final IDrawable drawablePopOutDisabled;
    private final IDrawable drawablePopOutHover;
    private final IDrawable drawablePopOutActive;
    private final IDrawable drawableContentsDisabled;
    private final IDrawable drawableContentsHover;
    private final IDrawable drawableContentsActive;
    private final IDrawable drawableUpgradesHover;
    private final DynamicMachine machine;
    private DynamicMachineRenderContext dynamnicContext;
    public static long lastRenderMs;
    
    public StructurePreviewWrapper(final DynamicMachine machine) {
        this.machine = machine;
        final IGuiHelper h = ModIntegrationJEI.jeiHelpers.getGuiHelper();
        this.drawableArrowDown = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 176, 0, 16, 16);
        this.drawableArrowUp = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 192, 0, 16, 16);
        this.drawable3DDisabled = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 176, 16, 16, 16);
        this.drawable3DHover = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 192, 16, 16, 16);
        this.drawable3DActive = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 208, 16, 16, 16);
        this.drawable2DDisabled = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 176, 32, 16, 16);
        this.drawable2DHover = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 192, 32, 16, 16);
        this.drawable2DActive = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 208, 32, 16, 16);
        this.drawablePopOutDisabled = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 176, 48, 16, 16);
        this.drawablePopOutHover = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 192, 48, 16, 16);
        this.drawablePopOutActive = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 208, 48, 16, 16);
        this.drawableContentsDisabled = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 176, 64, 16, 16);
        this.drawableContentsHover = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 192, 64, 16, 16);
        this.drawableContentsActive = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 208, 64, 16, 16);
        this.drawableUpgradesHover = (IDrawable)h.createDrawable(StructurePreviewWrapper.TEXTURE_BACKGROUND, 0, 145, 100, 14);
    }
    
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        if (this.dynamnicContext == null) {
            return false;
        }
        if (mouseButton == 0) {
            if (!this.dynamnicContext.doesRenderIn3D()) {
                if (mouseX >= 132 && mouseX <= 148 && mouseY >= 106 && mouseY <= 122) {
                    this.dynamnicContext.setTo3D();
                }
                if (this.dynamnicContext.hasSliceUp() && mouseX >= 150 && mouseX <= 166 && mouseY >= 102 && mouseY <= 118) {
                    this.dynamnicContext.sliceUp();
                }
                if (this.dynamnicContext.hasSliceDown() && mouseX >= 150 && mouseX <= 166 && mouseY >= 124 && mouseY <= 140) {
                    this.dynamnicContext.sliceDown();
                }
            }
            else if (mouseX >= 132 && mouseX <= 148 && mouseY >= 122 && mouseY <= 138) {
                this.dynamnicContext.setTo2D();
            }
            if (GameSettings.func_100015_a(Minecraft.func_71410_x().field_71474_y.field_74311_E) && mouseX >= 116 && mouseX <= 132 && mouseY >= 106 && mouseY < 122 && ClientProxy.renderHelper.startPreview(this.dynamnicContext)) {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)null);
            }
        }
        return false;
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final GuiScreen current = Minecraft.func_71410_x().field_71462_r;
        final World clWorld = (World)minecraft.field_71441_e;
        if (current == null || clWorld == null || !(current instanceof RecipesGui)) {
            return;
        }
        if (this.dynamnicContext == null) {
            this.dynamnicContext = DynamicMachineRenderContext.createContext(this.machine);
        }
        if (System.currentTimeMillis() - StructurePreviewWrapper.lastRenderMs >= 500L) {
            this.dynamnicContext.resetRender();
        }
        StructurePreviewWrapper.lastRenderMs = System.currentTimeMillis();
        if (GameSettings.func_100015_a(Minecraft.func_71410_x().field_71474_y.field_74311_E)) {
            if (this.dynamnicContext.getShiftSnap() == -1L) {
                this.dynamnicContext.snapSamples();
            }
        }
        else {
            this.dynamnicContext.releaseSamples();
        }
        if (this.dynamnicContext.doesRenderIn3D()) {
            if (this.isMouseOver(mouseX, mouseY, recipeWidth, recipeHeight) && Mouse.isButtonDown(0)) {
                this.dynamnicContext.rotateRender(0.25 * Mouse.getDY(), 0.25 * Mouse.getDX(), 0.0);
            }
        }
        else if (this.isMouseOver(mouseX, mouseY, recipeWidth, recipeHeight) && Mouse.isButtonDown(0)) {
            this.dynamnicContext.moveRender(0.25 * Mouse.getDX(), 0.0, -0.25 * Mouse.getDY());
        }
        if (this.isMouseOver(mouseX, mouseY, recipeWidth, recipeHeight)) {
            final int dwheel = ClientMouseJEIGuiEventHandler.eventDWheelState;
            if (dwheel < 0) {
                this.dynamnicContext.zoomOut();
            }
            else if (dwheel > 0) {
                this.dynamnicContext.zoomIn();
            }
            ClientMouseJEIGuiEventHandler.eventDWheelState = 0;
        }
        final ScaledResolution res = new ScaledResolution(minecraft);
        final RecipeLayout recipeLayout = getCurrentLayout(minecraft, (IRecipeWrapper)this);
        final int recipeY = (recipeLayout != null) ? recipeLayout.getPosY() : 0;
        final int guiLeft = (current.field_146294_l - recipeWidth) / 2;
        final int guiTop = res.func_78328_b() - recipeY - recipeHeight + 38;
        GL11.glEnable(3089);
        GL11.glScissor((guiLeft + 4) * res.func_78325_e(), guiTop * res.func_78325_e(), 160 * res.func_78325_e(), 94 * res.func_78325_e());
        final int x = 88;
        final int z = 64;
        GlStateManager.func_179147_l();
        this.dynamnicContext.renderAt(x, z);
        GL11.glDisable(3089);
        this.drawButtons(minecraft, mouseX, mouseY, 0, 0, recipeWidth, recipeHeight);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (!this.machine.getModifiers().isEmpty()) {
            minecraft.func_110434_K().func_110577_a(StructurePreviewWrapper.TEXTURE_BACKGROUND);
            this.drawableUpgradesHover.draw(minecraft, 5, 124);
            GlStateManager.func_179097_i();
            final String reqBlueprint = I18n.func_135052_a("tooltip.machinery.blueprint.upgrades", new Object[0]);
            minecraft.field_71466_p.func_78276_b(reqBlueprint, 10, 127, 4473924);
            GlStateManager.func_179126_j();
            if (mouseX >= 5 && mouseX <= 105 && mouseY >= 124 && mouseY <= 139) {
                final List<Tuple<ItemStack, String>> descriptionList = new LinkedList<Tuple<ItemStack, String>>();
                boolean first = true;
                for (final List<ModifierReplacement> modifiers : this.machine.getModifiers().values()) {
                    for (final ModifierReplacement mod : modifiers) {
                        final List<String> description = mod.getDescriptionLines();
                        if (description.isEmpty()) {
                            continue;
                        }
                        if (!first) {
                            descriptionList.add((Tuple<ItemStack, String>)new Tuple((Object)ItemStack.field_190927_a, (Object)""));
                        }
                        first = false;
                        final ItemStack stack = mod.getBlockInformation().getDescriptiveStack((this.dynamnicContext.getShiftSnap() == -1L) ? Optional.empty() : Optional.of(this.dynamnicContext.getShiftSnap()));
                        final List<String> tooltip = stack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
                        descriptionList.add((Tuple<ItemStack, String>)new Tuple((Object)stack, Iterables.getFirst((Iterable)tooltip, (Object)"")));
                        for (final String str : description) {
                            descriptionList.add((Tuple<ItemStack, String>)new Tuple((Object)ItemStack.field_190927_a, (Object)str));
                        }
                    }
                }
                RenderingUtils.renderBlueStackTooltip(mouseX, mouseY, descriptionList, minecraft.field_71466_p, Minecraft.func_71410_x().func_175599_af());
            }
        }
        minecraft.field_71466_p.func_78276_b(this.machine.getLocalizedName(), 4, 0, 2236962);
        if (this.machine.requiresBlueprint()) {
            final String reqBlueprint = I18n.func_135052_a("tooltip.machinery.blueprint.required", new Object[0]);
            minecraft.field_71466_p.func_78276_b(reqBlueprint, 6, 108, 2236962);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final Rectangle scissorFrame = new Rectangle(4, 4, 160, 94);
        if (!this.dynamnicContext.doesRenderIn3D() && scissorFrame.contains(mouseX, mouseY)) {
            final double scale = this.dynamnicContext.getScale();
            final Vec2f offset = this.dynamnicContext.getCurrentRenderOffset((float)x, (float)z);
            final int jumpWidth = 14;
            final double scaleJump = jumpWidth * scale;
            final Map<BlockPos, BlockArray.BlockInformation> slice = this.machine.getPattern().getPatternSlice(this.dynamnicContext.getRenderSlice());
            if (this.dynamnicContext.getRenderSlice() == 0) {
                slice.put(BlockPos.field_177992_a, new BlockArray.BlockInformation(Lists.newArrayList((Object[])new BlockArray.IBlockStateDescriptor[] { new BlockArray.IBlockStateDescriptor(BlocksMM.blockController.func_176223_P()) })));
            }
            for (final BlockPos pos : slice.keySet()) {
                final int xMod = pos.func_177958_n() + 1 + this.dynamnicContext.getMoveOffset().func_177958_n();
                final int zMod = pos.func_177952_p() + 1 + this.dynamnicContext.getMoveOffset().func_177952_p();
                final Rectangle2D.Double rct = new Rectangle2D.Double(offset.field_189982_i - xMod * scaleJump, offset.field_189983_j - zMod * scaleJump, scaleJump, scaleJump);
                if (rct.contains(mouseX, mouseY)) {
                    final BlockArray.BlockInformation bi = slice.get(pos);
                    IBlockState state = bi.getSampleState((this.dynamnicContext.getShiftSnap() == -1L) ? Optional.empty() : Optional.of(this.dynamnicContext.getShiftSnap()));
                    final Tuple<IBlockState, TileEntity> recovered = BlockCompatHelper.transformState(state, bi.matchingTag, new BlockArray.TileInstantiateContext((World)Minecraft.func_71410_x().field_71441_e, pos));
                    state = (IBlockState)recovered.func_76341_a();
                    final Block type = state.func_177230_c();
                    final int meta = type.func_176201_c(state);
                    ItemStack s = ItemStack.field_190927_a;
                    try {
                        if (StructurePreviewWrapper.ic2TileBlock.equals((Object)type.getRegistryName())) {
                            s = BlockCompatHelper.tryGetIC2MachineStack(state, recovered.func_76340_b());
                        }
                        else {
                            s = state.func_177230_c().getPickBlock(state, (RayTraceResult)null, (World)null, pos, (EntityPlayer)null);
                        }
                    }
                    catch (final Exception ex) {}
                    if (s.func_190926_b()) {
                        if (type instanceof BlockFluidBase) {
                            s = FluidUtil.getFilledBucket(new FluidStack(((BlockFluidBase)type).getFluid(), 1000));
                        }
                        else if (type instanceof BlockLiquid) {
                            final Material m = state.func_185904_a();
                            if (m == Material.field_151586_h) {
                                s = new ItemStack(Items.field_151131_as);
                            }
                            else if (m == Material.field_151587_i) {
                                s = new ItemStack(Items.field_151129_at);
                            }
                            else {
                                s = ItemStack.field_190927_a;
                            }
                        }
                        else {
                            final Item i = Item.func_150898_a(type);
                            if (i == Items.field_190931_a) {
                                continue;
                            }
                            if (i.func_77614_k()) {
                                s = new ItemStack(i, 1, meta);
                            }
                            else {
                                s = new ItemStack(i);
                            }
                        }
                    }
                    if (!s.func_190926_b()) {
                        final List<String> tooltip2 = s.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
                        final List<Tuple<ItemStack, String>> stacks = new LinkedList<Tuple<ItemStack, String>>();
                        boolean first2 = true;
                        for (final String str2 : tooltip2) {
                            if (first2) {
                                stacks.add((Tuple<ItemStack, String>)new Tuple((Object)s, (Object)str2));
                                first2 = false;
                            }
                            else {
                                stacks.add((Tuple<ItemStack, String>)new Tuple((Object)ItemStack.field_190927_a, (Object)str2));
                            }
                        }
                        GlStateManager.func_179094_E();
                        GlStateManager.func_179109_b((float)mouseX, (float)mouseY, 0.0f);
                        GlStateManager.func_179097_i();
                        GlStateManager.func_179084_k();
                        RenderingUtils.renderBlueStackTooltip(0, 0, stacks, Minecraft.func_71410_x().field_71466_p, Minecraft.func_71410_x().func_175599_af());
                        GlStateManager.func_179147_l();
                        GlStateManager.func_179126_j();
                        GlStateManager.func_179121_F();
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    private void drawButtons(final Minecraft minecraft, final int mouseX, final int mouseY, final int guiLeft, final int guiTop, final int recipeWidth, final int recipeHeight) {
        if (this.dynamnicContext == null) {
            return;
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        minecraft.func_110434_K().func_110577_a(TextureMap.field_110575_b);
        minecraft.func_110434_K().func_110577_a(StructurePreviewWrapper.TEXTURE_BACKGROUND);
        boolean drawPopoutInfo = false;
        boolean drawContents = false;
        IDrawable drawable = this.drawable3DDisabled;
        if (!this.dynamnicContext.doesRenderIn3D()) {
            if (mouseX >= guiLeft + 132 && mouseX <= guiLeft + 132 + 16 && mouseY >= guiTop + 106 && mouseY < guiTop + 106 + 16) {
                drawable = this.drawable3DHover;
            }
        }
        else {
            drawable = this.drawable3DActive;
        }
        drawable.draw(minecraft, guiLeft + 132, guiTop + 106);
        drawable = this.drawablePopOutDisabled;
        if (mouseX >= guiLeft + 116 && mouseX <= guiLeft + 116 + 16 && mouseY >= guiTop + 106 && mouseY < guiTop + 106 + 16) {
            if (GameSettings.func_100015_a(Minecraft.func_71410_x().field_71474_y.field_74311_E)) {
                drawable = this.drawablePopOutHover;
            }
            drawPopoutInfo = true;
        }
        drawable.draw(minecraft, guiLeft + 116, guiTop + 106);
        drawable = this.drawable2DDisabled;
        if (this.dynamnicContext.doesRenderIn3D()) {
            if (mouseX >= guiLeft + 132 && mouseX <= guiLeft + 132 + 16 && mouseY >= guiTop + 122 && mouseY <= guiTop + 122 + 16) {
                drawable = this.drawable2DHover;
            }
        }
        else {
            drawable = this.drawable2DActive;
        }
        drawable.draw(minecraft, guiLeft + 132, guiTop + 122);
        drawable = this.drawableContentsDisabled;
        if (mouseX >= guiLeft + 116 && mouseX <= guiLeft + 116 + 16 && mouseY >= guiTop + 122 && mouseY <= guiTop + 122 + 16) {
            drawable = this.drawableContentsHover;
            drawContents = true;
        }
        drawable.draw(minecraft, guiLeft + 116, guiTop + 122);
        if (this.dynamnicContext.doesRenderIn3D()) {
            GlStateManager.func_179131_c(0.3f, 0.3f, 0.3f, 1.0f);
        }
        else {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (this.dynamnicContext.hasSliceUp()) {
            if (!this.dynamnicContext.doesRenderIn3D() && mouseX >= guiLeft + 150 && mouseX <= guiLeft + 150 + 16 && mouseY >= guiTop + 102 && mouseY <= guiTop + 102 + 16) {
                GlStateManager.func_179131_c(0.7f, 0.7f, 1.0f, 1.0f);
            }
            this.drawableArrowUp.draw(minecraft, guiLeft + 150, guiTop + 102);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (this.dynamnicContext.hasSliceDown()) {
            if (!this.dynamnicContext.doesRenderIn3D() && mouseX >= guiLeft + 150 && mouseX <= guiLeft + 150 + 16 && mouseY >= guiTop + 124 && mouseY <= guiTop + 124 + 16) {
                GlStateManager.func_179131_c(0.7f, 0.7f, 1.0f, 1.0f);
            }
            this.drawableArrowDown.draw(minecraft, guiLeft + 150, guiTop + 124);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int width = minecraft.field_71466_p.func_78256_a(String.valueOf(this.dynamnicContext.getRenderSlice()));
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.5, 0.0, 0.0);
        minecraft.field_71466_p.func_78276_b(String.valueOf(this.dynamnicContext.getRenderSlice()), guiLeft + 158 - width / 2, guiTop + 118, 2236962);
        if (drawPopoutInfo) {
            final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
            final List<String> out = minecraft.field_71466_p.func_78271_c(I18n.func_135052_a("gui.blueprint.popout.info", new Object[0]), Math.min(res.func_78326_a() - mouseX, 200));
            RenderingUtils.renderBlueTooltip(mouseX, mouseY, out, minecraft.field_71466_p);
        }
        if (drawContents) {
            final List<ItemStack> contents = this.dynamnicContext.getDescriptiveStacks();
            final List<Tuple<ItemStack, String>> contentMap = Lists.newArrayList();
            final ItemStack ctrl = new ItemStack((Block)BlocksMM.blockController);
            contentMap.add((Tuple<ItemStack, String>)new Tuple((Object)ctrl, (Object)("1x " + (String)Iterables.getFirst((Iterable)ctrl.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL)), (Object)""))));
            for (final ItemStack stack : contents) {
                contentMap.add((Tuple<ItemStack, String>)new Tuple((Object)stack, (Object)(stack.func_190916_E() + "x " + (String)Iterables.getFirst((Iterable)stack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL)), (Object)""))));
            }
            final ScaledResolution scaledresolution = new ScaledResolution(Minecraft.func_71410_x());
            final int srWidth = scaledresolution.func_78326_a();
            final int srHeight = scaledresolution.func_78328_b();
            final int rMouseX = Mouse.getX() * srWidth / Minecraft.func_71410_x().field_71443_c;
            final int rMouseY = srHeight - Mouse.getY() * srHeight / Minecraft.func_71410_x().field_71440_d - 1;
            final RecipesGui current = (RecipesGui)Minecraft.func_71410_x().field_71462_r;
            RecipeLayout currentLayout = null;
            try {
                final List<RecipeLayout> layoutList = (List<RecipeLayout>)StructurePreviewWrapper.layouts.get(current);
                for (final RecipeLayout layout : layoutList) {
                    if (layout.isMouseOver(rMouseX, rMouseY)) {
                        currentLayout = layout;
                        break;
                    }
                }
            }
            catch (final IllegalAccessException ex) {}
            if (currentLayout != null) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)(-currentLayout.getPosX()), (float)(-currentLayout.getPosY()), 0.0f);
                RenderingUtils.renderBlueStackTooltip(currentLayout.getPosX() + mouseX, currentLayout.getPosY() + mouseY, contentMap, minecraft.field_71466_p, minecraft.func_175599_af());
                GlStateManager.func_179121_F();
            }
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final ItemStack bOut = new ItemStack((Item)ItemsMM.blueprint);
        ItemBlueprint.setAssociatedMachine(bOut, this.machine);
        ingredients.setOutput((Class)ItemStack.class, (Object)bOut);
    }
    
    private boolean isMouseOver(final int mouseX, final int mouseY, final int width, final int height) {
        return 0 < mouseX && mouseX < width && 0 < mouseY && mouseY < height;
    }
    
    public static RecipeLayout getCurrentLayout(final Minecraft minecraft, final IRecipeWrapper wrapper) {
        if (minecraft.field_71462_r instanceof RecipesGui) {
            try {
                final List<RecipeLayout> recipesRendering = (List<RecipeLayout>)StructurePreviewWrapper.layouts.get(minecraft.field_71462_r);
                for (final RecipeLayout recipeLayout : recipesRendering) {
                    if (StructurePreviewWrapper.recipeLayoutWrapper.get(recipeLayout).equals(wrapper)) {
                        return recipeLayout;
                    }
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
    
    static {
        ic2TileBlock = new ResourceLocation("ic2", "te");
        TEXTURE_BACKGROUND = new ResourceLocation("modularmachinery", "textures/gui/guiblueprint_jei.png");
        StructurePreviewWrapper.lastRenderMs = 0L;
        Field f;
        try {
            f = RecipesGui.class.getDeclaredField("recipeLayouts");
            f.setAccessible(true);
        }
        catch (final Exception exc) {
            f = null;
        }
        layouts = f;
        try {
            f = RecipeLayout.class.getDeclaredField("recipeWrapper");
            f.setAccessible(true);
        }
        catch (final Exception exc) {
            f = null;
        }
        recipeLayoutWrapper = f;
    }
}
