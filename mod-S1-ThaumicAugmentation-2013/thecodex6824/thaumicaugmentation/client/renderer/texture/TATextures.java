// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.texture;

import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.util.ResourceLocation;

public class TATextures
{
    public static final ResourceLocation GRID;
    public static final ResourceLocation SIDE;
    public static final ResourceLocation MONITOR_BASE_TEXTURE;
    public static final ResourceLocation MONITOR_GLASS_TEXTURE;
    public static final ResourceLocation TUNNEL;
    public static final ResourceLocation MIRROR_PARTICLES;
    public static final ResourceLocation HARNESS_BASE_TEXTURE;
    public static final ResourceLocation THAUMOSTATIC_TEXTURE;
    public static final ResourceLocation THAUMOSTATIC_MODEL;
    public static final ResourceLocation LIGHTNING_TEXTURE;
    public static final ResourceLocation ELYTRA_TEXTURE;
    public static final ResourceLocation AUTOCASTER_NORMAL;
    public static final ResourceLocation AUTOCASTER_ELDRITCH;
    public static final ResourceLocation EMPTINESS_SKY;
    public static final ResourceLocation[] BASE_LAYERS;
    public static final ResourceLocation[] RUNE_LAYERS;
    public static final ResourceLocation ELYTRA_BOOSTER_TEXTURE;
    public static final ResourceLocation VANILLA_BANNER_BASE;
    public static final ResourceLocation TC_BANNER;
    public static final ResourceLocation CRIMSON_BANNER;
    public static final ResourceLocation BEAM;
    public static final ResourceLocation LASER;
    public static final ResourceLocation FRAME;
    public static final ResourceLocation RIFT;
    public static final ResourceLocation MIRROR;
    public static final ResourceLocation ELDRITCH_CUBE;
    public static final ResourceLocation ELDRITCH_PORTAL;
    public static final ResourceLocation TC_HUD;
    public static final ResourceLocation TC_PARTICLES;
    public static final ResourceLocation NODE;
    
    public static void setupTextures() {
        final SimpleTexture tex = new SimpleTexture(TATextures.MIRROR);
        if (Minecraft.func_71410_x().func_110434_K().func_110579_a(TATextures.MIRROR, (ITextureObject)tex)) {
            tex.func_174936_b(true, false);
        }
    }
    
    static {
        GRID = new ResourceLocation("thaumcraft", "textures/misc/gridblock.png");
        SIDE = new ResourceLocation("thaumcraft", "textures/models/dioptra_side.png");
        MONITOR_BASE_TEXTURE = new ResourceLocation("thaumicaugmentation", "textures/blocks/rift_monitor_meter.png");
        MONITOR_GLASS_TEXTURE = new ResourceLocation("thaumicaugmentation", "textures/blocks/rift_monitor_glass.png");
        TUNNEL = new ResourceLocation("thaumcraft", "textures/misc/tunnel.png");
        MIRROR_PARTICLES = new ResourceLocation("thaumcraft", "textures/misc/particlefield.png");
        HARNESS_BASE_TEXTURE = new ResourceLocation("thaumicaugmentation", "textures/models/harness/harness_base.png");
        THAUMOSTATIC_TEXTURE = new ResourceLocation("thaumicaugmentation", "textures/models/harness/thaumostatic_module.png");
        THAUMOSTATIC_MODEL = new ResourceLocation("thaumicaugmentation", "models/entity/thaumostatic_module.obj");
        LIGHTNING_TEXTURE = new ResourceLocation("thaumicaugmentation", "textures/models/harness/lightning_ring.png");
        ELYTRA_TEXTURE = new ResourceLocation("minecraft", "textures/entity/elytra.png");
        AUTOCASTER_NORMAL = new ResourceLocation("thaumicaugmentation", "textures/entities/autocaster.png");
        AUTOCASTER_ELDRITCH = new ResourceLocation("thaumicaugmentation", "textures/entities/autocaster_eldritch.png");
        EMPTINESS_SKY = new ResourceLocation("thaumicaugmentation", "textures/environment/emptiness_sky.png");
        BASE_LAYERS = new ResourceLocation[] { new ResourceLocation("thaumicaugmentation", "textures/models/void_shield_base_layer1.png"), new ResourceLocation("thaumicaugmentation", "textures/models/void_shield_base_layer2.png"), new ResourceLocation("thaumicaugmentation", "textures/models/void_shield_base_layer3.png") };
        RUNE_LAYERS = new ResourceLocation[] { new ResourceLocation("thaumicaugmentation", "textures/models/void_shield_runes_layer1.png"), new ResourceLocation("thaumicaugmentation", "textures/models/void_shield_runes_layer2.png"), new ResourceLocation("thaumicaugmentation", "textures/models/void_shield_runes_layer3.png") };
        ELYTRA_BOOSTER_TEXTURE = new ResourceLocation("thaumicaugmentation", "textures/models/harness/elytra_booster.png");
        VANILLA_BANNER_BASE = new ResourceLocation("minecraft", "textures/entity/banner_base.png");
        TC_BANNER = new ResourceLocation("thaumcraft", "textures/models/banner_blank.png");
        CRIMSON_BANNER = new ResourceLocation("thaumcraft", "textures/models/banner_cultist.png");
        BEAM = new ResourceLocation("thaumcraft", "textures/misc/wispy.png");
        LASER = new ResourceLocation("thaumcraft", "textures/misc/beamh.png");
        FRAME = new ResourceLocation("thaumicaugmentation", "textures/misc/frame_1x1_simple.png");
        RIFT = new ResourceLocation("minecraft", "textures/entity/end_portal.png");
        MIRROR = new ResourceLocation("thaumicaugmentation", "textures/environment/mirror_field.png");
        ELDRITCH_CUBE = new ResourceLocation("thaumicaugmentation", "textures/blocks/eldritch_cube.png");
        ELDRITCH_PORTAL = new ResourceLocation("thaumcraft", "textures/misc/eldritch_portal.png");
        TC_HUD = new ResourceLocation("thaumcraft", "textures/gui/hud.png");
        TC_PARTICLES = new ResourceLocation("thaumcraft", "textures/misc/particles.png");
        NODE = new ResourceLocation("thaumcraft", "textures/misc/auranodes.png");
    }
}
