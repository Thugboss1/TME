// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.gui;

import java.io.IOException;
import hellfirepvp.modularmachinery.client.ClientProxy;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import java.util.Map;
import net.minecraft.util.math.Vec2f;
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
import java.util.Iterator;
import net.minecraft.util.math.MathHelper;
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
import org.lwjgl.opengl.GL11;
import java.awt.Rectangle;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Mouse;
import net.minecraft.client.renderer.GlStateManager;
import hellfirepvp.modularmachinery.client.util.DynamicMachineRenderContext;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiScreen;

public class GuiScreenBlueprint extends GuiScreen
{
    private static final ResourceLocation ic2TileBlock;
    public static final ResourceLocation TEXTURE_BACKGROUND;
    protected int guiLeft;
    protected int guiTop;
    protected int xSize;
    protected int ySize;
    private final DynamicMachine machine;
    private final DynamicMachineRenderContext renderContext;
    private int frameCount;
    
    public GuiScreenBlueprint(final DynamicMachine machine) {
        this.xSize = 176;
        this.ySize = 144;
        this.frameCount = 0;
        this.machine = machine;
        this.renderContext = DynamicMachineRenderContext.createContext(this.machine);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        this.guiTop = (this.field_146295_m - this.ySize) / 2;
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        ++this.frameCount;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiScreenBlueprint.TEXTURE_BACKGROUND);
        int x = (this.field_146294_l - this.xSize) / 2;
        int z = (this.field_146295_m - this.ySize) / 2;
        this.func_73729_b(x, z, 0, 0, this.xSize, this.ySize);
        if (this.renderContext.doesRenderIn3D()) {
            if (Mouse.isButtonDown(0) && this.frameCount > 20) {
                this.renderContext.rotateRender(0.25 * Mouse.getDY(), 0.25 * Mouse.getDX(), 0.0);
            }
        }
        else if (Mouse.isButtonDown(0) && this.frameCount > 20) {
            this.renderContext.moveRender(0.25 * Mouse.getDX(), 0.0, -0.25 * Mouse.getDY());
        }
        final int dwheel = Mouse.getDWheel();
        if (dwheel < 0) {
            this.renderContext.zoomOut();
        }
        else if (dwheel > 0) {
            this.renderContext.zoomIn();
        }
        if (GameSettings.func_100015_a(Minecraft.func_71410_x().field_71474_y.field_74311_E)) {
            if (this.renderContext.getShiftSnap() == -1L) {
                this.renderContext.snapSamples();
            }
        }
        else {
            this.renderContext.releaseSamples();
        }
        final ScaledResolution res = new ScaledResolution(this.field_146297_k);
        Rectangle scissorFrame = new Rectangle((this.guiLeft + 8) * res.func_78325_e(), (this.guiTop + 43) * res.func_78325_e(), 160 * res.func_78325_e(), 94 * res.func_78325_e());
        GL11.glEnable(3089);
        GL11.glScissor(scissorFrame.x, scissorFrame.y, scissorFrame.width, scissorFrame.height);
        x = 88;
        z = 66;
        this.renderContext.renderAt(this.guiLeft + x, this.guiTop + z, partialTicks);
        GL11.glDisable(3089);
        this.drawButtons(mouseX, mouseY);
        if (!this.machine.getModifiers().isEmpty()) {
            this.field_146297_k.func_110434_K().func_110577_a(GuiScreenBlueprint.TEXTURE_BACKGROUND);
            this.func_73729_b(this.guiLeft + 5, this.guiTop + 124, 0, 145, 100, 15);
            GlStateManager.func_179097_i();
            final String reqBlueprint = I18n.func_135052_a("tooltip.machinery.blueprint.upgrades", new Object[0]);
            this.field_146289_q.func_78276_b(reqBlueprint, this.guiLeft + 10, this.guiTop + 127, 4473924);
            GlStateManager.func_179126_j();
            if (mouseX >= this.guiLeft + 5 && mouseX <= this.guiLeft + 105 && mouseY >= this.guiTop + 124 && mouseY <= this.guiTop + 139) {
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
                        final ItemStack stack = mod.getBlockInformation().getDescriptiveStack((this.renderContext.getShiftSnap() == -1L) ? Optional.empty() : Optional.of(this.renderContext.getShiftSnap()));
                        final List<String> tooltip = stack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
                        descriptionList.add((Tuple<ItemStack, String>)new Tuple((Object)stack, Iterables.getFirst((Iterable)tooltip, (Object)"")));
                        for (final String str : description) {
                            descriptionList.add((Tuple<ItemStack, String>)new Tuple((Object)ItemStack.field_190927_a, (Object)str));
                        }
                    }
                }
                RenderingUtils.renderBlueStackTooltip(mouseX, mouseY, descriptionList, this.field_146289_q, Minecraft.func_71410_x().func_175599_af());
            }
        }
        GlStateManager.func_179097_i();
        this.field_146289_q.func_175063_a(this.machine.getLocalizedName(), (float)(this.guiLeft + 10), (float)(this.guiTop + 11), -1);
        if (this.machine.requiresBlueprint()) {
            final String reqBlueprint = I18n.func_135052_a("tooltip.machinery.blueprint.required", new Object[0]);
            this.field_146289_q.func_78276_b(reqBlueprint, this.guiLeft + 10, this.guiTop + 106, 4473924);
        }
        GlStateManager.func_179126_j();
        scissorFrame = new Rectangle(MathHelper.func_76141_d((float)(this.guiLeft + 8)), MathHelper.func_76141_d((float)(this.guiTop + 8)), 160, 94);
        if (!this.renderContext.doesRenderIn3D() && scissorFrame.contains(mouseX, mouseY)) {
            this.render2DHover(mouseX, mouseY, x, z);
        }
    }
    
    private void render2DHover(final int mouseX, final int mouseY, final int x, final int z) {
        final double scale = this.renderContext.getScale();
        final Vec2f offset = this.renderContext.getCurrentRenderOffset((float)(this.guiLeft + x), (float)(this.guiTop + z));
        final int jumpWidth = 14;
        final double scaleJump = jumpWidth * scale;
        final Map<BlockPos, BlockArray.BlockInformation> slice = this.machine.getPattern().getPatternSlice(this.renderContext.getRenderSlice());
        if (this.renderContext.getRenderSlice() == 0) {
            slice.put(BlockPos.field_177992_a, new BlockArray.BlockInformation(Lists.newArrayList((Object[])new BlockArray.IBlockStateDescriptor[] { new BlockArray.IBlockStateDescriptor(BlocksMM.blockController.func_176223_P()) })));
        }
        for (final BlockPos pos : slice.keySet()) {
            final int xMod = pos.func_177958_n() + 1 + this.renderContext.getMoveOffset().func_177958_n();
            final int zMod = pos.func_177952_p() + 1 + this.renderContext.getMoveOffset().func_177952_p();
            final Rectangle2D.Double rct = new Rectangle2D.Double(offset.field_189982_i - xMod * scaleJump, offset.field_189983_j - zMod * scaleJump, scaleJump, scaleJump);
            if (rct.contains(mouseX, mouseY)) {
                IBlockState state = slice.get(pos).getSampleState((this.renderContext.getShiftSnap() == -1L) ? Optional.empty() : Optional.of(this.renderContext.getShiftSnap()));
                final Tuple<IBlockState, TileEntity> recovered = BlockCompatHelper.transformState(state, slice.get(pos).matchingTag, new BlockArray.TileInstantiateContext((World)Minecraft.func_71410_x().field_71441_e, pos));
                state = (IBlockState)recovered.func_76341_a();
                final Block type = state.func_177230_c();
                final int meta = type.func_176201_c(state);
                ItemStack s = ItemStack.field_190927_a;
                try {
                    if (GuiScreenBlueprint.ic2TileBlock.equals((Object)type.getRegistryName())) {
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
                final List<String> tooltip = s.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
                final List<Tuple<ItemStack, String>> stacks = new LinkedList<Tuple<ItemStack, String>>();
                boolean first = true;
                for (final String str : tooltip) {
                    if (first) {
                        stacks.add((Tuple<ItemStack, String>)new Tuple((Object)s, (Object)str));
                        first = false;
                    }
                    else {
                        stacks.add((Tuple<ItemStack, String>)new Tuple((Object)ItemStack.field_190927_a, (Object)str));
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
        }
    }
    
    private void drawButtons(final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiScreenBlueprint.TEXTURE_BACKGROUND);
        boolean drawPopoutInfo = false;
        boolean drawContents = false;
        int add = 0;
        if (!this.renderContext.doesRenderIn3D()) {
            if (mouseX >= this.guiLeft + 132 && mouseX <= this.guiLeft + 132 + 16 && mouseY >= this.guiTop + 106 && mouseY < this.guiTop + 106 + 16) {
                add = 16;
            }
        }
        else {
            add = 32;
        }
        this.func_73729_b(this.guiLeft + 132, this.guiTop + 106, 176 + add, 16, 16, 16);
        add = 0;
        if (mouseX >= this.guiLeft + 116 && mouseX <= this.guiLeft + 116 + 16 && mouseY >= this.guiTop + 106 && mouseY < this.guiTop + 106 + 16) {
            if (GameSettings.func_100015_a(Minecraft.func_71410_x().field_71474_y.field_74311_E)) {
                add = 16;
            }
            drawPopoutInfo = true;
        }
        this.func_73729_b(this.guiLeft + 116, this.guiTop + 106, 176 + add, 48, 16, 16);
        add = 0;
        if (this.renderContext.doesRenderIn3D()) {
            if (mouseX >= this.guiLeft + 132 && mouseX <= this.guiLeft + 132 + 16 && mouseY >= this.guiTop + 122 && mouseY <= this.guiTop + 122 + 16) {
                add = 16;
            }
        }
        else {
            add = 32;
        }
        this.func_73729_b(this.guiLeft + 132, this.guiTop + 122, 176 + add, 32, 16, 16);
        add = 0;
        if (mouseX >= this.guiLeft + 116 && mouseX <= this.guiLeft + 116 + 16 && mouseY >= this.guiTop + 122 && mouseY <= this.guiTop + 122 + 16) {
            add = 16;
            drawContents = true;
        }
        this.func_73729_b(this.guiLeft + 116, this.guiTop + 122, 176 + add, 64, 16, 16);
        if (this.renderContext.doesRenderIn3D()) {
            GlStateManager.func_179131_c(0.3f, 0.3f, 0.3f, 1.0f);
        }
        else {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (this.renderContext.hasSliceUp()) {
            if (!this.renderContext.doesRenderIn3D() && mouseX >= this.guiLeft + 150 && mouseX <= this.guiLeft + 150 + 16 && mouseY >= this.guiTop + 102 && mouseY <= this.guiTop + 102 + 16) {
                GlStateManager.func_179131_c(0.7f, 0.7f, 1.0f, 1.0f);
            }
            this.func_73729_b(this.guiLeft + 150, this.guiTop + 102, 192, 0, 16, 16);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (this.renderContext.hasSliceDown()) {
            if (!this.renderContext.doesRenderIn3D() && mouseX >= this.guiLeft + 150 && mouseX <= this.guiLeft + 150 + 16 && mouseY >= this.guiTop + 124 && mouseY <= this.guiTop + 124 + 16) {
                GlStateManager.func_179131_c(0.7f, 0.7f, 1.0f, 1.0f);
            }
            this.func_73729_b(this.guiLeft + 150, this.guiTop + 124, 176, 0, 16, 16);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int width = this.field_146289_q.func_78256_a(String.valueOf(this.renderContext.getRenderSlice()));
        this.field_146289_q.func_78276_b(String.valueOf(this.renderContext.getRenderSlice()), this.guiLeft + 159 - width / 2, this.guiTop + 118, 2236962);
        if (drawPopoutInfo) {
            final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
            final List<String> out = this.field_146289_q.func_78271_c(I18n.func_135052_a("gui.blueprint.popout.info", new Object[0]), Math.min(res.func_78326_a() - mouseX, 200));
            RenderingUtils.renderBlueTooltip(mouseX, mouseY, out, this.field_146289_q);
        }
        if (drawContents) {
            final List<ItemStack> contents = this.renderContext.getDescriptiveStacks();
            final List<Tuple<ItemStack, String>> contentMap = Lists.newArrayList();
            final ItemStack ctrl = new ItemStack((Block)BlocksMM.blockController);
            contentMap.add((Tuple<ItemStack, String>)new Tuple((Object)ctrl, (Object)("1x " + (String)Iterables.getFirst((Iterable)ctrl.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL)), (Object)""))));
            for (final ItemStack stack : contents) {
                contentMap.add((Tuple<ItemStack, String>)new Tuple((Object)stack, (Object)(stack.func_190916_E() + "x " + (String)Iterables.getFirst((Iterable)stack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL)), (Object)""))));
            }
            RenderingUtils.renderBlueStackTooltip(mouseX, mouseY, contentMap, this.field_146289_q, Minecraft.func_71410_x().func_175599_af());
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (mouseButton == 0) {
            if (!this.renderContext.doesRenderIn3D()) {
                if (mouseX >= this.guiLeft + 132 && mouseX <= this.guiLeft + 132 + 16 && mouseY >= this.guiTop + 106 && mouseY <= this.guiTop + 106 + 16) {
                    this.renderContext.setTo3D();
                }
                if (this.renderContext.hasSliceUp() && mouseX >= this.guiLeft + 150 && mouseX <= this.guiLeft + 150 + 16 && mouseY >= this.guiTop + 102 && mouseY <= this.guiTop + 102 + 16) {
                    this.renderContext.sliceUp();
                }
                if (this.renderContext.hasSliceDown() && mouseX >= this.guiLeft + 150 && mouseX <= this.guiLeft + 150 + 16 && mouseY >= this.guiTop + 124 && mouseY <= this.guiTop + 124 + 16) {
                    this.renderContext.sliceDown();
                }
            }
            else if (mouseX >= this.guiLeft + 132 && mouseX <= this.guiLeft + 132 + 16 && mouseY >= this.guiTop + 122 && mouseY <= this.guiTop + 122 + 16) {
                this.renderContext.setTo2D();
            }
            if (GameSettings.func_100015_a(Minecraft.func_71410_x().field_71474_y.field_74311_E) && mouseX >= this.guiLeft + 116 && mouseX <= this.guiLeft + 116 + 16 && mouseY >= this.guiTop + 106 && mouseY < this.guiTop + 106 + 16 && ClientProxy.renderHelper.startPreview(this.renderContext)) {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)null);
            }
        }
        else if (mouseButton == 1) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)null);
        }
    }
    
    static {
        ic2TileBlock = new ResourceLocation("ic2", "te");
        TEXTURE_BACKGROUND = new ResourceLocation("modularmachinery", "textures/gui/guiblueprint.png");
    }
}
