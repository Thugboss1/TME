// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.tileentity.TileEntity;
import biomesoplenty.core.BiomesOPlenty;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPHive;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorHive extends GeneratorReplacing
{
    protected int halfHeight;
    protected int maxRadius;
    protected int layerSize;
    protected int bottomExtra;
    protected float emptyChance;
    
    public GeneratorHive(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final int halfHeight, final int maxRadius, final int layerSize, final int bottomExtra, final float emptyChance) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.halfHeight = halfHeight;
        this.maxRadius = maxRadius;
        this.layerSize = layerSize;
        this.bottomExtra = bottomExtra;
        this.emptyChance = emptyChance;
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos position) {
        if (!this.canPlaceHere(world, position)) {
            return false;
        }
        final boolean empty = rand.nextFloat() <= this.emptyChance;
        for (int yOffset = this.halfHeight; yOffset >= -this.halfHeight - this.bottomExtra; --yOffset) {
            for (int radius = this.maxRadius + yOffset / this.layerSize * ((yOffset >= 0) ? -1 : 1), xOffset = -radius; xOffset <= radius; ++xOffset) {
                for (int zOffset = -radius; zOffset <= radius; ++zOffset) {
                    final int x2_z2 = xOffset * xOffset + zOffset * zOffset;
                    final boolean bottomHalf = yOffset <= 0;
                    final boolean outerCap = yOffset == -this.halfHeight - this.bottomExtra || yOffset == this.halfHeight;
                    final boolean innerCap = yOffset == -this.halfHeight - this.bottomExtra + 1 || yOffset == this.halfHeight - 1;
                    final BlockPos realPos = position.func_177982_a(xOffset, yOffset - this.halfHeight, zOffset);
                    if (x2_z2 <= (radius - 1) * (radius - 1) + 1 && (x2_z2 >= (radius - 2) * (radius - 2) || innerCap)) {
                        IBlockState honeyComb = BOPBlocks.hive.func_176223_P().func_177226_a((IProperty)BlockBOPHive.VARIANT, (Comparable)BlockBOPHive.HiveType.EMPTY_HONEYCOMB);
                        final float f = rand.nextFloat();
                        if (!empty && f <= 0.95) {
                            honeyComb = BOPBlocks.hive.func_176223_P().func_177226_a((IProperty)BlockBOPHive.VARIANT, (Comparable)BlockBOPHive.HiveType.HONEYCOMB);
                            if (f <= 0.2 || (f <= 0.65 && bottomHalf)) {
                                honeyComb = BOPBlocks.hive.func_176223_P().func_177226_a((IProperty)BlockBOPHive.VARIANT, (Comparable)BlockBOPHive.HiveType.FILLED_HONEYCOMB);
                            }
                        }
                        else if (empty && f <= 0.2) {
                            honeyComb = Blocks.field_150350_a.func_176223_P();
                        }
                        world.func_180501_a(realPos, honeyComb, 2);
                    }
                    if (!empty && bottomHalf && x2_z2 <= (radius - 2) * (radius - 2) + 1) {
                        final IBlockState fillBlock = (yOffset == 0) ? BOPBlocks.honey_block.func_176223_P() : BOPBlocks.honey.func_176223_P();
                        if (world.func_180495_p(realPos).func_185904_a() == Material.field_151579_a) {
                            world.func_180501_a(realPos, fillBlock, 2);
                        }
                    }
                    if (!empty && yOffset == 0 && xOffset == 0 && zOffset == 0) {
                        world.func_180501_a(realPos, Blocks.field_150474_ac.func_176223_P(), 2);
                        final TileEntity tileentity = world.func_175625_s(realPos);
                        if (tileentity instanceof TileEntityMobSpawner) {
                            final MobSpawnerBaseLogic spawnerLogic = ((TileEntityMobSpawner)tileentity).func_145881_a();
                            final NBTTagCompound spawnerConfig = new NBTTagCompound();
                            spawnerConfig.func_74777_a("MinSpawnDelay", (short)100);
                            spawnerConfig.func_74777_a("MaxSpawnDelay", (short)250);
                            spawnerConfig.func_74777_a("SpawnCount", (short)2);
                            spawnerConfig.func_74777_a("MaxNearbyEntities", (short)10);
                            spawnerConfig.func_74777_a("RequiredPlayerRange", (short)48);
                            spawnerLogic.func_98270_a(spawnerConfig);
                            spawnerLogic.func_190894_a(new ResourceLocation("biomesoplenty", "wasp"));
                        }
                        else {
                            BiomesOPlenty.logger.error("Failed to fetch mob spawner entity at ({}, {}, {})", new Object[] { realPos.func_177958_n(), realPos.func_177956_o(), realPos.func_177952_p() });
                        }
                    }
                    if (x2_z2 <= radius * radius + 1 && (x2_z2 >= (radius - 1) * (radius - 1) || outerCap)) {
                        world.func_180501_a(realPos, BOPBlocks.hive.func_176223_P(), 2);
                    }
                }
            }
        }
        return true;
    }
    
    public boolean canPlaceHere(final World world, final BlockPos pos) {
        if (pos.func_177956_o() <= 1 || pos.func_177956_o() > 255) {
            return false;
        }
        for (int y = this.halfHeight; y >= -this.halfHeight - this.bottomExtra; --y) {
            for (int radius = this.maxRadius + y / this.layerSize * ((y >= 0) ? -1 : 1), x = -radius; x <= radius; ++x) {
                for (int z = -radius; z <= radius; ++z) {
                    if (x == 0 && z == 0 && y == this.halfHeight && !this.placeOn.matches(world, pos.func_177982_a(x, y - this.halfHeight + 1, z))) {
                        return false;
                    }
                    if (!this.replace.matches(world, pos.func_177982_a(x, y - this.halfHeight, z))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.placeOn = conf.getBlockPosQuery("placeUnder", this.placeOn);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.scatterYMethod = conf.getEnum("scatterYMethod", this.scatterYMethod, GeneratorUtils.ScatterYMethod.class);
        this.halfHeight = conf.getInt("halfHeight", this.halfHeight);
        this.maxRadius = conf.getInt("maxRadius", this.maxRadius);
        this.layerSize = conf.getInt("layerSize", this.layerSize);
        this.bottomExtra = conf.getInt("bottomExtra", this.bottomExtra);
        this.emptyChance = conf.getFloat("emptyChance", this.emptyChance);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorHive> implements IGenerator.IGeneratorBuilder<GeneratorHive>
    {
        protected int halfHeight;
        protected int maxRadius;
        protected int layerSize;
        protected int bottomExtra;
        protected float emptyChance;
        
        public Builder halfHeight(final int a) {
            this.halfHeight = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxRadius(final int a) {
            this.maxRadius = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder layerSize(final int a) {
            this.layerSize = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder bottomExtra(final int a) {
            this.bottomExtra = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder emptyChance(final float a) {
            this.emptyChance = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQuery.buildAnd().states(Blocks.field_150424_aL.func_176223_P()).withAirBelow().create();
            this.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151579_a });
            this.with = null;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.NETHER_ROOF;
            this.halfHeight = 7;
            this.maxRadius = 9;
            this.layerSize = 3;
            this.bottomExtra = 4;
            this.emptyChance = 0.25f;
        }
        
        @Override
        public GeneratorHive create() {
            return new GeneratorHive(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.halfHeight, this.maxRadius, this.layerSize, this.bottomExtra, this.emptyChance);
        }
    }
}
