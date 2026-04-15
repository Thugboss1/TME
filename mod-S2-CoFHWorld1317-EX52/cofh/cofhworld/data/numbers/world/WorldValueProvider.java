// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.data.numbers.world;

import java.util.Random;
import net.minecraft.world.World;
import java.util.Locale;
import cofh.cofhworld.data.numbers.INumberProvider;

public class WorldValueProvider implements INumberProvider
{
    protected final WorldValueEnum data;
    
    public WorldValueProvider(final String type) {
        this.data = WorldValueEnum.valueOf(type.toUpperCase(Locale.US));
    }
    
    @Override
    public long longValue(final World world, final Random rand, final DataHolder data) {
        return this.data.getValue(world, rand, data);
    }
}
