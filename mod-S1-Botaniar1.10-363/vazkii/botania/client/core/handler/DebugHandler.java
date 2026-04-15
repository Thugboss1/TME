// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.opengl.ContextCapabilities;
import net.minecraft.entity.Entity;
import java.util.UUID;
import net.minecraft.world.World;
import net.minecraft.util.text.TextFormatting;
import java.util.Optional;
import net.minecraftforge.common.property.IUnlistedProperty;
import java.util.Map;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.world.IBlockAccess;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import net.minecraft.client.gui.GuiScreen;
import vazkii.botania.common.core.handler.ManaNetworkHandler;
import vazkii.botania.client.fx.ParticleRenderDispatcher;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class DebugHandler
{
    private static final String PREFIX;
    
    private DebugHandler() {
    }
    
    @SubscribeEvent
    public static void onDrawDebugText(final RenderGameOverlayEvent.Text event) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (ConfigHandler.debugInfo && Minecraft.func_71410_x().field_71474_y.field_74330_P) {
            event.getLeft().add("");
            String version = "r1.10-363";
            if (version.contains("GRADLE")) {
                version = "N/A";
            }
            event.getLeft().add(DebugHandler.PREFIX + "pS: " + ParticleRenderDispatcher.sparkleFxCount + ", pFS: " + ParticleRenderDispatcher.fakeSparkleFxCount + ", pW: " + ParticleRenderDispatcher.wispFxCount + ", pDIW: " + ParticleRenderDispatcher.depthIgnoringWispFxCount + ", pLB: " + ParticleRenderDispatcher.lightningCount);
            event.getLeft().add(DebugHandler.PREFIX + "(CLIENT) netColl: " + ManaNetworkHandler.instance.getAllCollectorsInWorld(world).size() + ", netPool: " + ManaNetworkHandler.instance.getAllPoolsInWorld(world).size() + ", rv: " + version);
            if (Minecraft.func_71410_x().func_71356_B()) {
                final UUID id = Minecraft.func_71410_x().field_71439_g.func_110124_au();
                final Entity ent = Minecraft.func_71410_x().func_71401_C().func_175576_a(id);
                if (ent != null) {
                    final World serverWorld = Minecraft.func_71410_x().func_71401_C().func_175576_a(id).field_70170_p;
                    event.getLeft().add(DebugHandler.PREFIX + String.format("(INTEGRATED SERVER DIM %d) netColl : %d, netPool: %d", serverWorld.field_73011_w.getDimension(), ManaNetworkHandler.instance.getAllCollectorsInWorld(serverWorld).size(), ManaNetworkHandler.instance.getAllPoolsInWorld(serverWorld).size()));
                }
            }
            if (GuiScreen.func_146271_m() && GuiScreen.func_146272_n()) {
                event.getLeft().add(DebugHandler.PREFIX + "Config Context");
                event.getLeft().add("  shaders.enabled: " + ConfigHandler.useShaders);
                event.getLeft().add("  shaders.secondaryUnit: " + ConfigHandler.glSecondaryTextureUnit);
                final ContextCapabilities caps = GLContext.getCapabilities();
                event.getLeft().add(DebugHandler.PREFIX + "OpenGL Context");
                event.getLeft().add("  GL_VERSION: " + GL11.glGetString(7938));
                event.getLeft().add("  GL_RENDERER: " + GL11.glGetString(7937));
                event.getLeft().add("  GL_SHADING_LANGUAGE_VERSION: " + GL11.glGetString(35724));
                event.getLeft().add("  GL_MAX_TEXTURE_IMAGE_UNITS_ARB: " + GL11.glGetInteger(34930));
                event.getLeft().add("  GL_ARB_multitexture: " + caps.GL_ARB_multitexture);
                event.getLeft().add("  GL_ARB_texture_non_power_of_two: " + caps.GL_ARB_texture_non_power_of_two);
                event.getLeft().add("  OpenGL13: " + caps.OpenGL13);
                if (Minecraft.func_71410_x().field_71476_x != null && Minecraft.func_71410_x().field_71476_x.func_178782_a() != null) {
                    final BlockPos pos = Minecraft.func_71410_x().field_71476_x.func_178782_a();
                    IBlockState state = world.func_180495_p(pos);
                    state = state.func_185899_b((IBlockAccess)world, pos);
                    state = state.func_177230_c().getExtendedState(state, (IBlockAccess)world, pos);
                    if (state instanceof IExtendedBlockState) {
                        try {
                            for (final Map.Entry<IUnlistedProperty<?>, Optional<?>> e : ((IExtendedBlockState)state).getUnlistedProperties().entrySet()) {
                                event.getRight().add(TextFormatting.LIGHT_PURPLE + e.getKey().getName() + ": " + TextFormatting.RESET + e.getValue().orElse(null));
                            }
                        }
                        catch (final Throwable t) {
                            event.getRight().add("Error getting extended state");
                        }
                    }
                }
            }
            else if (Minecraft.field_142025_a) {
                event.getLeft().add(DebugHandler.PREFIX + "SHIFT+CMD for context");
            }
            else {
                event.getLeft().add(DebugHandler.PREFIX + "SHIFT+CTRL for context");
            }
        }
    }
    
    static {
        PREFIX = TextFormatting.GREEN + "[Botania] " + TextFormatting.RESET;
    }
}
