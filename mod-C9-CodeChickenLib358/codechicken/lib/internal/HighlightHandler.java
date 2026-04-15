// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal;

import codechicken.lib.colour.EnumColour;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import codechicken.lib.render.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraft.util.math.BlockPos;
import codechicken.lib.colour.Colour;
import codechicken.lib.vec.Cuboid6;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "codechickenlib")
public class HighlightHandler
{
    public static final Cuboid6 BOX;
    public static final Colour RED;
    public static final Colour BLACK;
    public static BlockPos highlight;
    public static boolean useDepth;
    
    @SubscribeEvent
    public static void renderWorldLast(final RenderWorldLastEvent event) {
        if (HighlightHandler.highlight != null) {
            GlStateManager.func_179094_E();
            RenderUtils.translateToWorldCoords(Minecraft.func_71410_x().func_175606_aa(), event.getPartialTicks());
            GlStateManager.func_179109_b((float)HighlightHandler.highlight.func_177958_n(), (float)HighlightHandler.highlight.func_177956_o(), (float)HighlightHandler.highlight.func_177952_p());
            GlStateManager.func_179090_x();
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179132_a(false);
            if (!HighlightHandler.useDepth) {
                GlStateManager.func_179097_i();
            }
            HighlightHandler.RED.glColour();
            RenderUtils.drawCuboidSolid(HighlightHandler.BOX);
            HighlightHandler.BLACK.glColour();
            RenderUtils.drawCuboidOutline(HighlightHandler.BOX);
            if (!HighlightHandler.useDepth) {
                GlStateManager.func_179126_j();
            }
            GlStateManager.func_179132_a(true);
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            GlStateManager.func_179084_k();
            GlStateManager.func_179098_w();
            GlStateManager.func_179121_F();
        }
    }
    
    static {
        BOX = Cuboid6.full.copy().expand(0.02);
        RED = EnumColour.RED.getColour(128);
        BLACK = EnumColour.BLACK.getColour(128);
        HighlightHandler.useDepth = true;
    }
}
