// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.textures;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class ParticleTextures
{
    public static TextureAtlasSprite BlockEnergyParticle;
    public static TextureAtlasSprite BlockMatterCannonParticle;
    
    public static void registerSprite(final TextureStitchEvent.Pre event) {
        ParticleTextures.BlockEnergyParticle = event.getMap().func_174942_a(new ResourceLocation("appliedenergistics2:particles/energy"));
        ParticleTextures.BlockMatterCannonParticle = event.getMap().func_174942_a(new ResourceLocation("appliedenergistics2:particles/matter_cannon"));
    }
}
