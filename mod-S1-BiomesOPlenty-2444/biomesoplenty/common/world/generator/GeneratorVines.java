// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.init.Blocks;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import java.util.List;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockVine;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.Lists;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorVines extends GeneratorReplacing
{
    protected int minHeight;
    protected int maxHeight;
    protected int generationAttempts;
    
    public GeneratorVines(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final int minHeight, final int maxHeight, final int generationAttempts) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.generationAttempts = generationAttempts;
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        boolean ret = true;
        for (int i = 0; i < this.generationAttempts; ++i) {
            final BlockPos genPos = pos.func_177982_a(rand.nextInt(4) - rand.nextInt(4), rand.nextInt(3) - rand.nextInt(3), rand.nextInt(4) - rand.nextInt(4));
            if (this.replace.matches(world, genPos)) {
                if (this.placeOn.matches(world, genPos.func_177984_a())) {
                    IBlockState vineState = this.with;
                    final List<EnumFacing> validDirections = Lists.newArrayList();
                    for (final EnumFacing facing : EnumFacing.values()) {
                        if (facing != EnumFacing.UP) {
                            if (facing != EnumFacing.DOWN) {
                                if (this.placeOn.matches(world, genPos.func_177972_a(facing))) {
                                    validDirections.add(facing);
                                }
                            }
                        }
                    }
                    if (!validDirections.isEmpty()) {
                        if (this.with.func_177230_c() instanceof BlockVine) {
                            final EnumFacing direction = validDirections.get(rand.nextInt(validDirections.size()));
                            vineState = this.with.func_177226_a((IProperty)BlockVine.func_176267_a(direction), (Comparable)true);
                        }
                        for (int targetHeight = GeneratorUtils.nextIntBetween(rand, this.minHeight, this.maxHeight), height = 0; height <= targetHeight; ++height) {
                            final BlockPos offsetPos = genPos.func_177979_c(height);
                            if (!this.replace.matches(world, offsetPos) || !vineState.func_177230_c().func_176196_c(world, offsetPos)) {
                                ret = false;
                                break;
                            }
                            world.func_175656_a(offsetPos, vineState);
                        }
                    }
                }
            }
        }
        return ret;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.with = conf.getBlockState("with", this.with);
        this.minHeight = conf.getInt("minHeight", this.minHeight);
        this.maxHeight = conf.getInt("maxHeight", this.maxHeight);
        this.generationAttempts = conf.getInt("generationAttempts", this.generationAttempts);
        this.placeOn = conf.getBlockPosQuery("placeOn", this.placeOn);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorVines> implements IGenerator.IGeneratorBuilder<GeneratorVines>
    {
        protected int minHeight;
        protected int maxHeight;
        protected int generationAttempts;
        
        public Builder minHeight(final int a) {
            this.minHeight = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxHeight(final int a) {
            this.maxHeight = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder generationAttempts(final int a) {
            this.generationAttempts = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151578_c, Material.field_151577_b });
            this.replace = BlockQueries.air;
            this.with = Blocks.field_150395_bd.func_176223_P();
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.NETHER_ROOF;
            this.minHeight = 2;
            this.maxHeight = 4;
            this.generationAttempts = 12;
        }
        
        @Override
        public GeneratorVines create() {
            return new GeneratorVines(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.minHeight, this.maxHeight, this.generationAttempts);
        }
    }
}
