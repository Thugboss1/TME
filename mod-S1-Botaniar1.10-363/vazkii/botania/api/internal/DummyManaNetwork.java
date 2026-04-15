// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.internal;

import com.google.common.collect.ImmutableSet;
import vazkii.botania.api.mana.TileSignature;
import java.util.Set;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public class DummyManaNetwork implements IManaNetwork
{
    public static final DummyManaNetwork instance;
    
    @Override
    public void clear() {
    }
    
    @Override
    public TileEntity getClosestPool(final BlockPos pos, final World world, final int limit) {
        return null;
    }
    
    @Override
    public TileEntity getClosestCollector(final BlockPos pos, final World world, final int limit) {
        return null;
    }
    
    @Override
    public Set<TileSignature> getAllCollectorsInWorld(final World world) {
        return (Set<TileSignature>)ImmutableSet.of();
    }
    
    @Override
    public Set<TileSignature> getAllPoolsInWorld(final World world) {
        return (Set<TileSignature>)ImmutableSet.of();
    }
    
    static {
        instance = new DummyManaNetwork();
    }
}
