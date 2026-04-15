// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client;

import java.util.Map;
import artifacts.client.model.layer.LayerShirt;
import artifacts.client.model.layer.LayerNightVisionGoggles;
import artifacts.client.model.layer.LayerDrinkingHat;
import artifacts.client.model.layer.LayerSnorkel;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import artifacts.client.model.layer.LayerGloves;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import artifacts.client.renderer.RenderHallowStar;
import artifacts.common.entity.EntityHallowStar;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import artifacts.client.renderer.RenderMimic;
import artifacts.common.entity.EntityMimic;
import artifacts.common.IProxy;

public class ClientProxy implements IProxy
{
    @Override
    public void preInit() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityMimic.class, (IRenderFactory)RenderMimic.FACTORY);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityHallowStar.class, (IRenderFactory)RenderHallowStar.FACTORY);
    }
    
    @Override
    public void init() {
        addRenderLayers();
    }
    
    @Override
    public void postInit() {
    }
    
    @Override
    public void registerItemRenderer(final Item item, final int meta, final String name) {
        ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation("artifacts:" + name, "inventory"));
    }
    
    private static void addRenderLayers() {
        final Map<String, RenderPlayer> skinMap = Minecraft.func_71410_x().func_175598_ae().getSkinMap();
        RenderPlayer renderPlayer = skinMap.get("default");
        renderPlayer.func_177094_a((LayerRenderer)new LayerGloves(false, renderPlayer));
        renderPlayer.func_177094_a((LayerRenderer)new LayerSnorkel(renderPlayer));
        renderPlayer.func_177094_a((LayerRenderer)new LayerDrinkingHat(renderPlayer));
        renderPlayer.func_177094_a((LayerRenderer)new LayerNightVisionGoggles(renderPlayer));
        renderPlayer.func_177094_a((LayerRenderer)new LayerShirt(renderPlayer, false));
        renderPlayer = skinMap.get("slim");
        renderPlayer.func_177094_a((LayerRenderer)new LayerGloves(true, renderPlayer));
        renderPlayer.func_177094_a((LayerRenderer)new LayerSnorkel(renderPlayer));
        renderPlayer.func_177094_a((LayerRenderer)new LayerDrinkingHat(renderPlayer));
        renderPlayer.func_177094_a((LayerRenderer)new LayerNightVisionGoggles(renderPlayer));
        renderPlayer.func_177094_a((LayerRenderer)new LayerShirt(renderPlayer, true));
    }
}
