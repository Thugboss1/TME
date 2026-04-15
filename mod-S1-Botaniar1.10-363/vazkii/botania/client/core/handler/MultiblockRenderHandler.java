// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.lexicon.multiblock.IMultiblockRenderHook;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import java.util.Iterator;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import vazkii.botania.api.lexicon.multiblock.component.MultiblockComponent;
import org.lwjgl.opengl.ARBShaderObjects;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class MultiblockRenderHandler
{
    private static final MultiblockBlockAccess blockAccess;
    private static int dimension;
    public static boolean rendering;
    public static MultiblockSet currentMultiblock;
    public static BlockPos anchor;
    public static EnumFacing angle;
    
    private MultiblockRenderHandler() {
    }
    
    public static void setMultiblock(final MultiblockSet set) {
        MultiblockRenderHandler.currentMultiblock = set;
        MultiblockRenderHandler.anchor = null;
        MultiblockRenderHandler.angle = EnumFacing.SOUTH;
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71441_e != null) {
            MultiblockRenderHandler.dimension = mc.field_71441_e.field_73011_w.getDimension();
        }
    }
    
    @SubscribeEvent
    public static void onWorldRenderLast(final RenderWorldLastEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71439_g != null && mc.field_71476_x != null && mc.field_71476_x.func_178782_a() != null && (!mc.field_71439_g.func_70093_af() || MultiblockRenderHandler.anchor != null)) {
            renderPlayerLook((EntityPlayer)mc.field_71439_g, mc.field_71476_x);
        }
    }
    
    @SubscribeEvent
    public static void onPlayerInteract(final PlayerInteractEvent.RightClickBlock event) {
        if (MultiblockRenderHandler.currentMultiblock != null && MultiblockRenderHandler.anchor == null && event.getEntityPlayer() == Minecraft.func_71410_x().field_71439_g) {
            MultiblockRenderHandler.anchor = event.getPos();
            MultiblockRenderHandler.angle = event.getEntityPlayer().func_174811_aO();
            event.setCanceled(true);
            event.setCancellationResult(EnumActionResult.SUCCESS);
        }
    }
    
    private static void renderPlayerLook(final EntityPlayer player, final RayTraceResult src) {
        if (MultiblockRenderHandler.currentMultiblock != null && MultiblockRenderHandler.dimension == player.field_70170_p.field_73011_w.getDimension()) {
            final BlockPos anchorPos = (MultiblockRenderHandler.anchor != null) ? MultiblockRenderHandler.anchor : src.func_178782_a();
            GlStateManager.func_179094_E();
            GL11.glPushAttrib(64);
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179140_f();
            MultiblockRenderHandler.rendering = true;
            final Multiblock mb = (MultiblockRenderHandler.anchor != null) ? MultiblockRenderHandler.currentMultiblock.getForFacing(MultiblockRenderHandler.angle) : MultiblockRenderHandler.currentMultiblock.getForEntity((Entity)player);
            boolean didAny = false;
            MultiblockRenderHandler.blockAccess.update((IBlockAccess)player.field_70170_p, mb, anchorPos);
            ShaderHelper.useShader(ShaderHelper.alpha, shader -> {
                final int alpha = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"alpha");
                ARBShaderObjects.glUniform1fARB(alpha, 0.4f);
                return;
            });
            for (final MultiblockComponent comp : mb.getComponents()) {
                if (renderComponentInWorld(player.field_70170_p, mb, comp, anchorPos)) {
                    didAny = true;
                }
            }
            ShaderHelper.releaseShader();
            MultiblockRenderHandler.rendering = false;
            GL11.glPopAttrib();
            GlStateManager.func_179121_F();
            if (!didAny) {
                setMultiblock(null);
                player.func_145747_a(new TextComponentTranslation("botaniamisc.structureComplete", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.GREEN)));
            }
        }
    }
    
    private static boolean renderComponentInWorld(final World world, final Multiblock mb, final MultiblockComponent comp, final BlockPos anchorPos) {
        final double renderPosX = Minecraft.func_71410_x().func_175598_ae().field_78725_b;
        final double renderPosY = Minecraft.func_71410_x().func_175598_ae().field_78726_c;
        final double renderPosZ = Minecraft.func_71410_x().func_175598_ae().field_78723_d;
        final BlockPos pos = comp.getRelativePosition();
        final BlockPos pos_ = pos.func_177971_a((Vec3i)anchorPos);
        if (MultiblockRenderHandler.anchor != null && comp.matches(world, pos_)) {
            return false;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(-renderPosX, -renderPosY, -renderPosZ);
        GlStateManager.func_179097_i();
        doRenderComponent(mb, comp, pos_);
        GlStateManager.func_179121_F();
        return true;
    }
    
    public static void renderMultiblockOnPage(final Multiblock mb) {
        GlStateManager.func_179137_b(-0.5, -0.5, -0.5);
        MultiblockRenderHandler.blockAccess.update(null, mb, mb.offPos);
        for (final MultiblockComponent comp : mb.getComponents()) {
            final BlockPos pos = comp.getRelativePosition();
            doRenderComponent(mb, comp, pos.func_177971_a((Vec3i)mb.offPos));
        }
    }
    
    private static void doRenderComponent(final Multiblock mb, final MultiblockComponent comp, final BlockPos pos) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final IBlockState state = comp.getBlockState();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        if (state == null) {
            return;
        }
        if (IMultiblockRenderHook.renderHooks.containsKey(state.func_177230_c())) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final IMultiblockRenderHook renderHook = IMultiblockRenderHook.renderHooks.get(state.func_177230_c());
            if (renderHook.needsTranslate(state)) {
                GlStateManager.func_179137_b(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
            }
            renderHook.renderBlockForMultiblock((IBlockAccess)MultiblockRenderHandler.blockAccess, mb, state, comp);
        }
        else {
            final BlockRendererDispatcher brd = Minecraft.func_71410_x().func_175602_ab();
            GlStateManager.func_179109_b((float)pos.func_177958_n(), (float)pos.func_177956_o(), (float)(pos.func_177952_p() + 1));
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            brd.func_175016_a(state, 1.0f);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179126_j();
        GlStateManager.func_179121_F();
    }
    
    static {
        blockAccess = new MultiblockBlockAccess();
        MultiblockRenderHandler.rendering = false;
    }
}
