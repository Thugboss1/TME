// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.GlStateManager$DestFactor;
import net.minecraft.client.renderer.GlStateManager$SourceFactor;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.texture.TextureManager;
import org.jetbrains.annotations.Nullable;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.ReportedException;
import net.minecraft.crash.ICrashReportDetail;
import net.minecraft.crash.CrashReport;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.Minecraft;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.util.ResourceLocation;
import kotlin.Metadata;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0016H\u0002J\u001e\u0010 \u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0010J(\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010!\u001a\u00020\u0010J0\u0010&\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0010H\u0002J \u0010(\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010)\u001a\u00020$2\u0006\u0010!\u001a\u00020\u0010H\u0002J(\u0010(\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010)\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0010H\u0002J \u0010(\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0010H\u0002J6\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010)\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0010H\u0002J \u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u00020$2\u0006\u00102\u001a\u00020$2\u0006\u00103\u001a\u000204H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u00066" }, d2 = { "Lnet/ndrei/teslacorelib/render/GhostedItemRenderer;", "", "render", "Lnet/minecraft/client/renderer/RenderItem;", "(Lnet/minecraft/client/renderer/RenderItem;)V", "RES_ITEM_GLINT", "Lnet/minecraft/util/ResourceLocation;", "itemColors", "Lnet/minecraft/client/renderer/color/ItemColors;", "getItemColors", "()Lnet/minecraft/client/renderer/color/ItemColors;", "textureManager", "Lnet/minecraft/client/renderer/texture/TextureManager;", "getTextureManager", "()Lnet/minecraft/client/renderer/texture/TextureManager;", "zLevel", "", "getZLevel", "()F", "setZLevel", "(F)V", "getItemModelWithOverrides", "Lnet/minecraft/client/renderer/block/model/IBakedModel;", "stack", "Lnet/minecraft/item/ItemStack;", "worldIn", "Lnet/minecraft/world/World;", "entitylivingbaseIn", "Lnet/minecraft/entity/EntityLivingBase;", "renderEffect", "", "model", "renderItem", "alpha", "renderItemInGUI", "x", "", "y", "renderItemModelIntoGUI", "bakedmodel", "renderModel", "color", "renderQuads", "renderer", "Lnet/minecraft/client/renderer/BufferBuilder;", "quads", "", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "setupGuiTransform", "xPosition", "yPosition", "isGui3d", "", "Companion", "tesla-core-lib" })
public final class GhostedItemRenderer
{
    private float zLevel;
    private final ResourceLocation RES_ITEM_GLINT;
    private final RenderItem render;
    public static final Companion Companion;
    
    public final float getZLevel() {
        return this.zLevel;
    }
    
    public final void setZLevel(final float <set-?>) {
        this.zLevel = <set-?>;
    }
    
    public final void renderItemInGUI(@NotNull final ItemStack stack, final int x, final int y, final float alpha) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        if (!stack.func_190926_b()) {
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            this.zLevel += 50.0f;
            try {
                final IBakedModel func_184393_a = this.render.func_184393_a(stack, (World)null, (EntityLivingBase)player);
                Intrinsics.checkExpressionValueIsNotNull((Object)func_184393_a, "this.render.getItemModel\u2026ides(stack, null, player)");
                this.renderItemModelIntoGUI(stack, x, y, func_184393_a, alpha);
            }
            catch (final Throwable throwable) {
                final CrashReport crashReport = CrashReport.func_85055_a(throwable, "Rendering item");
                final CrashReportCategory crashReportCategory = crashReport.func_85058_a("Item being rendered");
                crashReportCategory.func_189529_a("Item Type", (ICrashReportDetail)new GhostedItemRenderer$renderItemInGUI.GhostedItemRenderer$renderItemInGUI$1(stack));
                crashReportCategory.func_189529_a("Item Aux", (ICrashReportDetail)new GhostedItemRenderer$renderItemInGUI.GhostedItemRenderer$renderItemInGUI$2(stack));
                crashReportCategory.func_189529_a("Item NBT", (ICrashReportDetail)new GhostedItemRenderer$renderItemInGUI.GhostedItemRenderer$renderItemInGUI$3(stack));
                crashReportCategory.func_189529_a("Item Foil", (ICrashReportDetail)new GhostedItemRenderer$renderItemInGUI.GhostedItemRenderer$renderItemInGUI$4(stack));
                throw (Throwable)new ReportedException(crashReport);
            }
            this.zLevel -= 50.0f;
        }
    }
    
    @NotNull
    public final IBakedModel getItemModelWithOverrides(@NotNull final ItemStack stack, @Nullable final World worldIn, @Nullable final EntityLivingBase entitylivingbaseIn) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        final IBakedModel func_178089_a;
        final IBakedModel baked = func_178089_a = this.render.func_175037_a().func_178089_a(stack);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_178089_a, "baked");
        final IBakedModel handleItemState = func_178089_a.func_188617_f().handleItemState(baked, stack, worldIn, entitylivingbaseIn);
        Intrinsics.checkExpressionValueIsNotNull((Object)handleItemState, "baked.overrides.handleIt\u2026ldIn, entitylivingbaseIn)");
        return handleItemState;
    }
    
    @NotNull
    public final TextureManager getTextureManager() {
        final TextureManager field_71446_o = Minecraft.func_71410_x().field_71446_o;
        Intrinsics.checkExpressionValueIsNotNull((Object)field_71446_o, "Minecraft.getMinecraft().renderEngine");
        return field_71446_o;
    }
    
    @NotNull
    public final ItemColors getItemColors() {
        final Minecraft func_71410_x = Minecraft.func_71410_x();
        Intrinsics.checkExpressionValueIsNotNull((Object)func_71410_x, "Minecraft.getMinecraft()");
        final ItemColors itemColors = func_71410_x.getItemColors();
        Intrinsics.checkExpressionValueIsNotNull((Object)itemColors, "Minecraft.getMinecraft().itemColors");
        return itemColors;
    }
    
    private final void renderItemModelIntoGUI(final ItemStack stack, final int x, final int y, final IBakedModel bakedmodel, final float alpha) {
        GlStateManager.func_179094_E();
        this.getTextureManager().func_110577_a(TextureMap.field_110575_b);
        this.getTextureManager().func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
        GlStateManager.func_179091_B();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager$SourceFactor.SRC_ALPHA, GlStateManager$DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
        this.setupGuiTransform(x, y, bakedmodel.func_177556_c());
        final IBakedModel handleCameraTransforms;
        final IBakedModel finalModel = handleCameraTransforms = ForgeHooksClient.handleCameraTransforms(bakedmodel, ItemCameraTransforms$TransformType.GUI, false);
        Intrinsics.checkExpressionValueIsNotNull((Object)handleCameraTransforms, "finalModel");
        this.renderItem(stack, handleCameraTransforms, alpha);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179101_C();
        GlStateManager.func_179140_f();
        GlStateManager.func_179121_F();
        this.getTextureManager().func_110577_a(TextureMap.field_110575_b);
        this.getTextureManager().func_110581_b(TextureMap.field_110575_b).func_174935_a();
    }
    
    public final void renderItem(@NotNull final ItemStack stack, @NotNull final IBakedModel model, final float alpha) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        Intrinsics.checkParameterIsNotNull((Object)model, "model");
        if (!stack.func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
            if (model.func_188618_c()) {
                GlStateManager.func_179091_B();
                TileEntityItemStackRenderer.field_147719_a.func_179022_a(stack);
            }
            else {
                this.renderModel(model, stack, alpha);
                if (stack.func_77962_s()) {
                    this.renderEffect(model);
                }
            }
            GlStateManager.func_179121_F();
        }
    }
    
    private final void renderEffect(final IBakedModel model) {
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179143_c(514);
        GlStateManager.func_179140_f();
        GlStateManager.func_187401_a(GlStateManager$SourceFactor.SRC_COLOR, GlStateManager$DestFactor.ONE);
        this.getTextureManager().func_110577_a(this.RES_ITEM_GLINT);
        GlStateManager.func_179128_n(5890);
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(8.0f, 8.0f, 8.0f);
        final float f = Minecraft.func_71386_F() % 3000L / 3000.0f / 8.0f;
        GlStateManager.func_179109_b(f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(-50.0f, 0.0f, 0.0f, 1.0f);
        this.renderModel(model, -8372020, 1.0f);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(8.0f, 8.0f, 8.0f);
        final float f2 = Minecraft.func_71386_F() % 4873L / 4873.0f / 8.0f;
        GlStateManager.func_179109_b(-f2, 0.0f, 0.0f);
        GlStateManager.func_179114_b(10.0f, 0.0f, 0.0f, 1.0f);
        this.renderModel(model, -8372020, 1.0f);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_187401_a(GlStateManager$SourceFactor.SRC_ALPHA, GlStateManager$DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179145_e();
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179132_a(true);
        this.getTextureManager().func_110577_a(TextureMap.field_110575_b);
    }
    
    private final void renderModel(final IBakedModel model, final ItemStack stack, final float alpha) {
        this.renderModel(model, ((int)(alpha * 255.0f) << 24) + 16777215, stack, alpha);
    }
    
    private final void renderModel(final IBakedModel model, final int color, final float alpha) {
        final ItemStack field_190927_a = ItemStack.field_190927_a;
        Intrinsics.checkExpressionValueIsNotNull((Object)field_190927_a, "ItemStack.EMPTY");
        this.renderModel(model, color, field_190927_a, alpha);
    }
    
    private final void renderModel(final IBakedModel model, final int color, final ItemStack stack, final float alpha) {
        final Tessellator func_178181_a;
        final Tessellator tessellator = func_178181_a = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull((Object)func_178181_a, "tessellator");
        final BufferBuilder bufferbuilder = func_178181_a.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_176599_b);
        for (final EnumFacing enumfacing : EnumFacing.values()) {
            final BufferBuilder renderer = bufferbuilder;
            Intrinsics.checkExpressionValueIsNotNull((Object)renderer, "bufferbuilder");
            final List func_188616_a = model.func_188616_a((IBlockState)null, enumfacing, 0L);
            Intrinsics.checkExpressionValueIsNotNull((Object)func_188616_a, "model.getQuads(null as I\u2026ckState?, enumfacing, 0L)");
            this.renderQuads(renderer, func_188616_a, color, stack, alpha);
        }
        final BufferBuilder renderer2 = bufferbuilder;
        Intrinsics.checkExpressionValueIsNotNull((Object)renderer2, "bufferbuilder");
        final List func_188616_a2 = model.func_188616_a((IBlockState)null, (EnumFacing)null, 0L);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_188616_a2, "model.getQuads(null as I\u2026 null as EnumFacing?, 0L)");
        this.renderQuads(renderer2, func_188616_a2, color, stack, alpha);
        tessellator.func_78381_a();
    }
    
    private final void renderQuads(final BufferBuilder renderer, final List<? extends BakedQuad> quads, final int color, final ItemStack stack, final float alpha) {
        final boolean flag = !stack.func_190926_b();
        for (int i = 0, j = quads.size(); i < j; ++i) {
            final BakedQuad bakedquad = quads.get(i);
            int k = color;
            if (flag && bakedquad.func_178212_b()) {
                k = this.getItemColors().func_186728_a(stack, bakedquad.func_178211_c());
                if (EntityRenderer.field_78517_a) {
                    k = TextureUtil.func_177054_c(k);
                }
                k = ((int)(alpha * 255.0f) << 24) + (k | 0xFF000000);
            }
            LightUtil.renderQuadColor(renderer, bakedquad, k);
        }
    }
    
    private final void setupGuiTransform(final int xPosition, final int yPosition, final boolean isGui3d) {
        GlStateManager.func_179109_b((float)xPosition, (float)yPosition, 100.0f + this.zLevel);
        GlStateManager.func_179109_b(8.0f, 8.0f, 0.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, 1.0f);
        GlStateManager.func_179152_a(16.0f, 16.0f, 16.0f);
        if (isGui3d) {
            GlStateManager.func_179145_e();
        }
        else {
            GlStateManager.func_179140_f();
        }
    }
    
    public GhostedItemRenderer(@NotNull final RenderItem render) {
        Intrinsics.checkParameterIsNotNull((Object)render, "render");
        this.render = render;
        this.RES_ITEM_GLINT = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r¨\u0006\u000e" }, d2 = { "Lnet/ndrei/teslacorelib/render/GhostedItemRenderer$Companion;", "", "()V", "renderItemInGUI", "", "render", "Lnet/minecraft/client/renderer/RenderItem;", "stack", "Lnet/minecraft/item/ItemStack;", "x", "", "y", "alpha", "", "tesla-core-lib" })
    public static final class Companion
    {
        public final void renderItemInGUI(@NotNull final RenderItem render, @NotNull final ItemStack stack, final int x, final int y, final float alpha) {
            Intrinsics.checkParameterIsNotNull((Object)render, "render");
            Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
            new GhostedItemRenderer(render).renderItemInGUI(stack, x, y, alpha);
        }
        
        private Companion() {
        }
    }
}
