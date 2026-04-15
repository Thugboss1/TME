// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.common.animation.Event;
import net.minecraftforge.common.model.IModelState;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import net.minecraftforge.client.model.animation.Animation;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.model.animation.CapabilityAnimation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.item.ItemBlock;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.entity.RenderEntityItem;
import net.minecraft.entity.item.EntityItem;
import vazkii.botania.common.block.tile.corporea.TileCorporeaCrystalCube;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileCorporeaCrystalCube extends TileEntitySpecialRenderer<TileCorporeaCrystalCube>
{
    private EntityItem entity;
    private RenderEntityItem itemRenderer;
    private static BlockRendererDispatcher blockRenderer;
    
    public RenderTileCorporeaCrystalCube() {
        this.entity = null;
        this.itemRenderer = null;
    }
    
    public void render(@Nonnull final TileCorporeaCrystalCube cube, final double d0, final double d1, final double d2, final float f, final int digProgress, final float unused) {
        ItemStack stack = ItemStack.field_190927_a;
        if (cube != null) {
            if (this.entity == null) {
                this.entity = new EntityItem(cube.func_145831_w(), (double)cube.func_174877_v().func_177958_n(), (double)cube.func_174877_v().func_177956_o(), (double)cube.func_174877_v().func_177952_p(), new ItemStack(Blocks.field_150348_b));
            }
            if (this.itemRenderer == null) {
                this.itemRenderer = new RenderEntityItem(Minecraft.func_71410_x().func_175598_ae(), Minecraft.func_71410_x().func_175599_af()) {
                    public boolean shouldBob() {
                        return false;
                    }
                };
            }
            this.entity.field_70292_b = ClientTickHandler.ticksInGame;
            stack = cube.getRequestTarget();
            this.entity.func_92058_a(stack);
        }
        final double time = ClientTickHandler.ticksInGame + f;
        final double worldTicks = (cube == null || cube.func_145831_w() == null) ? 0.0 : time;
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179109_b(0.5f, 1.5f, 0.5f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179109_b(0.0f, (float)Math.sin(worldTicks / 20.0 * 1.55) * 0.025f, 0.0f);
        if (!stack.func_190926_b()) {
            GlStateManager.func_179094_E();
            final float s = (stack.func_77973_b() instanceof ItemBlock) ? 0.7f : 0.5f;
            GlStateManager.func_179109_b(0.0f, 0.8f, 0.0f);
            GlStateManager.func_179152_a(s, s, s);
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            this.itemRenderer.func_76986_a(this.entity, 0.0, 0.0, 0.0, 1.0f, f);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        if (!stack.func_190926_b()) {
            final int count = cube.getItemCount();
            String countStr = "" + count;
            int color = 16777215;
            if (count > 9999) {
                countStr = count / 1000 + "K";
                color = 16776960;
                if (count > 9999999) {
                    countStr = count / 10000000 + "M";
                    color = 65280;
                }
            }
            color |= 0xA0000000;
            final int colorShade = (color & 0xFCFCFC) >> 2 | (color & 0xFF000000);
            final float s2 = 0.015625f;
            GlStateManager.func_179152_a(s2, s2, s2);
            GlStateManager.func_179140_f();
            final int l = mc.field_71466_p.func_78256_a(countStr);
            GlStateManager.func_179109_b(0.0f, 55.0f, 0.0f);
            final float tr = -16.5f;
            for (int i = 0; i < 4; ++i) {
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, 0.0f, tr);
                mc.field_71466_p.func_78276_b(countStr, -l / 2, 0, color);
                GlStateManager.func_179109_b(0.0f, 0.0f, 0.1f);
                mc.field_71466_p.func_78276_b(countStr, -l / 2 + 1, 1, colorShade);
                GlStateManager.func_179109_b(0.0f, 0.0f, -tr - 0.1f);
            }
            GlStateManager.func_179145_e();
        }
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179121_F();
        this.renderAnimatedModel(cube, d0, d1, d2, f);
    }
    
    private void renderAnimatedModel(final TileCorporeaCrystalCube te, final double x, final double y, final double z, final float partialTick) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        this.func_147499_a(TextureMap.field_110575_b);
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        if (!te.hasCapability((Capability<?>)CapabilityAnimation.ANIMATION_CAPABILITY, null)) {
            return;
        }
        if (RenderTileCorporeaCrystalCube.blockRenderer == null) {
            RenderTileCorporeaCrystalCube.blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        }
        final BlockPos pos = te.func_174877_v();
        final IBlockAccess world = (IBlockAccess)MinecraftForgeClient.getRegionRenderCache(te.func_145831_w(), pos);
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177227_a().contains(Properties.StaticProperty)) {
            state = state.func_177226_a((IProperty)Properties.StaticProperty, (Comparable)false);
        }
        if (state instanceof IExtendedBlockState) {
            IExtendedBlockState exState = (IExtendedBlockState)state;
            if (exState.getUnlistedNames().contains(Properties.AnimationProperty)) {
                final float time = Animation.getWorldTime(this.func_178459_a(), partialTick);
                final Pair<IModelState, Iterable<Event>> pair = (Pair<IModelState, Iterable<Event>>)te.getCapability((net.minecraftforge.common.capabilities.Capability<IAnimationStateMachine>)CapabilityAnimation.ANIMATION_CAPABILITY, null).apply(time);
                final IBakedModel model = RenderTileCorporeaCrystalCube.blockRenderer.func_175023_a().func_178125_b(exState.getClean());
                exState = exState.withProperty(Properties.AnimationProperty, pair.getLeft());
                worldRenderer.func_178969_c(x - pos.func_177958_n(), y - pos.func_177956_o(), z - pos.func_177952_p());
                RenderTileCorporeaCrystalCube.blockRenderer.func_175019_b().func_178267_a(world, model, (IBlockState)exState, pos, worldRenderer, false);
            }
        }
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        RenderHelper.func_74519_b();
    }
}
