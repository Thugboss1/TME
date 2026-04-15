// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.util.math.Vec3d;
import elucent.albedo.lighting.Light;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTeslaCoil;
import elucent.albedo.event.GatherLightsEvent;
import net.minecraftforge.common.MinecraftForge;

public class AlbedoHelper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void gatherLights(final GatherLightsEvent event) {
        for (final TileEntityTeslaCoil.LightningAnimation animation : TileEntityTeslaCoil.effectMap.values()) {
            if (animation.shoudlRecalculateLightning()) {
                animation.createLightning(Utils.RAND);
            }
            final Light.Builder builder = Light.builder();
            builder.radius(2.5f);
            builder.color(0.3019608f, 0.2901961f, 0.59607846f);
            for (final Vec3d point : animation.subPoints) {
                builder.pos(point);
                event.getLightList().add(builder.build());
            }
        }
    }
    
    @Override
    public void postInit() {
    }
}
