// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.util;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;

public class DebugOverlayHelper
{
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onTextOverlay(final RenderGameOverlayEvent.Text event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71474_y.field_74330_P && !event.getRight().isEmpty() && mc.field_71476_x != null && mc.field_71476_x.field_72313_a == RayTraceResult.Type.BLOCK && mc.field_71476_x.func_178782_a() != null) {
            final BlockPos pos = mc.field_71476_x.func_178782_a();
            final IBlockState state = mc.field_71441_e.func_180495_p(pos);
            try {
                final int meta = state.func_177230_c().func_176201_c(state);
                event.getRight().add("");
                event.getRight().add("serialized as metadata: " + meta);
            }
            catch (final Exception ex) {}
        }
    }
}
