// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import cofh.cofhworld.data.numbers.ConstantProvider;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.data.numbers.random.UniformRandomProvider;
import cofh.cofhworld.data.PlaneShape;
import cofh.cofhworld.data.numbers.INumberProvider;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

public class WorldGenMinablePlate extends WorldGen
{
    private final List<WeightedBlock> cluster;
    private final WeightedBlock[] genBlock;
    private final INumberProvider radius;
    private INumberProvider height;
    private PlaneShape shape;
    private boolean slim;
    
    public WorldGenMinablePlate(final List<WeightedBlock> resource, final int clusterSize, final List<WeightedBlock> block) {
        this(resource, new UniformRandomProvider(clusterSize, clusterSize + 2), block);
    }
    
    public WorldGenMinablePlate(final List<WeightedBlock> resource, final INumberProvider clusterSize, final List<WeightedBlock> block) {
        this.shape = PlaneShape.CIRCLE;
        this.cluster = resource;
        this.radius = clusterSize;
        this.genBlock = block.toArray(new WeightedBlock[block.size()]);
        this.setHeight(1).setSlim(false);
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        final int x = pos.func_177958_n();
        int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final INumberProvider.DataHolder data = new INumberProvider.DataHolder(pos);
        ++y;
        final int size = this.radius.intValue(world, rand, data);
        final PlaneShape shape = this.shape;
        final int height = this.height.intValue(world, rand, data);
        boolean r = false;
        for (int posX = x - size; posX <= x + size; ++posX) {
            final int areaX = posX - x;
            for (int posZ = z - size; posZ <= z + size; ++posZ) {
                final int areaZ = posZ - z;
                if (shape.inArea(areaX, areaZ, size)) {
                    int posY = y - height;
                    while (true) {
                        if (this.slim) {
                            if (posY >= y + height) {
                                break;
                            }
                        }
                        else if (posY > y + height) {
                            break;
                        }
                        r |= WorldGen.generateBlock(world, rand, posX, posY, posZ, this.genBlock, this.cluster);
                        ++posY;
                    }
                }
            }
        }
        return r;
    }
    
    public WorldGenMinablePlate setSlim(final boolean slim) {
        this.slim = slim;
        return this;
    }
    
    public WorldGenMinablePlate setShape(final PlaneShape shape) {
        this.shape = shape;
        return this;
    }
    
    public WorldGenMinablePlate setHeight(final int height) {
        this.height = new ConstantProvider(height);
        return this;
    }
    
    public WorldGenMinablePlate setHeight(final INumberProvider height) {
        this.height = height;
        return this;
    }
}
