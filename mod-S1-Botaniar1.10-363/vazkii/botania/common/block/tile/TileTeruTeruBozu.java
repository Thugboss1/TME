// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.world.World;
import net.minecraft.util.ITickable;

public class TileTeruTeruBozu extends TileMod implements ITickable
{
    public boolean wasRaining;
    
    public TileTeruTeruBozu() {
        this.wasRaining = false;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final boolean isRaining = this.field_145850_b.func_72896_J();
        if (isRaining && this.field_145850_b.field_73012_v.nextInt(9600) == 0) {
            this.field_145850_b.func_72912_H().func_76084_b(false);
            resetRainTime(this.field_145850_b);
        }
        if (this.wasRaining != isRaining) {
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
        }
        this.wasRaining = isRaining;
    }
    
    public static void resetRainTime(final World w) {
        w.func_72912_H().func_76080_g(w.field_73012_v.nextInt(w.func_72912_H().func_76059_o() ? 12000 : 168000) + 12000);
    }
}
