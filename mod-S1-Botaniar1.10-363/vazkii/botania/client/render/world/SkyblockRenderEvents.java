// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.world;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.IRenderHandler;
import net.minecraft.world.World;
import vazkii.botania.common.world.WorldTypeSkyblock;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class SkyblockRenderEvents
{
    @SubscribeEvent
    public static void onRender(final RenderWorldLastEvent event) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (ConfigHandler.enableFancySkybox && world.field_73011_w.getDimension() == 0 && (ConfigHandler.enableFancySkyboxInNormalWorlds || WorldTypeSkyblock.isWorldSkyblock((World)Minecraft.func_71410_x().field_71441_e)) && !(world.field_73011_w.getSkyRenderer() instanceof SkyblockSkyRenderer)) {
            world.field_73011_w.setSkyRenderer((IRenderHandler)new SkyblockSkyRenderer());
        }
    }
}
