// 
// Decompiled by Procyon v0.6.0
// 

package bl4ckscor3.mod.particleculling.mixin;

import org.spongepowered.asm.mixin.Unique;
import net.minecraft.client.particle.Particle;
import org.spongepowered.asm.mixin.Mixin;
import bl4ckscor3.mod.particleculling.CullCheck;

@Mixin({ Particle.class })
public class MixinParticle implements CullCheck
{
    @Unique
    private boolean culled;
    
    @Override
    public void setCulled(final boolean culled) {
        this.culled = culled;
    }
    
    @Override
    public boolean isCulled() {
        return this.culled;
    }
}
