// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.worldgen;

import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.apiculture.tiles.TileHive;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.core.EnumTemperature;
import forestry.api.core.EnumHumidity;
import net.minecraft.world.biome.Biome;
import forestry.api.apiculture.hives.IHiveRegistry;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import forestry.api.apiculture.hives.IHiveGen;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import java.util.List;
import forestry.api.apiculture.hives.IHiveDescription;

public class HiveDescriptionSwarmer implements IHiveDescription
{
    private final List<ItemStack> bees;
    
    public HiveDescriptionSwarmer(final ItemStack... bees) {
        this.bees = Arrays.asList(bees);
    }
    
    @Override
    public IHiveGen getHiveGen() {
        return new HiveGenGround(new Block[] { Blocks.field_150346_d, (Block)Blocks.field_150349_c });
    }
    
    @Override
    public IBlockState getBlockState() {
        return ModuleApiculture.getBlocks().beehives.getStateForType(IHiveRegistry.HiveType.SWARM);
    }
    
    @Override
    public boolean isGoodBiome(final Biome biome) {
        return true;
    }
    
    @Override
    public boolean isGoodHumidity(final EnumHumidity humidity) {
        return true;
    }
    
    @Override
    public boolean isGoodTemperature(final EnumTemperature temperature) {
        return true;
    }
    
    @Override
    public float getGenChance() {
        return 128.0f;
    }
    
    @Override
    public void postGen(final World world, final Random rand, final BlockPos pos) {
        TileUtil.actOnTile((IBlockAccess)world, pos, TileHive.class, tile -> tile.setContained(this.bees));
    }
}
