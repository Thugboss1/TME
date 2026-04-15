// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.data.PlaneShape;
import cofh.cofhworld.data.numbers.INumberProvider;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

public class WorldGenSpout extends WorldGen
{
    private final List<WeightedBlock> cluster;
    private final WeightedBlock[] genBlock;
    private final INumberProvider radius;
    private final INumberProvider height;
    private PlaneShape shape;
    
    public WorldGenSpout(final List<WeightedBlock> resource, final List<WeightedBlock> material, final INumberProvider radius, final INumberProvider height) {
        this.shape = PlaneShape.CIRCLE;
        this.cluster = resource;
        this.radius = radius;
        this.height = height;
        this.genBlock = material.toArray(new WeightedBlock[material.size()]);
    }
    
    public WorldGenSpout setShape(final PlaneShape shape) {
        this.shape = shape;
        return this;
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        final int xCenter = pos.func_177958_n();
        final int yCenter = pos.func_177956_o();
        final int zCenter = pos.func_177952_p();
        final INumberProvider.DataHolder data = new INumberProvider.DataHolder(pos);
        final int height = this.height.intValue(world, rand, data);
        boolean r = false;
        for (int y = 0; y < height; ++y) {
            for (int radius = this.radius.intValue(world, rand, data.setPosition((Vec3i)pos.func_177982_a(0, y, 0))), x = -radius; x <= radius; ++x) {
                for (int z = -radius; z <= radius; ++z) {
                    if (this.shape.inArea(x, z, radius)) {
                        r |= WorldGen.generateBlock(world, rand, xCenter + x, yCenter + y, zCenter + z, this.genBlock, this.cluster);
                    }
                }
            }
        }
        return r;
    }
}
