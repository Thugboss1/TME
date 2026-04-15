// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.util;

import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.client.ClientProxy;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import hellfirepvp.modularmachinery.common.selection.PlayerStructureSelectionHelper;
import hellfirepvp.modularmachinery.common.item.ItemConstructTool;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderWorldLastEvent;

public class SelectionBoxRenderHelper
{
    @SubscribeEvent
    public void onRenderLast(final RenderWorldLastEvent event) {
        if (Minecraft.func_71410_x().field_71439_g == null) {
            return;
        }
        ItemStack held = Minecraft.func_71410_x().field_71439_g.func_184614_ca();
        if (held.func_190926_b()) {
            held = Minecraft.func_71410_x().field_71439_g.func_184592_cb();
        }
        if (!held.func_190926_b() && held.func_77973_b() instanceof ItemConstructTool) {
            final PlayerStructureSelectionHelper.StructureSelection sel = PlayerStructureSelectionHelper.clientSelection;
            if (sel != null) {
                final List<BlockPos> toRender = sel.getSelectedPositions().stream().filter(pos -> pos.func_177951_i((Vec3i)Minecraft.func_71410_x().field_71439_g.func_180425_c()) <= 1024.0).collect((Collector<? super Object, ?, List<BlockPos>>)Collectors.toList());
                RenderingUtils.drawWhiteOutlineCubes(toRender, event.getPartialTicks());
            }
        }
        ClientProxy.renderHelper.renderTranslucentBlocks();
    }
    
    @SubscribeEvent
    public void onRightClick(final PlayerInteractEvent event) {
        if (event.getEntityPlayer().equals((Object)Minecraft.func_71410_x().field_71439_g) && (event instanceof PlayerInteractEvent.RightClickBlock || event instanceof PlayerInteractEvent.RightClickEmpty || event instanceof PlayerInteractEvent.RightClickItem) && ClientProxy.renderHelper.placePreview()) {
            event.setCancellationResult(EnumActionResult.FAIL);
            if (event.isCancelable()) {
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public void purgeDisconnect(final FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        PlayerStructureSelectionHelper.clientSelection = null;
        ClientProxy.renderHelper.unloadWorld();
    }
    
    @SubscribeEvent
    public void onWorldChange(final WorldEvent.Unload unload) {
        if (unload.getWorld().field_72995_K) {
            ClientProxy.renderHelper.unloadWorld();
        }
    }
}
