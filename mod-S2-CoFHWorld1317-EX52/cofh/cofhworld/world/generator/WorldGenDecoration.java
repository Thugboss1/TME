// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.generator;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import cofh.cofhworld.data.numbers.random.SkellamRandomProvider;
import cofh.cofhworld.data.numbers.ConstantProvider;
import cofh.cofhworld.data.numbers.INumberProvider;
import cofh.cofhworld.util.random.WeightedBlock;
import java.util.List;

public class WorldGenDecoration extends WorldGen
{
    private final List<WeightedBlock> cluster;
    private final WeightedBlock[] genBlock;
    private final WeightedBlock[] onBlock;
    private final INumberProvider clusterSize;
    private boolean seeSky;
    private boolean checkStay;
    private INumberProvider stackHeight;
    private INumberProvider xVar;
    private INumberProvider yVar;
    private INumberProvider zVar;
    
    public WorldGenDecoration(final List<WeightedBlock> blocks, final int count, final List<WeightedBlock> material, final List<WeightedBlock> on) {
        this(blocks, new ConstantProvider(count), material, on);
    }
    
    public WorldGenDecoration(final List<WeightedBlock> blocks, final INumberProvider count, final List<WeightedBlock> material, final List<WeightedBlock> on) {
        this.seeSky = true;
        this.checkStay = true;
        this.cluster = blocks;
        this.clusterSize = count;
        this.genBlock = (WeightedBlock[])((material == null) ? null : ((WeightedBlock[])material.toArray(new WeightedBlock[material.size()])));
        this.onBlock = (WeightedBlock[])((on == null) ? null : ((WeightedBlock[])on.toArray(new WeightedBlock[on.size()])));
        this.setStackHeight(1);
        this.setXVar(new SkellamRandomProvider(8));
        this.setYVar(new SkellamRandomProvider(4));
        this.setZVar(new SkellamRandomProvider(8));
    }
    
    @Override
    public boolean func_180709_b(final World world, final Random rand, final BlockPos start) {
        final int xStart = start.func_177958_n();
        final int yStart = start.func_177956_o();
        final int zStart = start.func_177952_p();
        final INumberProvider.DataHolder data = new INumberProvider.DataHolder(start);
        final int clusterSize = this.clusterSize.intValue(world, rand, data);
        boolean r = false;
        int l = clusterSize;
        while (l-- > 0) {
            final int x = xStart + this.xVar.intValue(world, rand, data.setPosition((Vec3i)start));
            final int z = zStart + this.zVar.intValue(world, rand, data.setPosition((Vec3i)start.func_177982_a(x - xStart, 0, 0)));
            int y = yStart + this.yVar.intValue(world, rand, data.setPosition((Vec3i)start.func_177982_a(x - xStart, 0, z - zStart)));
            BlockPos pos = new BlockPos(x, y, z);
            if (!world.func_175667_e(pos)) {
                ++l;
            }
            else {
                if ((this.seeSky && !world.func_175678_i(pos)) || !WorldGen.canGenerateInBlock(world, x, y - 1, z, this.onBlock) || !WorldGen.canGenerateInBlock(world, x, y, z, this.genBlock)) {
                    continue;
                }
                final WeightedBlock block = WorldGen.selectBlock(rand, this.cluster);
                int stack = this.stackHeight.intValue(world, rand, data.setPosition((Vec3i)pos));
                while (!this.checkStay || block.block.func_176196_c(world, pos)) {
                    r |= WorldGen.setBlock(world, pos, block);
                    ++y;
                    pos = pos.func_177982_a(0, 1, 0);
                    if (!WorldGen.canGenerateInBlock(world, x, y, z, this.genBlock)) {
                        break;
                    }
                    if (--stack <= 0) {
                        break;
                    }
                }
            }
        }
        return r;
    }
    
    public WorldGenDecoration setSeeSky(final boolean seeSky) {
        this.seeSky = seeSky;
        return this;
    }
    
    public WorldGenDecoration setCheckStay(final boolean checkStay) {
        this.checkStay = checkStay;
        return this;
    }
    
    public WorldGenDecoration setStackHeight(final int stackHeight) {
        return this.setStackHeight(new ConstantProvider(stackHeight));
    }
    
    public WorldGenDecoration setStackHeight(final INumberProvider stackHeight) {
        this.stackHeight = stackHeight;
        return this;
    }
    
    public WorldGenDecoration setXVar(final int xVar) {
        return this.setXVar(new ConstantProvider(xVar));
    }
    
    public WorldGenDecoration setXVar(final INumberProvider xVar) {
        this.xVar = xVar;
        return this;
    }
    
    public WorldGenDecoration setYVar(final int yVar) {
        return this.setYVar(new ConstantProvider(yVar));
    }
    
    public WorldGenDecoration setYVar(final INumberProvider yVar) {
        this.yVar = yVar;
        return this;
    }
    
    public WorldGenDecoration setZVar(final int zVar) {
        return this.setZVar(new ConstantProvider(zVar));
    }
    
    public WorldGenDecoration setZVar(final INumberProvider zVar) {
        this.zVar = zVar;
        return this;
    }
}
