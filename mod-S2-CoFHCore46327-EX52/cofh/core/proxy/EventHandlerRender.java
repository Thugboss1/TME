// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.proxy;

import javax.annotation.Nonnull;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.world.World;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import cofh.core.util.helpers.RenderHelper;
import net.minecraftforge.client.event.RenderBlockOverlayEvent;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.fluid.BlockFluidCore;
import cofh.core.util.RayTracer;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import cofh.core.item.IAOEBreakItem;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.IResourceManagerReloadListener;

@SideOnly(Side.CLIENT)
public class EventHandlerRender implements IResourceManagerReloadListener
{
    public static final EventHandlerRender INSTANCE;
    private static final ResourceLocation UNDERWATER_GRAYSCALE;
    private final TextureAtlasSprite[] blockDamageIcons;
    
    public EventHandlerRender() {
        this.blockDamageIcons = new TextureAtlasSprite[10];
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void renderExtraBlockBreak(final RenderWorldLastEvent event) {
        final PlayerControllerMP controllerMP = Minecraft.func_71410_x().field_71442_b;
        if (controllerMP == null) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final ItemStack stack = player.func_184614_ca();
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof IAOEBreakItem) {
            final Entity renderEntity = Minecraft.func_71410_x().func_175606_aa();
            if (renderEntity == null) {
                return;
            }
            final IAOEBreakItem aoeTool = (IAOEBreakItem)stack.func_77973_b();
            final double distance = Math.max(controllerMP.func_78757_d(), aoeTool.getReachDistance(stack));
            final RayTraceResult traceResult = renderEntity.func_174822_a(distance, event.getPartialTicks());
            if (traceResult != null) {
                final ImmutableList<BlockPos> extraBlocks = aoeTool.getAOEBlocks(stack, traceResult.func_178782_a(), player);
                for (final BlockPos pos : extraBlocks) {
                    event.getContext().func_72731_b(player, new RayTraceResult(new Vec3d(0.0, 0.0, 0.0), (EnumFacing)null, pos), 0, event.getPartialTicks());
                }
            }
        }
        if (controllerMP.field_78778_j && !stack.func_190926_b() && stack.func_77973_b() instanceof IAOEBreakItem) {
            final BlockPos pos2 = controllerMP.field_178895_c;
            final IAOEBreakItem aoeTool = (IAOEBreakItem)stack.func_77973_b();
            this.drawBlockDamageTexture(Tessellator.func_178181_a(), Tessellator.func_178181_a().func_178180_c(), (Entity)player, event.getPartialTicks(), player.func_130014_f_(), (List<BlockPos>)aoeTool.getAOEBlocks(stack, pos2, player));
        }
    }
    
    @SubscribeEvent
    public void handleFogDensityEvent(final EntityViewRenderEvent.FogDensity event) {
        if (event.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntity();
            final Vec3d playerEyePos = RayTracer.getCorrectedHeadVec(player);
            final BlockPos pos = new BlockPos(playerEyePos);
            if (player.field_70170_p.func_180495_p(pos).func_177230_c() instanceof BlockFluidCore) {
                event.setCanceled(true);
                GlStateManager.func_187430_a(GlStateManager.FogMode.EXP);
            }
        }
    }
    
    @SubscribeEvent
    public void handleFluidBlockOverlayEvent(final RenderBlockOverlayEvent event) {
        if (event.getOverlayType() == RenderBlockOverlayEvent.OverlayType.WATER) {
            final EntityPlayer player = event.getPlayer();
            final Vec3d playerEyePos = RayTracer.getCorrectedHeadVec(player);
            final BlockPos pos = new BlockPos(playerEyePos);
            final IBlockState state = player.field_70170_p.func_180495_p(pos);
            final Block block = state.func_177230_c();
            if (block instanceof BlockFluidCore) {
                RenderHelper.bindTexture(EventHandlerRender.UNDERWATER_GRAYSCALE);
                final float brightness = player.func_70013_c();
                final Vec3d color = block.getFogColor(player.field_70170_p, pos, state, (Entity)player, new Vec3d(1.0, 1.0, 1.0), 0.0f).func_186678_a((double)brightness);
                GlStateManager.func_179131_c((float)color.field_72450_a, (float)color.field_72448_b, (float)color.field_72449_c, 1.0f);
                GlStateManager.func_179147_l();
                GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                GlStateManager.func_179094_E();
                final float yaw = -player.field_70177_z / 64.0f;
                final float pitch = player.field_70125_A / 64.0f;
                final Tessellator t = Tessellator.func_178181_a();
                final BufferBuilder buffer = t.func_178180_c();
                buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
                buffer.func_181662_b(-1.0, -1.0, -0.5).func_187315_a((double)(4.0f + yaw), (double)(4.0f + pitch)).func_181675_d();
                buffer.func_181662_b(1.0, -1.0, -0.5).func_187315_a((double)(0.0f + yaw), (double)(4.0f + pitch)).func_181675_d();
                buffer.func_181662_b(1.0, 1.0, -0.5).func_187315_a((double)(0.0f + yaw), (double)(0.0f + pitch)).func_181675_d();
                buffer.func_181662_b(-1.0, 1.0, -0.5).func_187315_a((double)(4.0f + yaw), (double)(0.0f + pitch)).func_181675_d();
                t.func_78381_a();
                GlStateManager.func_179121_F();
                GlStateManager.func_179084_k();
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                event.setCanceled(true);
            }
        }
    }
    
    public void drawBlockDamageTexture(final Tessellator tessellatorIn, final BufferBuilder bufferIn, final Entity entityIn, final float partialTicks, final World world, final List<BlockPos> blocks) {
        final double d0 = entityIn.field_70142_S + (entityIn.field_70165_t - entityIn.field_70142_S) * partialTicks;
        final double d2 = entityIn.field_70137_T + (entityIn.field_70163_u - entityIn.field_70137_T) * partialTicks;
        final double d3 = entityIn.field_70136_U + (entityIn.field_70161_v - entityIn.field_70136_U) * partialTicks;
        final TextureManager renderEngine = Minecraft.func_71410_x().field_71446_o;
        final int progress = (int)(Minecraft.func_71410_x().field_71442_b.field_78770_f * 10.0f) - 1;
        if (progress < 0) {
            return;
        }
        renderEngine.func_110577_a(TextureMap.field_110575_b);
        this.preRenderDamagedBlocks();
        bufferIn.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        bufferIn.func_178969_c(-d0, -d2, -d3);
        bufferIn.func_78914_f();
        for (final BlockPos blockpos : blocks) {
            final TileEntity tile = world.func_175625_s(blockpos);
            final boolean hasBreak = tile != null && tile.canRenderBreaking();
            if (!hasBreak) {
                final IBlockState state = world.func_180495_p(blockpos);
                if (state.func_185904_a() == Material.field_151579_a) {
                    continue;
                }
                Minecraft.func_71410_x().func_175602_ab().func_175020_a(state, blockpos, this.blockDamageIcons[progress], (IBlockAccess)world);
            }
        }
        tessellatorIn.func_78381_a();
        bufferIn.func_178969_c(0.0, 0.0, 0.0);
        this.postRenderDamagedBlocks();
    }
    
    private void preRenderDamagedBlocks() {
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.DST_COLOR, GlStateManager.DestFactor.SRC_COLOR, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f);
        GlStateManager.func_179136_a(-3.0f, -3.0f);
        GlStateManager.func_179088_q();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179141_d();
        GlStateManager.func_179094_E();
    }
    
    private void postRenderDamagedBlocks() {
        GlStateManager.func_179118_c();
        GlStateManager.func_179136_a(0.0f, 0.0f);
        GlStateManager.func_179113_r();
        GlStateManager.func_179141_d();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179121_F();
    }
    
    public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
        final TextureMap texturemap = Minecraft.func_71410_x().func_147117_R();
        for (int i = 0; i < this.blockDamageIcons.length; ++i) {
            this.blockDamageIcons[i] = texturemap.func_110572_b("minecraft:blocks/destroy_stage_" + i);
        }
    }
    
    static {
        INSTANCE = new EventHandlerRender();
        UNDERWATER_GRAYSCALE = new ResourceLocation("cofh:textures/misc/underwater_grayscale.png");
    }
}
