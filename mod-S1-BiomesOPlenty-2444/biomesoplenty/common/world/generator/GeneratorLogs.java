// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockOldLog;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockPlanks;
import biomesoplenty.common.block.BlockBOPLog;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.block.BlockLog;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.block.properties.IProperty;

public class GeneratorLogs extends GeneratorReplacing
{
    protected IProperty axisProperty;
    protected int minLength;
    protected int maxLength;
    
    public GeneratorLogs(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final int minLength, final int maxLength) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.axisProperty = GeneratorUtils.getAxisProperty(with);
        this.minLength = minLength;
        this.maxLength = maxLength;
    }
    
    public boolean func_180709_b(final World world, final Random random, BlockPos pos) {
        if (!this.placeOn.matches(world, pos.func_177977_b())) {
            return false;
        }
        final BlockLog.EnumAxis direction = (random.nextInt(2) == 0) ? BlockLog.EnumAxis.X : BlockLog.EnumAxis.Z;
        int length = this.minLength + random.nextInt(this.maxLength - this.minLength);
        final IBlockState state = (this.axisProperty == null) ? this.with : this.with.func_177226_a(this.axisProperty, (Comparable)direction);
        while (length > 0 && this.replace.matches(world, pos) && this.placeOn.matches(world, pos.func_177977_b())) {
            world.func_175656_a(pos, state);
            pos = ((direction == BlockLog.EnumAxis.X) ? pos.func_177974_f() : pos.func_177978_c());
            --length;
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.with = conf.getBlockState("with", this.with);
        this.axisProperty = GeneratorUtils.getAxisProperty(this.with);
        this.minLength = conf.getInt("minLength", this.minLength);
        this.maxLength = conf.getInt("maxLength", this.maxLength);
        this.placeOn = conf.getBlockPosQuery("placeOn", this.placeOn);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorLogs> implements IGenerator.IGeneratorBuilder<GeneratorLogs>
    {
        protected int minLength;
        protected int maxLength;
        
        public Builder with(final BOPWoods a) {
            this.with = BlockBOPLog.paging.getVariantState(a);
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder with(final BlockPlanks.EnumType a) {
            if (a.func_176839_a() < 4) {
                this.with = Blocks.field_150364_r.func_176223_P().func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)a);
            }
            else {
                this.with = Blocks.field_150363_s.func_176223_P().func_177226_a((IProperty)BlockNewLog.field_176300_b, (Comparable)a);
            }
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder minLength(final int a) {
            this.minLength = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxLength(final int a) {
            this.maxLength = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151577_b, Material.field_151578_c });
            this.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151579_a });
            this.with = Blocks.field_150364_r.func_176223_P();
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
            this.minLength = 3;
            this.maxLength = 5;
        }
        
        @Override
        public GeneratorLogs create() {
            return new GeneratorLogs(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.minLength, this.maxLength);
        }
    }
}
