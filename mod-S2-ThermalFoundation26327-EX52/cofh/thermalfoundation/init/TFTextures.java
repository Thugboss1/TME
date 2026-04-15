// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.init;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.texture.TextureMap;

public class TFTextures
{
    private static TextureMap textureMap;
    
    private TFTextures() {
    }
    
    public static void registerTextures(final TextureMap map) {
        TFTextures.textureMap = map;
        registerFluidTextures(TFFluids.fluidSteam);
        registerFluidTextures(TFFluids.fluidCreosote);
        registerFluidTextures(TFFluids.fluidCoal);
        registerFluidTextures(TFFluids.fluidCrudeOil);
        registerFluidTextures(TFFluids.fluidRefinedOil);
        registerFluidTextures(TFFluids.fluidFuel);
        registerFluidTextures(TFFluids.fluidSap);
        registerFluidTextures(TFFluids.fluidSyrup);
        registerFluidTextures(TFFluids.fluidResin);
        registerFluidTextures(TFFluids.fluidTreeOil);
        registerFluidTextures(TFFluids.fluidSeedOil);
        registerFluidTextures(TFFluids.fluidBiocrude);
        registerFluidTextures(TFFluids.fluidBiofuel);
        registerFluidTextures(TFFluids.fluidMushroomStew);
        registerFluidTextures(TFFluids.fluidExperience);
        registerFluidTextures(TFFluids.fluidPotion);
        registerFluidTextures(TFFluids.fluidRedstone);
        registerFluidTextures(TFFluids.fluidGlowstone);
        registerFluidTextures(TFFluids.fluidEnder);
        registerFluidTextures(TFFluids.fluidPyrotheum);
        registerFluidTextures(TFFluids.fluidCryotheum);
        registerFluidTextures(TFFluids.fluidAerotheum);
        registerFluidTextures(TFFluids.fluidPetrotheum);
        registerFluidTextures(TFFluids.fluidMana);
    }
    
    private static void registerFluidTextures(final Fluid fluid) {
        registerFluidTextures(fluid.getName());
    }
    
    private static void registerFluidTextures(final String fluidName) {
        TFTextures.textureMap.func_174942_a(new ResourceLocation("thermalfoundation", "blocks/fluid/" + fluidName + "_still"));
        TFTextures.textureMap.func_174942_a(new ResourceLocation("thermalfoundation", "blocks/fluid/" + fluidName + "_flow"));
    }
}
