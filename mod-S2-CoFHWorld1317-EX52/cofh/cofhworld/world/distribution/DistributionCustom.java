// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.distribution;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;
import cofh.cofhworld.data.numbers.INumberProvider;
import net.minecraft.world.gen.feature.WorldGenerator;

public class DistributionCustom extends Distribution
{
    private final WorldGenerator worldGen;
    private final INumberProvider count;
    private INumberProvider xPos;
    private INumberProvider zPos;
    private INumberProvider yPos;
    
    public DistributionCustom(final String name, final WorldGenerator worldGen, final INumberProvider count, final boolean regen, final INumberProvider xPos, final INumberProvider yPos, final INumberProvider zPos) {
        super(name, regen);
        this.worldGen = worldGen;
        this.count = count;
        this.xPos = xPos;
        this.zPos = zPos;
        this.yPos = yPos;
    }
    
    @Override
    public boolean generateFeature(final Random random, final int blockX, final int blockZ, final World world) {
        final BlockPos pos = new BlockPos(blockX, 64, blockZ);
        final INumberProvider.DataHolder data = new INumberProvider.DataHolder(pos);
        this.worldGen.func_175904_e();
        final int e = this.count.intValue(world, random, data);
        boolean r = false;
        for (int i = 0; i < e; ++i) {
            int x = this.xPos.intValue(world, random, data.setPosition((Vec3i)pos));
            int z = this.zPos.intValue(world, random, data.setPosition((Vec3i)pos.func_177982_a(x, 0, 0)));
            final int y = this.yPos.intValue(world, random, data.setPosition((Vec3i)pos.func_177982_a(x, 0, z)));
            x += blockX;
            z += blockZ;
            if (this.canGenerateInBiome(world, x, z, random)) {
                r |= this.worldGen.func_180709_b(world, random, new BlockPos(x, y, z));
            }
        }
        return r;
    }
}
