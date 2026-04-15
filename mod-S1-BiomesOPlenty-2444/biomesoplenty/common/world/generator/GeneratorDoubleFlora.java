// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockDoublePlant;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import biomesoplenty.common.block.BlockBOPDecoration;
import net.minecraft.block.BlockGrass;
import biomesoplenty.common.block.BlockBOPDoubleDecoration;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPDoublePlant;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.block.state.IBlockState;

public class GeneratorDoubleFlora extends GeneratorReplacing
{
    protected IBlockState withTop;
    protected int generationAttempts;
    
    public GeneratorDoubleFlora(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final IBlockState withTop, final int generationAttempts) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.withTop = withTop;
        this.generationAttempts = generationAttempts;
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        final Block bottomBlock = this.with.func_177230_c();
        for (int i = 0; i < this.generationAttempts; ++i) {
            final BlockPos genPos = pos.func_177982_a(random.nextInt(8) - random.nextInt(8), random.nextInt(4) - random.nextInt(4), random.nextInt(8) - random.nextInt(8));
            if (this.with == BOPBlocks.double_plant.func_176223_P().func_177226_a((IProperty)BlockBOPDoublePlant.VARIANT, (Comparable)BlockBOPDoublePlant.DoublePlantType.SEA_OATS).func_177226_a((IProperty)BlockBOPDoublePlant.HALF, (Comparable)BlockBOPDoubleDecoration.Half.LOWER)) {
                boolean grassCheck = false;
                for (int x = -4; x < 4; ++x) {
                    for (int y = -4; y < 4; ++y) {
                        for (int z = -4; z < 4; ++z) {
                            if (world.func_180495_p(genPos.func_177977_b().func_177982_a(x, y, z)).func_177230_c() instanceof BlockGrass) {
                                grassCheck = true;
                                break;
                            }
                        }
                    }
                }
                if (!grassCheck) {
                    return false;
                }
            }
            if (this.placeOn.matches(world, genPos.func_177977_b()) && this.replace.matches(world, genPos) && this.replace.matches(world, genPos.func_177984_a()) && genPos.func_177956_o() < 254) {
                boolean canStay;
                if (bottomBlock instanceof BlockBOPDecoration) {
                    canStay = ((BlockBOPDecoration)bottomBlock).canBlockStay(world, genPos, this.with);
                }
                else if (bottomBlock instanceof BlockBush) {
                    canStay = bottomBlock.func_176196_c(world, genPos);
                }
                else {
                    canStay = bottomBlock.func_176196_c(world, genPos);
                }
                if (canStay) {
                    world.func_180501_a(genPos, this.with, 2);
                    world.func_180501_a(genPos.func_177984_a(), this.withTop, 2);
                }
            }
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.with = conf.getBlockState("with", this.with);
        this.withTop = conf.getBlockState("withTop", this.withTop);
        this.generationAttempts = conf.getInt("generationAttempts", this.generationAttempts);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorDoubleFlora> implements IGenerator.IGeneratorBuilder<GeneratorDoubleFlora>
    {
        protected int generationAttempts;
        protected IBlockState withTop;
        
        public Builder generationAttempts(final int a) {
            this.generationAttempts = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        @Override
        public Builder with(final IBlockState a) {
            this.with = a;
            this.withTop = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder with(final IBlockState bottom, final IBlockState top) {
            this.with = bottom;
            this.withTop = top;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder with(final BlockBOPDoublePlant.DoublePlantType type) {
            this.with = BOPBlocks.double_plant.func_176223_P().func_177226_a((IProperty)BlockBOPDoublePlant.VARIANT, (Comparable)type).func_177226_a((IProperty)BlockBOPDoublePlant.HALF, (Comparable)BlockBOPDoubleDecoration.Half.LOWER);
            this.withTop = BOPBlocks.double_plant.func_176223_P().func_177226_a((IProperty)BlockBOPDoublePlant.VARIANT, (Comparable)type).func_177226_a((IProperty)BlockBOPDoublePlant.HALF, (Comparable)BlockBOPDoubleDecoration.Half.UPPER);
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder with(final BlockDoublePlant.EnumPlantType type) {
            this.with = Blocks.field_150398_cm.func_176203_a(type.func_176936_a());
            this.withTop = Blocks.field_150398_cm.func_176203_a(8);
            return this;
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQueries.anything;
            this.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151579_a });
            this.with = BOPBlocks.double_plant.func_176223_P().func_177226_a((IProperty)BlockBOPDoublePlant.VARIANT, (Comparable)BlockBOPDoublePlant.DoublePlantType.FLAX).func_177226_a((IProperty)BlockBOPDoublePlant.HALF, (Comparable)BlockBOPDoubleDecoration.Half.LOWER);
            this.withTop = BOPBlocks.double_plant.func_176223_P().func_177226_a((IProperty)BlockBOPDoublePlant.VARIANT, (Comparable)BlockBOPDoublePlant.DoublePlantType.FLAX).func_177226_a((IProperty)BlockBOPDoublePlant.HALF, (Comparable)BlockBOPDoubleDecoration.Half.UPPER);
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
            this.generationAttempts = 32;
        }
        
        @Override
        public GeneratorDoubleFlora create() {
            return new GeneratorDoubleFlora(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.withTop, this.generationAttempts);
        }
    }
}
