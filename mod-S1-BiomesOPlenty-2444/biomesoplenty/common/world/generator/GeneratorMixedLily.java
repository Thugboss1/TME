// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPLilypad;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.block.BlockLilyPad;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.generation.BOPGeneratorBase;

public class GeneratorMixedLily extends BOPGeneratorBase
{
    protected static IBlockState[] lilies;
    protected static IBlockPosQuery replace;
    protected int generationAttempts;
    
    public GeneratorMixedLily(final float amountPerChunk, final int generationAttempts) {
        super(amountPerChunk);
        this.generationAttempts = generationAttempts;
        for (final IBlockState lily : GeneratorMixedLily.lilies) {
            if (!(lily.func_177230_c() instanceof BlockLilyPad)) {
                throw new RuntimeException("GeneratorMixedLily liles must all be instances of BlockLilyPad");
            }
        }
    }
    
    @Override
    public BlockPos getScatterY(final World world, final Random random, final int x, final int z) {
        return GeneratorUtils.ScatterYMethod.AT_SURFACE.getBlockPos(world, random, x, z);
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        for (int i = 0; i < this.generationAttempts; ++i) {
            final BlockPos genPos = pos.func_177982_a(random.nextInt(8) - random.nextInt(8), random.nextInt(4) - random.nextInt(4), random.nextInt(8) - random.nextInt(8));
            final IBlockState lily = GeneratorMixedLily.lilies[random.nextInt(GeneratorMixedLily.lilies.length)];
            if (GeneratorMixedLily.replace.matches(world, genPos) && ((BlockLilyPad)lily.func_177230_c()).func_180671_f(world, genPos, lily)) {
                world.func_180501_a(genPos, lily, 2);
            }
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.generationAttempts = conf.getInt("generationAttempts", this.generationAttempts);
    }
    
    static {
        GeneratorMixedLily.lilies = new IBlockState[] { BOPBlocks.waterlily.func_176223_P().func_177226_a((IProperty)BlockBOPLilypad.VARIANT, (Comparable)BlockBOPLilypad.LilypadType.TINY), BOPBlocks.waterlily.func_176223_P().func_177226_a((IProperty)BlockBOPLilypad.VARIANT, (Comparable)BlockBOPLilypad.LilypadType.SMALL), BOPBlocks.waterlily.func_176223_P().func_177226_a((IProperty)BlockBOPLilypad.VARIANT, (Comparable)BlockBOPLilypad.LilypadType.MEDIUM), Blocks.field_150392_bi.func_176223_P() };
        GeneratorMixedLily.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151579_a });
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorMixedLily> implements IGenerator.IGeneratorBuilder<GeneratorMixedLily>
    {
        protected int generationAttempts;
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.generationAttempts = 64;
        }
        
        public Builder generationAttempts(final int a) {
            this.generationAttempts = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        @Override
        public GeneratorMixedLily create() {
            return new GeneratorMixedLily(this.amountPerChunk, this.generationAttempts);
        }
    }
}
