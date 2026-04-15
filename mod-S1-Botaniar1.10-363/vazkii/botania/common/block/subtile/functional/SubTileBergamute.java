// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import java.util.Map;
import java.util.Collections;
import java.util.WeakHashMap;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import java.util.Set;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileBergamute extends SubTileFunctional
{
    private static final int RANGE = 4;
    private static final Set<SubTileBergamute> existingFlowers;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K && !SubTileBergamute.existingFlowers.contains(this)) {
            SubTileBergamute.existingFlowers.add(this);
        }
    }
    
    protected static SubTileBergamute getBergamuteNearby(final float x, final float y, final float z) {
        return SubTileBergamute.existingFlowers.stream().filter(f -> f.redstoneSignal == 0).filter(f -> f.supertile.func_145831_w().func_175625_s(f.supertile.func_174877_v()) == f.supertile).filter(f -> f.supertile.func_145835_a((double)x, (double)y, (double)z) <= 16.0).findAny().orElse(null);
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public int getMaxMana() {
        return 1;
    }
    
    @Override
    public int getColor() {
        return 16018540;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Circle(this.toBlockPos(), 4.0);
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.bergamute;
    }
    
    static {
        existingFlowers = Collections.newSetFromMap(new WeakHashMap<SubTileBergamute, Boolean>());
    }
}
