// 
// Decompiled by Procyon v0.6.0
// 

package appeng.worldgen.meteorite;

import net.minecraft.init.Blocks;
import appeng.api.definitions.IBlockDefinition;

public class FalloutSnow extends FalloutCopy
{
    private static final double SNOW_THRESHOLD = 0.7;
    private static final double ICE_THRESHOLD = 0.5;
    private final MeteoriteBlockPutter putter;
    
    public FalloutSnow(final IMeteoriteWorld w, final int x, final int y, final int z, final MeteoriteBlockPutter putter, final IBlockDefinition skyStoneDefinition) {
        super(w, x, y, z, putter, skyStoneDefinition);
        this.putter = putter;
    }
    
    @Override
    public int adjustCrater() {
        return 2;
    }
    
    @Override
    public void getOther(final IMeteoriteWorld w, final int x, final int y, final int z, final double a) {
        if (a > 0.7) {
            this.putter.put(w, x, y, z, Blocks.field_150433_aE);
        }
        else if (a > 0.5) {
            this.putter.put(w, x, y, z, Blocks.field_150432_aD);
        }
    }
}
