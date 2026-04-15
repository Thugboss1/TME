// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.worldgen;

import javax.annotation.Nullable;
import forestry.apiculture.HiveConfig;
import forestry.api.core.EnumTemperature;
import forestry.api.core.EnumHumidity;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import java.util.Collection;
import net.minecraft.block.state.IBlockState;
import java.util.ArrayList;
import forestry.api.apiculture.IHiveDrop;
import java.util.List;
import forestry.api.apiculture.hives.IHiveDescription;

public final class Hive
{
    private final IHiveDescription hiveDescription;
    private final List<IHiveDrop> drops;
    
    public Hive(final IHiveDescription hiveDescription) {
        this.drops = new ArrayList<IHiveDrop>();
        this.hiveDescription = hiveDescription;
    }
    
    public IBlockState getHiveBlockState() {
        return this.hiveDescription.getBlockState();
    }
    
    public void addDrops(final List<IHiveDrop> drops) {
        this.drops.addAll(drops);
    }
    
    public List<IHiveDrop> getDrops() {
        return this.drops;
    }
    
    public float genChance() {
        return this.hiveDescription.getGenChance();
    }
    
    public void postGen(final World world, final Random rand, final BlockPos pos) {
        this.hiveDescription.postGen(world, rand, pos);
    }
    
    public boolean isGoodBiome(final Biome biome) {
        return this.hiveDescription.isGoodBiome(biome);
    }
    
    public boolean isGoodHumidity(final EnumHumidity humidity) {
        return this.hiveDescription.isGoodHumidity(humidity);
    }
    
    public boolean isGoodTemperature(final EnumTemperature temperature) {
        return this.hiveDescription.isGoodTemperature(temperature);
    }
    
    public boolean isValidLocation(final World world, final BlockPos pos) {
        return HiveConfig.isDimAllowed(world.field_73011_w.getDimension()) && this.hiveDescription.getHiveGen().isValidLocation(world, pos);
    }
    
    public boolean canReplace(final World world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        return this.hiveDescription.getHiveGen().canReplace(blockState, world, pos);
    }
    
    @Nullable
    public BlockPos getPosForHive(final World world, final int x, final int z) {
        return this.hiveDescription.getHiveGen().getPosForHive(world, x, z);
    }
    
    @Override
    public String toString() {
        return this.hiveDescription + " hive";
    }
}
