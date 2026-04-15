// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.item.map;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumHand;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderSpecificHandEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.RenderItemInFrameEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.IdentityHashMap;

public class MapRenderRegistry
{
    private static IdentityHashMap<Item, IMapRenderer> mapRenderers;
    
    public static boolean shouldHandle(final ItemStack stack, final boolean inFrame) {
        final IMapRenderer mapRenderer = MapRenderRegistry.mapRenderers.get(stack.func_77973_b());
        return mapRenderer != null && mapRenderer.shouldHandle(stack, inFrame);
    }
    
    public static void handleRender(final ItemStack stack, final boolean inFrame) {
        final IMapRenderer mapRenderer = MapRenderRegistry.mapRenderers.get(stack.func_77973_b());
        if (mapRenderer != null) {
            mapRenderer.renderMap(stack, inFrame);
        }
    }
    
    public static void registerMapRenderer(final Item item, final IMapRenderer mapRenderer) {
        MapRenderRegistry.mapRenderers.put(item, mapRenderer);
    }
    
    @SubscribeEvent
    public void onItemFrameRender(final RenderItemInFrameEvent event) {
        if (shouldHandle(event.getItem(), true)) {
            event.setCanceled(true);
            handleRender(event.getItem(), true);
        }
    }
    
    @SubscribeEvent
    public void renderFirstPersonHand(final RenderSpecificHandEvent event) {
        final ItemStack stack = event.getItemStack();
        if (!shouldHandle(stack, false)) {
            return;
        }
        event.setCanceled(true);
        final Minecraft minecraft = Minecraft.func_71410_x();
        final ItemRenderer itemRenderer = minecraft.func_175597_ag();
        final AbstractClientPlayer player = (AbstractClientPlayer)minecraft.field_71439_g;
        final EnumHand hand = event.getHand();
        final float partialTicks = event.getPartialTicks();
        final float interpPitch = event.getInterpolatedPitch();
        final float swingProgress = event.getSwingProgress();
        final float equipProgress = event.getEquipProgress();
        final boolean flag = hand == EnumHand.MAIN_HAND;
        final EnumHandSide handSide = flag ? player.func_184591_cq() : player.func_184591_cq().func_188468_a();
        GlStateManager.func_179094_E();
        if (flag && minecraft.func_175597_ag().field_187468_e.func_190926_b()) {
            final float f = MathHelper.func_76129_c(swingProgress);
            final float f2 = -0.2f * MathHelper.func_76126_a(swingProgress * 3.1415927f);
            final float f3 = -0.4f * MathHelper.func_76126_a(f * 3.1415927f);
            GlStateManager.func_179109_b(0.0f, -f2 / 2.0f, f3);
            final float f4 = itemRenderer.func_178100_c(interpPitch);
            GlStateManager.func_179109_b(0.0f, 0.04f + equipProgress * -1.2f + f4 * -0.5f, -0.72f);
            GlStateManager.func_179114_b(f4 * -85.0f, 1.0f, 0.0f, 0.0f);
            itemRenderer.func_187466_c();
            final float f5 = MathHelper.func_76126_a(f * 3.1415927f);
            GlStateManager.func_179114_b(f5 * 20.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
            handleRender(stack, false);
        }
        else {
            final float f = (handSide == EnumHandSide.RIGHT) ? 1.0f : -1.0f;
            GlStateManager.func_179109_b(f * 0.125f, -0.125f, 0.0f);
            if (!player.func_82150_aj()) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179114_b(f * 10.0f, 0.0f, 0.0f, 1.0f);
                itemRenderer.func_187456_a(equipProgress, swingProgress, handSide);
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(f * 0.51f, -0.08f + equipProgress * -1.2f, -0.75f);
            final float f2 = MathHelper.func_76129_c(swingProgress);
            final float f3 = MathHelper.func_76126_a(f2 * 3.1415927f);
            final float f4 = -0.5f * f3;
            final float f5 = 0.4f * MathHelper.func_76126_a(f2 * 6.2831855f);
            final float f6 = -0.3f * MathHelper.func_76126_a(swingProgress * 3.1415927f);
            GlStateManager.func_179109_b(f * f4, f5 - 0.3f * f3, f6);
            GlStateManager.func_179114_b(f3 * -45.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(f * f3 * -30.0f, 0.0f, 1.0f, 0.0f);
            handleRender(stack, false);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        MapRenderRegistry.mapRenderers = new IdentityHashMap<Item, IMapRenderer>();
    }
}
