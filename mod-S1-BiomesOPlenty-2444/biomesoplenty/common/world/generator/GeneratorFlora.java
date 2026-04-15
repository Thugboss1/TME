// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.block.BlockBOPLeaves;
import biomesoplenty.api.enums.BOPTrees;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockPlanks;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockFlower;
import biomesoplenty.common.block.BlockBOPLilypad;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.block.BlockBOPMushroom;
import biomesoplenty.common.block.BlockBOPFlower;
import biomesoplenty.api.enums.BOPFlowers;
import biomesoplenty.common.block.BlockBOPPlant;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import biomesoplenty.common.block.BlockBOPDecoration;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorFlora extends GeneratorReplacing
{
    protected int generationAttempts;
    
    public GeneratorFlora(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final int generationAttempts) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.generationAttempts = generationAttempts;
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        final Block block = this.with.func_177230_c();
        for (int i = 0; i < this.generationAttempts; ++i) {
            final BlockPos genPos = pos.func_177982_a(random.nextInt(8) - random.nextInt(8), random.nextInt(4) - random.nextInt(4), random.nextInt(8) - random.nextInt(8));
            if (this.placeOn.matches(world, genPos.func_177977_b()) && this.replace.matches(world, genPos) && genPos.func_177956_o() < 255) {
                boolean canStay;
                if (block instanceof BlockBOPDecoration) {
                    canStay = ((BlockBOPDecoration)block).canBlockStay(world, genPos, this.with);
                }
                else if (block instanceof BlockBush) {
                    canStay = block.func_176196_c(world, genPos);
                }
                else {
                    canStay = block.func_176196_c(world, genPos);
                }
                if (canStay) {
                    world.func_180501_a(genPos, this.with, 2);
                }
            }
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.with = conf.getBlockState("with", this.with);
        this.generationAttempts = conf.getInt("generationAttempts", this.generationAttempts);
        this.scatterYMethod = conf.getEnum("scatterYMethod", this.scatterYMethod, GeneratorUtils.ScatterYMethod.class);
    }
    
    protected abstract static class InnerBuilder<T extends GeneratorReplacing.InnerBuilder<T, G>, G extends GeneratorFlora> extends GeneratorReplacing.InnerBuilder<T, G>
    {
        protected int generationAttempts;
        
        public T with(final BOPPlants a) {
            this.with = BlockBOPPlant.paging.getVariantState(a);
            return this.self();
        }
        
        public T with(final BOPFlowers a) {
            this.with = BlockBOPFlower.paging.getVariantState(a);
            return this.self();
        }
        
        public T with(final BlockBOPMushroom.MushroomType a) {
            this.with = BOPBlocks.mushroom.func_176223_P().func_177226_a((IProperty)BlockBOPMushroom.VARIANT, (Comparable)a);
            return this.self();
        }
        
        public T with(final BlockBOPLilypad.LilypadType a) {
            this.with = BOPBlocks.waterlily.func_176223_P().func_177226_a((IProperty)BlockBOPLilypad.VARIANT, (Comparable)a);
            return this.self();
        }
        
        public T with(final BlockFlower.EnumFlowerType a) {
            final BlockFlower flowerBlock = a.func_176964_a().func_180346_a();
            this.with = flowerBlock.func_176223_P().func_177226_a(flowerBlock.func_176494_l(), (Comparable)a);
            return this.self();
        }
        
        public T with(final BlockTallGrass.EnumType a) {
            this.with = Blocks.field_150329_H.func_176223_P().func_177226_a((IProperty)BlockTallGrass.field_176497_a, (Comparable)a);
            return this.self();
        }
        
        public T withNonDecayingLeaf(final BlockPlanks.EnumType a) {
            IBlockState leafState;
            if (a.func_176839_a() < 4) {
                leafState = Blocks.field_150362_t.func_176223_P().func_177226_a((IProperty)BlockOldLeaf.field_176239_P, (Comparable)a);
            }
            else {
                leafState = Blocks.field_150361_u.func_176223_P().func_177226_a((IProperty)BlockNewLeaf.field_176240_P, (Comparable)a);
            }
            this.with = leafState.func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockLeaves.field_176237_a, (Comparable)false);
            return this.self();
        }
        
        public T withNonDecayingLeaf(final BOPTrees a) {
            this.with = BlockBOPLeaves.paging.getVariantState(a).func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockLeaves.field_176237_a, (Comparable)false);
            return this.self();
        }
        
        public T generationAttempts(final int a) {
            this.generationAttempts = a;
            return this.self();
        }
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorFlora> implements IGenerator.IGeneratorBuilder<GeneratorFlora>
    {
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQueries.anything;
            this.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151579_a });
            this.with = Blocks.field_150328_O.func_176223_P();
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
            this.generationAttempts = 32;
        }
        
        @Override
        public GeneratorFlora create() {
            return new GeneratorFlora(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.generationAttempts);
        }
    }
}
