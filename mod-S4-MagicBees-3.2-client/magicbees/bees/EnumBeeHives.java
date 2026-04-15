// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.bees;

import magicbees.elec332.corerepack.compat.forestry.IIndividualTemplate;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.core.EnumTemperature;
import forestry.api.genetics.EnumTolerance;
import forestry.api.genetics.AlleleManager;
import forestry.api.core.EnumHumidity;
import java.util.Iterator;
import java.util.Set;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.world.biome.Biome;
import magicbees.init.BlockRegister;
import net.minecraft.block.state.IBlockState;
import forestry.api.apiculture.hives.IHiveGen;
import net.minecraft.init.Items;
import forestry.api.apiculture.BeeManager;
import magicbees.elec332.corerepack.compat.forestry.ForestryAlleles;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IAllele;
import magicbees.item.types.EnumCombType;
import magicbees.init.ItemRegister;
import forestry.api.apiculture.IBeeGenome;
import magicbees.elec332.corerepack.compat.forestry.IIndividualDefinition;
import magicbees.elec332.corerepack.compat.forestry.bee.HiveDrop;
import javax.annotation.Nonnull;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.google.common.collect.Lists;
import com.google.common.base.Preconditions;
import forestry.api.apiculture.IHiveDrop;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.hives.IHiveDescription;
import java.util.List;
import magicbees.elec332.corerepack.compat.forestry.bee.IHiveEnum;

public enum EnumBeeHives implements IHiveEnum
{
    CURIOUS(EnumBeeSpecies.MYSTICAL, 12, false, new EnumHiveGen[] { EnumHiveGen.CURIOUS }) {
        @Override
        public void registerDrops() {
            this.addDefaultDrops(15);
        }
    }, 
    UNUSUAL(EnumBeeSpecies.UNUSUAL, 12, false, new EnumHiveGen[] { EnumHiveGen.UNUSUAL }) {
        @Override
        public void registerDrops() {
            this.addDefaultDrops(15);
        }
    }, 
    RESONANT(EnumBeeSpecies.SORCEROUS, 12, false, new EnumHiveGen[] { EnumHiveGen.RESONANT }) {
        @Override
        public void registerDrops() {
            this.addDefaultDrops(20);
        }
    }, 
    DEEP(EnumBeeSpecies.ATTUNED, 4, true, new EnumHiveGen[] { EnumHiveGen.DEEP }) {
        @Override
        public void registerDrops() {
            this.addDefaultDrops(20);
        }
    }, 
    INFERNAL(EnumBeeSpecies.INFERNAL, 15, true, new EnumHiveGen[] { EnumHiveGen.INFERNAL, EnumHiveGen.INFERNAL_OVERWORLD }) {
        @Override
        public void registerDrops() {
            final ItemStack[] combs = { ItemRegister.combItem.getStackFromType(EnumCombType.MOLTEN), new ItemStack(Items.field_151114_aO, 6) };
            this.addDrop((IHiveDrop)new HiveDrop(this.getBeeType(), 0.800000011920929, combs).setIgnobleChance(0.5));
            this.addDrop((IHiveDrop)new HiveDrop(BeeManager.beeRoot.templateAsGenome(EnumBeeSpecies.getForestrySpeciesTemplate("Steadfast")), 0.029999999329447746, combs));
        }
    }, 
    OBLIVION(EnumBeeSpecies.OBLIVION, 7, true, new EnumHiveGen[] { EnumHiveGen.OBLIVION, EnumHiveGen.OBLIVION_OVERWORLD }) {
        @Override
        public void registerDrops() {
            final ItemStack[] combs = { ItemRegister.combItem.getStackFromType(EnumCombType.FORGOTTEN), new ItemStack(Items.field_151079_bi) };
            this.addDrop((IHiveDrop)new HiveDrop(this.getBeeType(), 0.800000011920929, combs));
            this.addDrop((IHiveDrop)new HiveDrop(BeeManager.beeRoot.templateAsGenome(EnumBeeSpecies.getForestrySpeciesTemplate("Steadfast")), 0.09000000357627869, combs));
        }
    };
    
    private final EnumBeeSpecies bee;
    private final boolean ignoreClimate;
    private final int light;
    private final List<IHiveDescription> genTypes;
    private static ItemStack comb;
    private static IHiveDrop valiantDrop;
    
    private EnumBeeHives(final EnumBeeSpecies beeType, final int light, final boolean ignoreClimate, final EnumHiveGen[] genTypes) {
        this.bee = beeType;
        this.ignoreClimate = ignoreClimate;
        this.light = light;
        this.genTypes = (List)Lists.newArrayList((Object[])Preconditions.checkNotNull((Object)genTypes)).stream().map(x$0 -> new Desc(x$0)).collect(Collectors.toList());
    }
    
    @Nonnull
    @Override
    public IHiveDescription getHiveDescription() {
        return this.genTypes.get(0);
    }
    
    @Override
    public String getBeeUid() {
        return this.bee.getUid();
    }
    
    @Nonnull
    @Override
    public List<IHiveDescription> getHiveDescriptions() {
        return this.genTypes;
    }
    
    @Override
    public String getUid(final IHiveDescription desc) {
        return "magicbees.hive." + ((Desc)desc).gen.name();
    }
    
    @Override
    public int getMeta() {
        return this.ordinal();
    }
    
    @Override
    public boolean showInTab() {
        return true;
    }
    
    @Override
    public int getLight() {
        return this.light;
    }
    
    public abstract void registerDrops();
    
    protected final EnumBeeSpecies getBeeType() {
        return this.bee;
    }
    
    protected void addDefaultDrops(final int rr) {
        this.addDrop((IHiveDrop)new HiveDrop(this.bee, 0.800000011920929, new ItemStack[] { getComb() }).setIgnobleChance(0.699999988079071));
        this.addDrop((IHiveDrop)new HiveDrop(addRainResist(this.bee), rr / 100.0f, new ItemStack[] { getComb() }));
        this.addDrop(getValiantDrop());
    }
    
    private static IHiveDrop getValiantDrop() {
        if (EnumBeeHives.valiantDrop == null) {
            EnumBeeHives.valiantDrop = (IHiveDrop)new HiveDrop(addRainResist(EnumBeeSpecies.getForestrySpeciesTemplate("Valiant")), 0.05, new ItemStack[] { EnumBeeHives.comb });
        }
        return EnumBeeHives.valiantDrop;
    }
    
    private static ItemStack getComb() {
        if (EnumBeeHives.comb == null) {
            EnumBeeHives.comb = ItemRegister.combItem.getStackFromType(EnumCombType.MUNDANE);
        }
        return EnumBeeHives.comb;
    }
    
    private static IBeeGenome addRainResist(final IAllele[] alleles) {
        final IAllele[] ret = alleles.clone();
        ret[EnumBeeChromosome.TOLERATES_RAIN.ordinal()] = (IAllele)ForestryAlleles.TRUE_RECESSIVE;
        return BeeManager.beeRoot.templateAsGenome(ret);
    }
    
    private static IBeeGenome addRainResist(final EnumBeeSpecies species) {
        return addRainResist(species.getAlleles());
    }
    
    private class Desc implements IHiveDescription
    {
        private final EnumHiveGen gen;
        
        private Desc(final EnumHiveGen gen) {
            this.gen = gen;
        }
        
        @Nonnull
        public IHiveGen getHiveGen() {
            return this.gen.hiveGen;
        }
        
        @Nonnull
        public IBlockState getBlockState() {
            return BlockRegister.hiveBlock.getStateFromHive(EnumBeeHives.this);
        }
        
        public boolean isGoodBiome(@Nonnull final Biome biome) {
            final Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(biome);
            for (final BiomeDictionary.Type type : this.gen.biomes) {
                if (types.contains(type)) {
                    return true;
                }
            }
            return false;
        }
        
        public boolean isGoodHumidity(@Nonnull final EnumHumidity humidity) {
            if (EnumBeeHives.this.ignoreClimate) {
                return true;
            }
            final EnumHumidity idealHumidity = EnumBeeHives.this.bee.getSpecies().getHumidity();
            final EnumTolerance humidityTolerance = ((IIndividualTemplate<T, B, IBeeGenome, I, S, R>)EnumBeeHives.this.bee).getGenome().getToleranceHumid();
            return AlleleManager.climateHelper.isWithinLimits(humidity, idealHumidity, humidityTolerance);
        }
        
        public boolean isGoodTemperature(@Nonnull final EnumTemperature temperature) {
            if (EnumBeeHives.this.ignoreClimate) {
                return true;
            }
            final EnumTemperature idealTemperature = EnumBeeHives.this.bee.getSpecies().getTemperature();
            final EnumTolerance temperatureTolerance = ((IIndividualTemplate<T, B, IBeeGenome, I, S, R>)EnumBeeHives.this.bee).getGenome().getToleranceTemp();
            return AlleleManager.climateHelper.isWithinLimits(temperature, idealTemperature, temperatureTolerance);
        }
        
        public float getGenChance() {
            return this.gen.chance;
        }
        
        public void postGen(@Nonnull final World world, @Nonnull final Random random, @Nonnull final BlockPos blockPos) {
            this.gen.postGen(world, random, blockPos);
        }
    }
}
