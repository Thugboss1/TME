// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.overlay;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import mcp.mobius.waila.utils.WailaExceptionHandler;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.impl.ConfigHandler;
import mcp.mobius.waila.api.IWailaBlockDecorator;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import net.minecraft.client.Minecraft;
import mcp.mobius.waila.api.impl.DataAccessorCommon;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "waila", value = { Side.CLIENT })
public class DecoratorRenderer
{
    @SubscribeEvent
    public static void onRenderWorldLast(final RenderWorldLastEvent event) {
        if (RayTracing.instance().getTarget() == null || RayTracing.instance().getTargetStack().func_190926_b()) {
            return;
        }
        final double partialTicks = event.getPartialTicks();
        final DataAccessorCommon accessor = DataAccessorCommon.instance;
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final Entity viewEntity = Minecraft.func_71410_x().func_175606_aa();
        if (world == null || player == null || viewEntity == null) {
            return;
        }
        accessor.set(world, player, RayTracing.instance().getTarget(), viewEntity, partialTicks);
        final Block block = accessor.getBlock();
        if (!ModuleRegistrar.instance().hasBlockDecorator(block)) {
            return;
        }
        GlStateManager.func_179123_a();
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179132_a(false);
        for (final List<IWailaBlockDecorator> decoratorsList : ModuleRegistrar.instance().getBlockDecorators(block).values()) {
            for (final IWailaBlockDecorator decorator : decoratorsList) {
                try {
                    GlStateManager.func_179094_E();
                    decorator.decorateBlock(RayTracing.instance().getTargetStack(), accessor, ConfigHandler.instance());
                    GlStateManager.func_179121_F();
                }
                catch (final Throwable e) {
                    GlStateManager.func_179121_F();
                    WailaExceptionHandler.handleErr(e, decorator.getClass().toString(), null);
                }
            }
        }
        GlStateManager.func_179098_w();
        GlStateManager.func_179099_b();
    }
}
