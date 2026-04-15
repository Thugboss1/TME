// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.init.Blocks;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorProfileTree extends GeneratorTreeBase
{
    protected TreeProfile profile;
    
    public GeneratorProfileTree(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final TreeProfile profile, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk, placeOn, replace, log, leaves, vine, hanging, trunkFruit, altLeaves, minHeight, maxHeight, scatterYMethod);
        this.profile = profile;
    }
    
    public boolean func_180709_b(final World world, final Random random, BlockPos pos) {
        while ((pos.func_177956_o() > 1 && world.func_175623_d(pos)) || world.func_180495_p(pos).func_177230_c().isLeaves(world.func_180495_p(pos), (IBlockAccess)world, pos)) {
            pos = pos.func_177977_b();
        }
        if (!this.placeOn.matches(world, pos)) {
            return false;
        }
        final int height = GeneratorUtils.nextIntBetween(random, this.minHeight, this.maxHeight);
        if (height < 4) {
            return false;
        }
        final int baseHeight = height / (2 + random.nextInt(3));
        final int leavesHeight = height - baseHeight;
        pos = pos.func_177984_a();
        if (!this.checkSpace(world, pos, baseHeight, height)) {
            return false;
        }
        for (int i = 0; i < baseHeight; ++i) {
            this.setLog(world, pos);
            pos = pos.func_177984_a();
        }
        for (int i = 0; i < leavesHeight; ++i) {
            final int radius = this.profile.radius(i, leavesHeight);
            this.generateLeafLayer(world, pos, radius);
            if (leavesHeight - i > 2) {
                this.setLog(world, pos);
            }
            pos = pos.func_177984_a();
        }
        return true;
    }
    
    public boolean checkSpace(final World world, final BlockPos pos, final int baseHeight, final int height) {
        for (int y = 0; y <= height; ++y) {
            for (int radius = (y > baseHeight) ? 1 : 0, x = -radius; x <= radius; ++x) {
                for (int z = -radius; z <= radius; ++z) {
                    final BlockPos pos2 = pos.func_177982_a(x, y, z);
                    if (pos2.func_177956_o() >= 255 || !this.replace.matches(world, pos2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public void generateLeafLayer(final World world, final BlockPos pos, final int radius) {
        for (int x = -radius; x <= radius; ++x) {
            for (int z = -radius; z <= radius; ++z) {
                if (x * x + z * z <= radius * radius) {
                    this.setLeaves(world, pos.func_177982_a(x, 0, z));
                }
            }
        }
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.minHeight = conf.getInt("minHeight", this.minHeight);
        this.maxHeight = conf.getInt("minHeight", this.maxHeight);
        this.placeOn = conf.getBlockPosQuery("placeOn", this.placeOn);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.log = conf.getBlockState("logState", this.log);
        this.leaves = conf.getBlockState("leavesState", this.leaves);
        this.profile = conf.getEnum("profile", this.profile, TreeProfile.class);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorProfileTree> implements IGenerator.IGeneratorBuilder<GeneratorProfileTree>
    {
        protected TreeProfile profile;
        
        public Builder profile(final TreeProfile a) {
            this.profile = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.minHeight = 6;
            this.maxHeight = 12;
            this.placeOn = BlockQueries.fertile;
            this.replace = BlockQueries.airOrLeaves;
            this.log = Blocks.field_150364_r.func_176223_P();
            this.leaves = Blocks.field_150362_t.func_176223_P();
            this.vine = null;
            this.hanging = null;
            this.trunkFruit = null;
            this.altLeaves = null;
            this.profile = TreeProfile.POPLAR;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        @Override
        public GeneratorProfileTree create() {
            return new GeneratorProfileTree(this.amountPerChunk, this.placeOn, this.replace, this.log, this.leaves, this.vine, this.hanging, this.trunkFruit, this.altLeaves, this.minHeight, this.maxHeight, this.profile, this.scatterYMethod);
        }
    }
    
    public enum TreeProfile
    {
        POPLAR;
        
        public int radius(final int height, final int maxHeight) {
            switch (this) {
                default: {
                    final float x = height / (float)maxHeight;
                    final float maxRadius = 1.0f + maxHeight * 0.1f;
                    final float r = maxRadius * 0.6667f * x * (1.0f / (x * x + 0.08173f) - 0.9244f);
                    return (int)(r + 0.5f);
                }
            }
        }
    }
}
