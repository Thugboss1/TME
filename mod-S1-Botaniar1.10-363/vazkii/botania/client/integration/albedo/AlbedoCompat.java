// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.albedo;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import elucent.albedo.event.GatherLightsEvent;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import java.util.function.Function;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.common.entity.EntityMagicLandmine;
import vazkii.botania.common.entity.EntityBabylonWeapon;
import vazkii.botania.common.entity.EntityFallingStar;
import java.awt.Color;
import vazkii.botania.common.block.tile.TileLightRelay;
import vazkii.botania.common.entity.EntityManaBurst;
import vazkii.botania.common.entity.EntityPixie;
import elucent.albedo.lighting.Light;
import vazkii.botania.common.entity.EntityFlameRing;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.common.capabilities.CapabilityInject;
import elucent.albedo.lighting.ILightProvider;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.ResourceLocation;

public class AlbedoCompat
{
    private static ResourceLocation CAP_NAME;
    @CapabilityInject(ILightProvider.class)
    private static final Capability<ILightProvider> LIGHT_CAPABILITY;
    
    @SubscribeEvent
    public static void attachLights(final AttachCapabilitiesEvent<Entity> event) {
        final Entity e = (Entity)event.getObject();
        if (e instanceof EntityFlameRing) {
            addLight(event, entity -> Light.builder().pos(entity).color(1.0f, 0.5f, 0.0f).radius(20.0f).build());
        }
        else if (e instanceof EntityPixie) {
            addLight(event, pixie -> (pixie.getType() == 1) ? null : Light.builder().pos((Entity)pixie).color(1.0f, 0.0f, 0.5f).radius(8.0f).build());
        }
        else if (e instanceof EntityManaBurst) {
            addLight(event, burst -> {
                final int color = burst.getColor();
                return Light.builder().pos(burst.field_70165_t - burst.field_70159_w, burst.field_70163_u - burst.field_70181_x, burst.field_70161_v - burst.field_70179_y).color(color, false).radius(burst.getParticleSize() * 8.0f).build();
            });
        }
        else if (e instanceof TileLightRelay.EntityPlayerMover) {
            addLight(event, mover -> {
                if (mover.func_184188_bt().isEmpty()) {
                    return null;
                }
                else {
                    final Entity passenger = mover.func_184188_bt().get(0);
                    final Color color2 = Color.getHSBColor(passenger.field_70173_aa / 36.0f, 1.0f, 1.0f);
                    return Light.builder().pos((Entity)mover).color(color2.getRGB(), false).radius(5.0f).build();
                }
            });
        }
        else if (e instanceof EntityFallingStar) {
            addLight(event, entity -> Light.builder().pos(entity).color(1.0f, 0.0f, 1.0f).radius(12.0f).build());
        }
        else if (e instanceof EntityBabylonWeapon) {
            addLight(event, entity -> Light.builder().pos(entity).color(1.0f, 1.0f, 0.0f).radius(8.0f).build());
        }
        else if (e instanceof EntityMagicLandmine) {
            addLight(event, entity -> Light.builder().pos(entity).color(0.6f, 0.0f, 1.0f).radius(15.0f).build());
        }
    }
    
    private static <T extends Entity> void addLight(final AttachCapabilitiesEvent<Entity> event, final Function<T, Light> lightFunction) {
        event.addCapability(AlbedoCompat.CAP_NAME, (ICapabilityProvider)new BotaniaLightProvider((Function<Entity, Light>)lightFunction));
    }
    
    static {
        AlbedoCompat.CAP_NAME = new ResourceLocation("botania", "albedo_light");
        LIGHT_CAPABILITY = null;
    }
    
    private static class BotaniaLightProvider<E extends Entity> implements ILightProvider, ICapabilityProvider
    {
        private Function<E, Light> lightFunction;
        
        BotaniaLightProvider(final Function<E, Light> light) {
            this.lightFunction = light;
        }
        
        public void gatherLights(final GatherLightsEvent event, final Entity context) {
            final Light light = this.lightFunction.apply((E)context);
            if (light != null) {
                event.add(light);
            }
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == AlbedoCompat.LIGHT_CAPABILITY;
        }
        
        @Nullable
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            return (T)((capability == AlbedoCompat.LIGHT_CAPABILITY) ? AlbedoCompat.LIGHT_CAPABILITY.cast((Object)this) : null);
        }
    }
}
