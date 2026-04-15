// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany;

import net.minecraft.world.IBlockAccess;
import binnie.botany.blocks.BlockPlant;
import binnie.core.util.OreDictionaryUtil;
import binnie.botany.api.genetics.IFlowerGenome;
import binnie.botany.modules.ModuleGardening;
import net.minecraft.world.biome.Biome;
import forestry.api.core.EnumTemperature;
import javax.annotation.Nullable;
import binnie.botany.api.genetics.IFlower;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import java.util.Set;
import java.util.Collections;
import java.util.Collection;
import net.minecraft.block.properties.IProperty;
import binnie.botany.blocks.BlockSoil;
import net.minecraft.block.state.IBlockState;
import binnie.botany.api.gardening.EnumSoilType;
import forestry.api.climate.IClimateState;
import forestry.api.climate.ClimateManager;
import binnie.botany.api.gardening.EnumAcidity;
import net.minecraft.init.Blocks;
import binnie.botany.api.gardening.EnumMoisture;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import binnie.botany.api.gardening.IBlockSoil;
import net.minecraft.block.Block;
import java.util.LinkedHashMap;
import net.minecraft.item.ItemStack;
import binnie.botany.api.gardening.EnumFertiliserType;
import java.util.Map;
import binnie.botany.api.gardening.IGardeningManager;

public class GardeningManager implements IGardeningManager
{
    private final Map<EnumFertiliserType, Map<ItemStack, Integer>> fertilisers;
    
    public GardeningManager() {
        this.fertilisers = new LinkedHashMap<EnumFertiliserType, Map<ItemStack, Integer>>();
        for (final EnumFertiliserType type : EnumFertiliserType.values()) {
            this.fertilisers.put(type, new LinkedHashMap<ItemStack, Integer>());
        }
    }
    
    @Override
    public boolean isSoil(final Block block) {
        return block instanceof IBlockSoil;
    }
    
    @Override
    public boolean isSoil(final Item item) {
        return item instanceof ItemBlock && this.isSoil(((ItemBlock)item).func_179223_d());
    }
    
    @Override
    public boolean isSoil(final ItemStack item) {
        return this.isSoil(item.func_77973_b());
    }
    
    @Override
    public EnumMoisture getNaturalMoisture(final World world, final BlockPos pos) {
        float moisture = this.getBiomeMoisture(world, pos);
        for (int offsetX = -1; offsetX < 2; ++offsetX) {
            for (int offsetY = -1; offsetY < 2; ++offsetY) {
                if (offsetX != 0 || offsetY != 0) {
                    final Block block = world.func_180495_p(pos.func_177982_a(offsetX, 0, offsetY)).func_177230_c();
                    if (block == Blocks.field_150354_m) {
                        moisture -= 1.5;
                    }
                    else if (block == Blocks.field_150355_j) {
                        moisture += 1.5;
                    }
                }
            }
        }
        if (world.func_175727_C(pos.func_177984_a())) {
            moisture += 1.5;
        }
        for (int offsetX = -1; offsetX < 2; ++offsetX) {
            for (int offsetY = -1; offsetY < 2; ++offsetY) {
                if (offsetX != 0 || offsetY != 0) {
                    final Block block = world.func_180495_p(pos.func_177982_a(offsetX, 0, offsetY)).func_177230_c();
                    if (block == Blocks.field_150351_n && moisture > 0.0f) {
                        moisture *= 0.4f;
                    }
                }
            }
        }
        return EnumMoisture.getFromValue(moisture);
    }
    
    @Override
    public EnumAcidity getNaturalPH(final World world, final BlockPos pos) {
        final float acidity = this.getBiomePH(world, pos);
        return EnumAcidity.getFromValue(acidity);
    }
    
    @Override
    public float getBiomeMoisture(final World world, final BlockPos pos) {
        final IClimateState info = ClimateManager.climateRoot.getBiomeState(world, pos);
        final double humidity = info.getHumidity();
        final double temperature = info.getTemperature();
        final double moisture = 3.2 * (humidity - 0.5) - 0.4 * (1.0 + temperature + 0.5 * temperature * temperature) + 1.1 - 1.6 * (temperature - 0.9) * (temperature - 0.9) - 0.002 * (pos.func_177956_o() - 64);
        return (float)((moisture == 0.0) ? moisture : ((moisture < 0.0) ? (-Math.sqrt(moisture * moisture)) : Math.sqrt(moisture * moisture)));
    }
    
    @Override
    public float getBiomePH(final World world, final BlockPos pos) {
        final IClimateState info = ClimateManager.climateRoot.getBiomeState(world, pos);
        final double humidity = info.getHumidity();
        final double temperature = info.getTemperature();
        return (float)(-3.0 * (humidity - 0.5) + 0.5 * (temperature - 0.699999988079071) * (temperature - 0.699999988079071) + 0.02f * (pos.func_177956_o() - 64) - 0.15000000596046448);
    }
    
    @Override
    public IBlockState getSoil(final EnumSoilType soil, final boolean weedKill, final EnumMoisture moisture, final EnumAcidity acidity) {
        final IBlockState blockState = this.getSoilBlock(soil, weedKill).func_176223_P();
        return blockState.func_177226_a((IProperty)BlockSoil.MOISTURE, (Comparable)moisture).func_177226_a((IProperty)BlockSoil.ACIDITY, (Comparable)acidity);
    }
    
    @Override
    public void plantSoil(final World world, final BlockPos pos, final EnumSoilType soil, final EnumMoisture moisture, final EnumAcidity acidity) {
        final IBlockState blockState = this.getSoil(soil, false, moisture, acidity);
        world.func_180501_a(pos, blockState, 2);
    }
    
    @Override
    public Map<EnumFertiliserType, Map<ItemStack, Integer>> getFertilisers() {
        return this.fertilisers;
    }
    
    @Override
    public Collection<ItemStack> getFertilisers(final EnumFertiliserType type) {
        final Set<ItemStack> items = this.fertilisers.get(type).keySet();
        return (Collection<ItemStack>)Collections.unmodifiableSet((Set<?>)items);
    }
    
    @Override
    public boolean isFertiliser(final EnumFertiliserType type, final ItemStack stack) {
        final Collection<ItemStack> fertilisers = this.getFertilisers(type);
        for (final ItemStack fertiliser : fertilisers) {
            if (!fertiliser.func_190926_b() && fertiliser.func_77969_a(stack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void registerFertiliser(final EnumFertiliserType type, final ItemStack stack, final int strength) {
        this.fertilisers.get(type).put(stack, strength);
    }
    
    @Override
    public int getFertiliserStrength(final ItemStack stack) {
        for (final EnumFertiliserType type : EnumFertiliserType.values()) {
            for (final Map.Entry<ItemStack, Integer> entry : this.fertilisers.get(type).entrySet()) {
                if (entry.getKey().func_77969_a(stack)) {
                    return entry.getValue();
                }
            }
        }
        return 1;
    }
    
    @Override
    public boolean onFertiliseSoil(final ItemStack heldItem, final IBlockSoil soil, final World world, final BlockPos pos, final EntityPlayer player) {
        final int fertiliserStrength = this.getFertiliserStrength(heldItem);
        if (this.isFertiliser(EnumFertiliserType.NUTRIENT, heldItem) && soil.getType(world, pos) != EnumSoilType.FLOWERBED) {
            final EnumSoilType type = soil.getType(world, pos);
            final int next = Math.min(type.ordinal() + fertiliserStrength, 2);
            if (soil.fertilise(world, pos, EnumSoilType.values()[next])) {
                if (!player.field_71075_bZ.field_75098_d) {
                    heldItem.func_190918_g(1);
                }
                return true;
            }
        }
        if (this.isFertiliser(EnumFertiliserType.ACID, heldItem) && soil.getPH(world, pos) != EnumAcidity.ACID) {
            final EnumAcidity pH = soil.getPH(world, pos);
            final int next = Math.max(pH.ordinal() - fertiliserStrength, 0);
            if (soil.setPH(world, pos, EnumAcidity.values()[next])) {
                if (!player.field_71075_bZ.field_75098_d) {
                    heldItem.func_190918_g(1);
                }
                return true;
            }
        }
        if (this.isFertiliser(EnumFertiliserType.ALKALINE, heldItem) && soil.getPH(world, pos) != EnumAcidity.ALKALINE) {
            final EnumAcidity pH = soil.getPH(world, pos);
            final int next = Math.min(pH.ordinal() + fertiliserStrength, 2);
            if (soil.setPH(world, pos, EnumAcidity.values()[next])) {
                if (!player.field_71075_bZ.field_75098_d) {
                    heldItem.func_190918_g(1);
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean canTolerate(@Nullable final IFlower flower, final World world, final BlockPos pos) {
        if (flower == null) {
            return false;
        }
        final IBlockState soil = world.func_180495_p(pos.func_177977_b());
        final Biome biome = world.func_180494_b(pos);
        final EnumAcidity acidity = (EnumAcidity)soil.func_177229_b((IProperty)BlockSoil.ACIDITY);
        final EnumMoisture moisture = (EnumMoisture)soil.func_177229_b((IProperty)BlockSoil.MOISTURE);
        final EnumTemperature temperature = EnumTemperature.getFromValue(biome.func_185353_n());
        return this.canTolerate(flower, acidity, moisture, temperature);
    }
    
    @Override
    public EnumSoilType getSoilType(final World world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        if (blockState.func_177230_c() instanceof IBlockSoil) {
            final IBlockSoil soil = (IBlockSoil)blockState.func_177230_c();
            return soil.getType(world, pos);
        }
        return EnumSoilType.SOIL;
    }
    
    @Override
    public Block getSoilBlock(final EnumSoilType type) {
        return this.getSoilBlock(type, false);
    }
    
    @Override
    public Block getSoilBlock(final EnumSoilType type, final boolean weedKill) {
        switch (type) {
            case FLOWERBED: {
                return weedKill ? ModuleGardening.flowerbedNoWeed : ModuleGardening.flowerbed;
            }
            case LOAM: {
                return weedKill ? ModuleGardening.loamNoWeed : ModuleGardening.loam;
            }
            default: {
                return weedKill ? ModuleGardening.soilNoWeed : ModuleGardening.soil;
            }
        }
    }
    
    @Override
    public boolean canTolerate(final IFlower flower, final EnumAcidity acidity, final EnumMoisture moisture, final EnumTemperature temperature) {
        final IFlowerGenome genome = flower.getGenome();
        return genome.canTolerate(acidity) && genome.canTolerate(moisture) && genome.canTolerate(temperature);
    }
    
    @Override
    public boolean isWeedkiller(final ItemStack heldItem) {
        return OreDictionaryUtil.hasOreName(heldItem, "weedkiller");
    }
    
    @Override
    public boolean addWeedKiller(final World world, final BlockPos pos) {
        final IBlockState oldState = world.func_180495_p(pos);
        if (!(oldState.func_177230_c() instanceof IBlockSoil)) {
            return false;
        }
        final EnumSoilType type = this.getSoilType(world, pos);
        final IBlockState newState = this.getSoil(type, true, (EnumMoisture)oldState.func_177229_b((IProperty)BlockSoil.MOISTURE), (EnumAcidity)oldState.func_177229_b((IProperty)BlockSoil.ACIDITY));
        final boolean done = world.func_180501_a(pos, newState, 2);
        if (done && BlockPlant.isWeed((IBlockAccess)world, pos.func_177984_a())) {
            world.func_175698_g(pos.func_177984_a());
        }
        return done;
    }
}
