// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import net.minecraft.world.biome.Biome;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.Block;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.generation.BOPGeneratorBase;

public class GeneratorLakes extends BOPGeneratorBase
{
    protected IBlockState liquid;
    protected IBlockState frozenLiquid;
    protected IBlockState grassBorderWith;
    protected IBlockPosQuery grassReplace;
    protected IBlockState lineWith;
    protected GeneratorUtils.ScatterYMethod scatterYMethod;
    
    public GeneratorLakes(final float amountPerChunk, final IBlockState liquid, final IBlockState frozenLiquid, final IBlockState grassBorderWith, final IBlockPosQuery grassReplace, final IBlockState lineWith, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk);
        this.liquid = liquid;
        this.frozenLiquid = frozenLiquid;
        this.grassBorderWith = grassBorderWith;
        this.grassReplace = grassReplace;
        this.lineWith = lineWith;
        this.scatterYMethod = scatterYMethod;
    }
    
    @Override
    public BlockPos getScatterY(final World world, final Random random, final int x, final int z) {
        return this.scatterYMethod.getBlockPos(world, random, x, z);
    }
    
    public boolean[] getCavityShape(final Random rand) {
        final boolean[] cavityShape = new boolean[2048];
        for (int numPasses = rand.nextInt(4) + 4, pass = 0; pass < numPasses; ++pass) {
            final double scaleX = rand.nextDouble() * 6.0 + 3.0;
            final double scaleY = rand.nextDouble() * 4.0 + 2.0;
            final double scaleZ = rand.nextDouble() * 6.0 + 3.0;
            final double pointX = rand.nextDouble() * (16.0 - scaleX - 2.0) + 1.0 + scaleX / 2.0;
            final double pointY = rand.nextDouble() * (8.0 - scaleY - 4.0) + 2.0 + scaleY / 2.0;
            final double pointZ = rand.nextDouble() * (16.0 - scaleZ - 2.0) + 1.0 + scaleZ / 2.0;
            for (int x = 1; x < 15; ++x) {
                for (int z = 1; z < 15; ++z) {
                    for (int y = 1; y < 7; ++y) {
                        final double dx = (x - pointX) / (scaleX / 2.0);
                        final double dy = (y - pointY) / (scaleY / 2.0);
                        final double dz = (z - pointZ) / (scaleZ / 2.0);
                        final double r = dx * dx + dy * dy + dz * dz;
                        if (r < 1.0) {
                            cavityShape[(x * 16 + z) * 8 + y] = true;
                        }
                    }
                }
            }
        }
        return cavityShape;
    }
    
    public boolean isCavityEdge(final int x, final int y, final int z, final boolean[] cavityShape) {
        return !cavityShape[(x * 16 + z) * 8 + y] && ((x < 15 && cavityShape[((x + 1) * 16 + z) * 8 + y]) || (x > 0 && cavityShape[((x - 1) * 16 + z) * 8 + y]) || (z < 15 && cavityShape[(x * 16 + z + 1) * 8 + y]) || (z > 0 && cavityShape[(x * 16 + (z - 1)) * 8 + y]) || (y < 7 && cavityShape[(x * 16 + z) * 8 + y + 1]) || (y > 0 && cavityShape[(x * 16 + z) * 8 + (y - 1)]));
    }
    
    public boolean isCavityViable(final World world, final BlockPos startPos, final boolean[] cavityShape) {
        for (int x = 0; x < 16; ++x) {
            for (int z = 0; z < 16; ++z) {
                for (int y = 0; y < 8; ++y) {
                    if (this.isCavityEdge(x, y, z, cavityShape)) {
                        final Material material = world.func_180495_p(startPos.func_177982_a(x, y, z)).func_185904_a();
                        if (y >= 4 && material.func_76224_d()) {
                            return false;
                        }
                        if (y < 4 && !material.func_76220_a() && world.func_180495_p(startPos.func_177982_a(x, y, z)).func_177230_c() != this.liquid) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
    
    public boolean func_180709_b(final World world, final Random rand, BlockPos pos) {
        for (pos = pos.func_177982_a(-8, 0, -8); pos.func_177956_o() > 5 && world.func_175623_d(pos); pos = pos.func_177977_b()) {}
        if (pos.func_177956_o() <= 4) {
            return false;
        }
        pos = pos.func_177979_c(4);
        final boolean[] cavityShape = this.getCavityShape(rand);
        if (!this.isCavityViable(world, pos, cavityShape)) {
            return false;
        }
        for (int x = 0; x < 16; ++x) {
            for (int z = 0; z < 16; ++z) {
                for (int y = 0; y < 8; ++y) {
                    if (cavityShape[(x * 16 + z) * 8 + y]) {
                        world.func_180501_a(pos.func_177982_a(x, y, z), (y >= 4) ? Blocks.field_150350_a.func_176223_P() : this.liquid, 2);
                    }
                }
            }
        }
        if (this.grassBorderWith != null) {
            for (int x = 0; x < 16; ++x) {
                for (int z = 0; z < 16; ++z) {
                    for (int y = 4; y < 8; ++y) {
                        if (cavityShape[(x * 16 + z) * 8 + y]) {
                            final BlockPos blockBelow = pos.func_177982_a(x, y - 1, z);
                            if (this.grassReplace.matches(world, blockBelow) && world.func_175642_b(EnumSkyBlock.SKY, pos.func_177982_a(x, y, z)) > 0) {
                                world.func_180501_a(blockBelow, this.grassBorderWith, 2);
                            }
                        }
                    }
                }
            }
        }
        if (this.lineWith != null) {
            for (int x = 0; x < 16; ++x) {
                for (int z = 0; z < 16; ++z) {
                    for (int y = 0; y < 8; ++y) {
                        if (this.isCavityEdge(x, y, z, cavityShape) && (y < 4 || rand.nextInt(2) != 0) && world.func_180495_p(pos.func_177982_a(x, y, z)).func_185904_a().func_76220_a()) {
                            world.func_180501_a(pos.func_177982_a(x, y, z), this.lineWith, 2);
                        }
                    }
                }
            }
        }
        if (this.frozenLiquid != null) {
            final int y = 4;
            for (int x = 0; x < 16; ++x) {
                for (int z = 0; z < 16; ++z) {
                    if (world.func_175675_v(pos.func_177982_a(x, y, z))) {
                        world.func_180501_a(pos.func_177982_a(x, y, z), this.frozenLiquid, 2);
                    }
                }
            }
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.liquid = conf.getBlockState("liquid", this.liquid);
        this.lineWith = conf.getBlockState("lineWith", this.lineWith);
        this.grassBorderWith = conf.getBlockState("grassBorderWith", this.grassBorderWith);
        this.frozenLiquid = conf.getBlockState("frozenLiquid", this.frozenLiquid);
        this.grassReplace = conf.getBlockPosQuery("grassReplace", this.grassReplace);
        this.scatterYMethod = conf.getEnum("scatterYMethod", this.scatterYMethod, GeneratorUtils.ScatterYMethod.class);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorLakes> implements IGenerator.IGeneratorBuilder<GeneratorLakes>
    {
        protected IBlockState liquid;
        protected IBlockState frozenLiquid;
        protected IBlockState grassBorderWith;
        protected IBlockPosQuery grassReplace;
        protected IBlockState lineWith;
        protected GeneratorUtils.ScatterYMethod scatterYMethod;
        
        public Builder liquid(final IBlockState a) {
            this.liquid = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder liquid(final Block a) {
            this.liquid = a.func_176223_P();
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder frozenLiquid(final IBlockState a) {
            this.frozenLiquid = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder frozenLiquid(final Block a) {
            this.frozenLiquid = a.func_176223_P();
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder grassBorderWith(final IBlockState a) {
            this.grassBorderWith = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder grassBorderWith(final Block a) {
            this.grassBorderWith = a.func_176223_P();
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder grassReplace(final IBlockPosQuery a) {
            this.grassReplace = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder grassReplace(final String a) throws BlockQuery.BlockQueryParseException {
            this.grassReplace = BlockQuery.parseQueryString(a);
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder grassReplace(final Block a) {
            this.grassReplace = new BlockQuery.BlockQueryBlock(new Block[] { a });
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder grassReplace(final IBlockState a) {
            this.grassReplace = new BlockQuery.BlockQueryState(new IBlockState[] { a });
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder lineWith(final IBlockState a) {
            this.lineWith = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder lineWith(final Block a) {
            this.lineWith = a.func_176223_P();
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder scatterYMethod(final GeneratorUtils.ScatterYMethod a) {
            this.scatterYMethod = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder waterLakeForBiome(final Biome a) {
            this.liquid = Blocks.field_150355_j.func_176223_P();
            this.frozenLiquid = Blocks.field_150432_aD.func_176223_P();
            this.grassBorderWith = a.field_76752_A;
            this.grassReplace = new BlockQuery.BlockQueryBlock(new Block[] { a.field_76753_B.func_177230_c() });
            this.lineWith = null;
            return this;
        }
        
        public Builder lavaLake() {
            this.liquid = Blocks.field_150353_l.func_176223_P();
            this.frozenLiquid = null;
            this.grassBorderWith = null;
            this.grassReplace = null;
            this.lineWith = Blocks.field_150348_b.func_176223_P();
            return this;
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.liquid = Blocks.field_150355_j.func_176223_P();
            this.frozenLiquid = Blocks.field_150432_aD.func_176223_P();
            this.grassBorderWith = Blocks.field_150349_c.func_176223_P();
            this.grassReplace = new BlockQuery.BlockQueryBlock(new Block[] { Blocks.field_150346_d });
            this.lineWith = null;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        @Override
        public GeneratorLakes create() {
            return new GeneratorLakes(this.amountPerChunk, this.liquid, this.frozenLiquid, this.grassBorderWith, this.grassReplace, this.lineWith, this.scatterYMethod);
        }
    }
}
