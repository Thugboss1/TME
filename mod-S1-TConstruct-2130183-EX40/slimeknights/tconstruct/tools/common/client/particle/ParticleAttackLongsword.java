// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.client.particle;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import slimeknights.tconstruct.library.client.particle.ParticleAttack;

public class ParticleAttackLongsword extends ParticleAttack
{
    private static final ResourceLocation SWEEP_TEXTURE;
    
    public ParticleAttackLongsword(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn, final TextureManager textureManager) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn, textureManager);
    }
    
    @Override
    protected void init() {
        super.init();
        this.field_187135_o = 0.5;
        this.size = 1.8f;
    }
    
    @Override
    protected ResourceLocation getTexture() {
        return ParticleAttackLongsword.SWEEP_TEXTURE;
    }
    
    static {
        SWEEP_TEXTURE = new ResourceLocation("textures/entity/sweep.png");
    }
}
