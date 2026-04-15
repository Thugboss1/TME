// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.handler;

import net.minecraft.client.renderer.GLAllocation;
import java.util.HashMap;
import net.minecraft.entity.Entity;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import com.brandon3055.draconicevolution.client.render.shaders.DEShaders;
import org.lwjgl.util.glu.GLU;
import net.minecraft.client.renderer.ActiveRenderInfo;
import codechicken.lib.vec.Matrix4;
import codechicken.lib.vec.Vector3;
import net.minecraft.client.gui.ScaledResolution;
import com.brandon3055.brandonscore.handlers.IProcess;
import com.brandon3055.brandonscore.client.ProcessHandlerClient;
import net.minecraftforge.fml.client.FMLClientHandler;
import com.brandon3055.brandonscore.lib.DelayedExecutor;
import net.minecraft.util.math.AxisAlignedBB;
import com.google.common.collect.Lists;
import java.util.Iterator;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.client.entity.EntityPlayerSP;
import com.brandon3055.draconicevolution.api.itemconfig.ToolConfigHelper;
import com.brandon3055.draconicevolution.items.tools.MiningToolBase;
import codechicken.lib.render.RenderUtils;
import org.lwjgl.opengl.GL11;
import net.minecraft.world.IBlockAccess;
import codechicken.lib.vec.Cuboid6;
import net.minecraft.client.renderer.Tessellator;
import com.brandon3055.draconicevolution.items.tools.CreativeExchanger;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.util.math.RayTraceResult;
import com.brandon3055.draconicevolution.handlers.BinderHandler;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import codechicken.lib.reflect.ReflectionManager;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraftforge.client.event.GuiOpenEvent;
import com.brandon3055.brandonscore.utils.ModelUtils;
import codechicken.lib.colour.ColourRGBA;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.GlStateManager;
import java.util.function.Function;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.util.TransformUtils;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraftforge.client.model.obj.OBJLoader;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraftforge.client.event.RenderPlayerEvent;
import com.brandon3055.draconicevolution.api.ICrystalBinder;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.World;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import java.nio.IntBuffer;
import codechicken.lib.render.shader.ShaderProgram;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.Random;
import net.minecraft.client.Minecraft;
import java.nio.FloatBuffer;
import codechicken.lib.reflect.ObfMapping;
import com.brandon3055.brandonscore.lib.PairKV;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;

public class ClientEventHandler
{
    public static Map<EntityPlayer, PairKV<Float, Integer>> playerShieldStatus;
    public static ObfMapping splashTextMapping;
    public static FloatBuffer winPos;
    public static volatile int elapsedTicks;
    public static boolean playerHoldingWrench;
    public static Minecraft mc;
    private static Random rand;
    public static IBakedModel shieldModel;
    public static BlockPos explosionPos;
    public static double explosionAnimation;
    public static int explosionTime;
    public static boolean explosionRetreating;
    public static ShaderProgram explosionShader;
    public static final IntBuffer VIEWPORT;
    public static final FloatBuffer MODELVIEW;
    public static final FloatBuffer PROJECTION;
    
    @SubscribeEvent
    public void renderGameOverlay(final RenderGameOverlayEvent.Post event) {
        HudHandler.drawHUD(event);
        if (ClientEventHandler.explosionPos != null && event.getType() == RenderGameOverlayEvent.ElementType.ALL) {
            this.updateExplosionAnimation(ClientEventHandler.mc = Minecraft.func_71410_x(), (World)ClientEventHandler.mc.field_71441_e, event.getResolution(), ClientEventHandler.mc.func_184121_ak());
        }
    }
    
    @SubscribeEvent
    public void tickEnd(final TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.type != TickEvent.Type.CLIENT || event.side != Side.CLIENT) {
            return;
        }
        ++ClientEventHandler.elapsedTicks;
        HudHandler.clientTick();
        if (ClientEventHandler.explosionPos != null) {
            this.updateExplosion();
        }
        ClientEventHandler.playerShieldStatus.entrySet().removeIf(entry -> ClientEventHandler.elapsedTicks - (int)entry.getValue().getValue() > 5);
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player != null) {
            ClientEventHandler.playerHoldingWrench = ((!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() instanceof ICrystalBinder) || (!player.func_184592_cb().func_190926_b() && player.func_184592_cb().func_77973_b() instanceof ICrystalBinder));
        }
    }
    
    @SubscribeEvent
    public void renderPlayerEvent(final RenderPlayerEvent.Post event) {
        if (!DEConfig.disableShieldHitEffect && ClientEventHandler.playerShieldStatus.containsKey(event.getEntityPlayer())) {
            if (ClientEventHandler.shieldModel == null) {
                try {
                    ClientEventHandler.shieldModel = OBJLoader.INSTANCE.loadModel(ResourceHelperDE.getResource("models/armor/shield_sphere.obj")).bake((IModelState)TransformUtils.DEFAULT_BLOCK, DefaultVertexFormats.field_176600_a, (Function)TextureUtils.bakedTextureGetter);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179129_p();
            GlStateManager.func_179118_c();
            GlStateManager.func_179147_l();
            GlStateManager.func_179140_f();
            final float p = (float)ClientEventHandler.playerShieldStatus.get(event.getEntityPlayer()).getKey();
            final EntityPlayer viewingPlayer = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            final int i = 5 - (ClientEventHandler.elapsedTicks - (int)ClientEventHandler.playerShieldStatus.get(event.getEntityPlayer()).getValue());
            if (viewingPlayer != event.getEntityPlayer()) {
                final double translationXLT = event.getEntityPlayer().field_70169_q - viewingPlayer.field_70169_q;
                final double translationYLT = event.getEntityPlayer().field_70167_r - viewingPlayer.field_70167_r;
                final double translationZLT = event.getEntityPlayer().field_70166_s - viewingPlayer.field_70166_s;
                final double translationX = translationXLT + (event.getEntityPlayer().field_70165_t - viewingPlayer.field_70165_t - translationXLT) * event.getPartialRenderTick();
                final double translationY = translationYLT + (event.getEntityPlayer().field_70163_u - viewingPlayer.field_70163_u - translationYLT) * event.getPartialRenderTick();
                final double translationZ = translationZLT + (event.getEntityPlayer().field_70161_v - viewingPlayer.field_70161_v - translationZLT) * event.getPartialRenderTick();
                GlStateManager.func_179137_b(translationX, translationY + 1.1, translationZ);
            }
            else {
                GlStateManager.func_179137_b(0.0, 1.15, 0.0);
            }
            GlStateManager.func_179139_a(1.0, 1.5, 1.0);
            GlStateManager.func_179144_i(Minecraft.func_71410_x().func_147117_R().func_110552_b());
            ModelUtils.renderQuadsARGB(ClientEventHandler.shieldModel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L), new ColourRGBA(1.0 - p, 0.0, (double)p, i / 5.0).argb());
            GlStateManager.func_179089_o();
            GlStateManager.func_179141_d();
            GlStateManager.func_179084_k();
            GlStateManager.func_179145_e();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179121_F();
        }
    }
    
    @SubscribeEvent
    public void guiOpenEvent(final GuiOpenEvent event) {
        if (event.getGui() instanceof GuiMainMenu && ClientEventHandler.rand.nextInt(150) == 0) {
            try {
                final String s = ClientEventHandler.rand.nextBoolean() ? "Icosahedrons proudly brought to you by CCL!!!" : (Utils.addCommas(Long.MAX_VALUE) + " RF!!!!");
                ReflectionManager.setField(ClientEventHandler.splashTextMapping, (Object)event.getGui(), (Object)s);
            }
            catch (final Exception ex) {}
        }
    }
    
    @SubscribeEvent
    public void renderWorldEvent(final RenderWorldLastEvent event) {
        if (event.isCanceled()) {
            return;
        }
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        final World world = player.func_130014_f_();
        final ItemStack stack = player.func_184614_ca();
        final ItemStack offStack = player.func_184592_cb();
        final Minecraft mc = Minecraft.func_71410_x();
        final float partialTicks = event.getPartialTicks();
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ICrystalBinder) {
            BinderHandler.renderWorldOverlay(player, world, stack, mc, partialTicks);
            return;
        }
        if (!stack.func_190926_b() && offStack.func_77973_b() instanceof ICrystalBinder) {
            BinderHandler.renderWorldOverlay(player, world, offStack, mc, partialTicks);
            return;
        }
        if (mc.field_71476_x == null || mc.field_71476_x.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        if (!stack.func_190926_b() && stack.func_77973_b() == DEFeatures.creativeExchanger) {
            final List<BlockPos> blocks = CreativeExchanger.getBlocksToReplace(stack, mc.field_71476_x.func_178782_a(), world, mc.field_71476_x.field_178784_b);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            final double offsetX = player.field_70169_q + (player.field_70165_t - player.field_70169_q) * partialTicks;
            final double offsetY = player.field_70167_r + (player.field_70163_u - player.field_70167_r) * partialTicks;
            final double offsetZ = player.field_70166_s + (player.field_70161_v - player.field_70166_s) * partialTicks;
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_187441_d(2.0f);
            GlStateManager.func_179090_x();
            for (final BlockPos block : blocks) {
                if (world.func_175623_d(block)) {
                    continue;
                }
                final double renderX = block.func_177958_n() - offsetX;
                final double renderY = block.func_177956_o() - offsetY;
                final double renderZ = block.func_177952_p() - offsetZ;
                final Cuboid6 box = new Cuboid6(renderX, renderY, renderZ, renderX + 1.0, renderY + 1.0, renderZ + 1.0).expand(0.001, 0.001, 0.001);
                float colour = 1.0f;
                if (!world.func_180495_p(block.func_177972_a(mc.field_71476_x.field_178784_b)).func_177230_c().func_176200_f((IBlockAccess)world, block.func_177972_a(mc.field_71476_x.field_178784_b))) {
                    GlStateManager.func_179097_i();
                    colour = 0.2f;
                }
                GL11.glColor4f(colour, colour, colour, colour);
                RenderUtils.drawCuboidOutline(box);
                if (world.func_180495_p(block.func_177972_a(mc.field_71476_x.field_178784_b)).func_177230_c().func_176200_f((IBlockAccess)world, block.func_177972_a(mc.field_71476_x.field_178784_b))) {
                    continue;
                }
                GlStateManager.func_179126_j();
            }
            GlStateManager.func_179098_w();
            GlStateManager.func_179084_k();
        }
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof MiningToolBase) || !ToolConfigHelper.getBooleanField("showDigAOE", stack)) {
            return;
        }
        final BlockPos pos = mc.field_71476_x.func_178782_a();
        final IBlockState state = world.func_180495_p(pos);
        final MiningToolBase tool = (MiningToolBase)stack.func_77973_b();
        if (!tool.isToolEffective(stack, state)) {
            return;
        }
        this.renderMiningAOE(world, stack, pos, player, partialTicks);
    }
    
    private void renderMiningAOE(final World world, final ItemStack stack, final BlockPos pos, final EntityPlayerSP player, final float partialTicks) {
        final MiningToolBase tool = (MiningToolBase)stack.func_77973_b();
        final PairKV<BlockPos, BlockPos> aoe = tool.getMiningArea(pos, (EntityPlayer)player, tool.getDigAOE(stack), tool.getDigDepth(stack));
        final List<BlockPos> blocks = Lists.newArrayList(BlockPos.func_177980_a((BlockPos)aoe.getKey(), (BlockPos)aoe.getValue()));
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        final double offsetX = player.field_70169_q + (player.field_70165_t - player.field_70169_q) * partialTicks;
        final double offsetY = player.field_70167_r + (player.field_70163_u - player.field_70167_r) * partialTicks;
        final double offsetZ = player.field_70166_s + (player.field_70161_v - player.field_70166_s) * partialTicks;
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_187441_d(2.0f);
        GlStateManager.func_179090_x();
        GlStateManager.func_179097_i();
        buffer.func_181668_a(1, DefaultVertexFormats.field_181706_f);
        for (final BlockPos block : blocks) {
            final IBlockState state = world.func_180495_p(block);
            if (!tool.isToolEffective(stack, state)) {
                continue;
            }
            final double renderX = block.func_177958_n() - offsetX;
            final double renderY = block.func_177956_o() - offsetY;
            final double renderZ = block.func_177952_p() - offsetZ;
            final AxisAlignedBB box = new AxisAlignedBB(renderX, renderY, renderZ, renderX + 1.0, renderY + 1.0, renderZ + 1.0).func_186664_h(0.49);
            final double rDist = Utils.getDistanceSq((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), (double)block.func_177958_n(), (double)block.func_177956_o(), (double)block.func_177952_p());
            float colour = 1.0f - (float)rDist / 100.0f;
            if (colour < 0.1f) {
                colour = 0.1f;
            }
            float alpha = colour;
            if (alpha < 0.15) {
                alpha = 0.15f;
            }
            final float r = 0.0f;
            final float g = 1.0f;
            final float b = 1.0f;
            buffer.func_181662_b(box.field_72340_a, box.field_72338_b, box.field_72339_c).func_181666_a(r * colour, g * colour, b * colour, alpha).func_181675_d();
            buffer.func_181662_b(box.field_72336_d, box.field_72337_e, box.field_72334_f).func_181666_a(r * colour, g * colour, b * colour, alpha).func_181675_d();
            buffer.func_181662_b(box.field_72336_d, box.field_72338_b, box.field_72339_c).func_181666_a(r * colour, g * colour, b * colour, alpha).func_181675_d();
            buffer.func_181662_b(box.field_72340_a, box.field_72337_e, box.field_72334_f).func_181666_a(r * colour, g * colour, b * colour, alpha).func_181675_d();
            buffer.func_181662_b(box.field_72340_a, box.field_72338_b, box.field_72334_f).func_181666_a(r * colour, g * colour, b * colour, alpha).func_181675_d();
            buffer.func_181662_b(box.field_72336_d, box.field_72337_e, box.field_72339_c).func_181666_a(r * colour, g * colour, b * colour, alpha).func_181675_d();
            buffer.func_181662_b(box.field_72336_d, box.field_72338_b, box.field_72334_f).func_181666_a(r * colour, g * colour, b * colour, alpha).func_181675_d();
            buffer.func_181662_b(box.field_72340_a, box.field_72337_e, box.field_72339_c).func_181666_a(r * colour, g * colour, b * colour, alpha).func_181675_d();
        }
        tessellator.func_78381_a();
        GlStateManager.func_179126_j();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    public static void triggerExplosionEffect(final BlockPos pos) {
        ClientEventHandler.explosionPos = pos;
        ClientEventHandler.explosionRetreating = false;
        ClientEventHandler.explosionAnimation = 0.0;
        ClientEventHandler.explosionTime = 0;
        ProcessHandlerClient.addProcess((IProcess)new DelayedExecutor(5, new Object[0]) {
            public void execute(final Object[] args) {
                FMLClientHandler.instance().reloadRenderers();
            }
        });
    }
    
    private void updateExplosion() {
        if (Minecraft.func_71410_x().func_147113_T()) {
            return;
        }
        ++ClientEventHandler.explosionTime;
        if (!ClientEventHandler.explosionRetreating) {
            ClientEventHandler.explosionAnimation += 0.05;
            if (ClientEventHandler.explosionAnimation >= 1.0) {
                ClientEventHandler.explosionAnimation = 1.0;
                ClientEventHandler.explosionRetreating = true;
            }
        }
        else {
            if (ClientEventHandler.explosionAnimation <= 0.0) {
                ClientEventHandler.explosionAnimation = 0.0;
                ClientEventHandler.explosionPos = null;
                return;
            }
            ClientEventHandler.explosionAnimation -= 0.01;
        }
    }
    
    private void updateExplosionAnimation(final Minecraft mc, final World world, final ScaledResolution resolution, final float partialTick) {
        final Entity entity = mc.func_175606_aa();
        final float x = (float)(entity.field_70169_q + (entity.field_70165_t - entity.field_70169_q) * partialTick);
        final float y = (float)(entity.field_70167_r + (entity.field_70163_u - entity.field_70167_r) * partialTick);
        final float z = (float)(entity.field_70166_s + (entity.field_70161_v - entity.field_70166_s) * partialTick);
        final Vector3 targetPos = Vector3.fromBlockPosCenter(ClientEventHandler.explosionPos);
        targetPos.subtract((double)x, (double)y, (double)z);
        GLU.gluProject((float)targetPos.x, (float)targetPos.y, (float)targetPos.z, new Matrix4().toFloatBuffer(), ActiveRenderInfo.field_178813_c, ActiveRenderInfo.field_178814_a, ClientEventHandler.winPos);
        final boolean behind = ClientEventHandler.winPos.get(2) > 1.0f;
        final float screenX = behind ? -1.0f : (ClientEventHandler.winPos.get(0) / mc.field_71443_c);
        final float screenY = behind ? -1.0f : (ClientEventHandler.winPos.get(1) / mc.field_71440_d);
        if (!DEShaders.useShaders() || ClientEventHandler.explosionRetreating) {
            float alpha;
            if (ClientEventHandler.explosionAnimation <= 0.0) {
                alpha = 0.0f;
            }
            else if (ClientEventHandler.explosionRetreating) {
                alpha = (float)ClientEventHandler.explosionAnimation - partialTick * 0.003f;
            }
            else {
                alpha = (float)ClientEventHandler.explosionAnimation + partialTick * 0.2f;
            }
            GuiHelper.drawColouredRect(0, 0, resolution.func_78326_a(), resolution.func_78328_b(), 0xFFFFFF | (int)(alpha * 255.0f) << 24);
        }
        else {
            if (ClientEventHandler.explosionShader == null) {
                (ClientEventHandler.explosionShader = new ShaderProgram()).attachShader(DEShaders.explosionOverlay);
            }
            ClientEventHandler.explosionShader.useShader(cache -> {
                cache.glUniform2F("screenPos", screenX, screenY);
                cache.glUniform1F("intensity", (float)ClientEventHandler.explosionAnimation);
                cache.glUniform2F("screenSize", (float)mc.field_71443_c, (float)mc.field_71440_d);
            });
            GuiHelper.drawColouredRect(0, 0, resolution.func_78326_a(), resolution.func_78328_b(), -1);
            ClientEventHandler.explosionShader.releaseShader();
        }
    }
    
    static {
        ClientEventHandler.playerShieldStatus = new HashMap<EntityPlayer, PairKV<Float, Integer>>();
        ClientEventHandler.splashTextMapping = new ObfMapping("net/minecraft/client/gui/GuiMainMenu", "field_110353_x");
        ClientEventHandler.winPos = GLAllocation.func_74529_h(3);
        ClientEventHandler.playerHoldingWrench = false;
        ClientEventHandler.rand = new Random();
        ClientEventHandler.shieldModel = null;
        ClientEventHandler.explosionPos = null;
        ClientEventHandler.explosionAnimation = 0.0;
        ClientEventHandler.explosionTime = 0;
        ClientEventHandler.explosionRetreating = false;
        VIEWPORT = GLAllocation.func_74524_c(64).asIntBuffer();
        MODELVIEW = GLAllocation.func_74529_h(16);
        PROJECTION = GLAllocation.func_74529_h(16);
    }
}
