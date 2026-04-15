// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import java.util.Map;
import java.util.Collections;
import com.google.common.collect.MapMaker;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraft.entity.Entity;
import java.util.Set;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileSolegnolia extends SubTileFunctional
{
    private static final double RANGE = 5.0;
    private static final double RANGE_MINI = 1.0;
    private static final Set<SubTileSolegnolia> existingFlowers;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!SubTileSolegnolia.existingFlowers.contains(this)) {
            SubTileSolegnolia.existingFlowers.add(this);
        }
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    public static boolean hasSolegnoliaAround(final Entity e) {
        return SubTileSolegnolia.existingFlowers.stream().filter(f -> f.redstoneSignal == 0).filter(f -> f.supertile.func_145831_w() == e.field_70170_p).filter(f -> f.supertile.func_145831_w().func_175625_s(f.supertile.func_174877_v()) == f.supertile).filter(f -> f.supertile.func_145835_a(e.field_70165_t, e.field_70163_u, e.field_70161_v) <= f.getRange() * f.getRange()).findAny().isPresent();
    }
    
    @Override
    public int getMaxMana() {
        return 1;
    }
    
    @Override
    public int getColor() {
        return 13212749;
    }
    
    public double getRange() {
        return 5.0;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Circle(this.toBlockPos(), this.getRange());
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.solegnolia;
    }
    
    static {
        existingFlowers = Collections.newSetFromMap((Map<SubTileSolegnolia, Boolean>)new MapMaker().concurrencyLevel(2).weakKeys().makeMap());
    }
    
    public static class Mini extends SubTileSolegnolia
    {
        @Override
        public double getRange() {
            return 1.0;
        }
    }
}
