// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.effects;

import net.minecraft.world.World;
import java.util.Random;

public class LightningArcFX extends LightningFX
{
    private static final Random RANDOM_GENERATOR;
    private final double rx;
    private final double ry;
    private final double rz;
    
    public LightningArcFX(final World w, final double x, final double y, final double z, final double ex, final double ey, final double ez, final double r, final double g, final double b) {
        super(w, x, y, z, r, g, b, 6);
        this.rx = ex - x;
        this.ry = ey - y;
        this.rz = ez - z;
        this.regen();
    }
    
    @Override
    protected void regen() {
        final double i = 1.0 / (this.getSteps() - 1);
        final double lastDirectionX = this.rx * i;
        final double lastDirectionY = this.ry * i;
        final double lastDirectionZ = this.rz * i;
        final double len = Math.sqrt(lastDirectionX * lastDirectionX + lastDirectionY * lastDirectionY + lastDirectionZ * lastDirectionZ);
        for (int s = 0; s < this.getSteps(); ++s) {
            final double[][] localSteps = this.getPrecomputedSteps();
            localSteps[s][0] = (lastDirectionX + (LightningArcFX.RANDOM_GENERATOR.nextDouble() - 0.5) * len * 1.2) / 2.0;
            localSteps[s][1] = (lastDirectionY + (LightningArcFX.RANDOM_GENERATOR.nextDouble() - 0.5) * len * 1.2) / 2.0;
            localSteps[s][2] = (lastDirectionZ + (LightningArcFX.RANDOM_GENERATOR.nextDouble() - 0.5) * len * 1.2) / 2.0;
        }
    }
    
    static {
        RANDOM_GENERATOR = new Random();
    }
}
