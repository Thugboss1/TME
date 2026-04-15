// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.alleles;

import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.IFlowerProvider;
import forestry.apiculture.flowers.FlowerProvider;
import forestry.api.genetics.EnumTolerance;
import net.minecraft.util.math.Vec3i;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Collection;
import java.util.Iterator;
import forestry.api.genetics.IAlleleBoolean;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IChromosomeType;
import forestry.modules.ModuleHelper;
import java.util.HashMap;
import forestry.api.genetics.IAllele;
import java.util.Map;
import javax.annotation.Nullable;

public class AlleleHelper implements IAlleleHelper
{
    private static final String modId = "forestry";
    @Nullable
    private static AlleleHelper instance;
    private final Map<Class, Map<?, ? extends IAllele>> alleleMaps;
    
    public AlleleHelper() {
        this.alleleMaps = new HashMap<Class, Map<?, ? extends IAllele>>();
    }
    
    public static AlleleHelper getInstance() {
        if (AlleleHelper.instance == null) {
            (AlleleHelper.instance = new AlleleHelper()).init();
        }
        return AlleleHelper.instance;
    }
    
    private void init() {
        if (ModuleHelper.isEnabled("apiculture")) {
            this.createAlleles(EnumAllele.Fertility.class, EnumBeeChromosome.FERTILITY);
            this.createAlleles(EnumAllele.Flowering.class, EnumBeeChromosome.FLOWERING);
            this.createAlleles(EnumAllele.Territory.class, EnumBeeChromosome.TERRITORY);
        }
        if (ModuleHelper.anyEnabled("apiculture", "lepidopterology")) {
            this.createAlleles(EnumAllele.Speed.class, EnumBeeChromosome.SPEED, EnumButterflyChromosome.SPEED);
            this.createAlleles(EnumAllele.Lifespan.class, EnumBeeChromosome.LIFESPAN, EnumButterflyChromosome.LIFESPAN);
            this.createAlleles(EnumAllele.Tolerance.class, EnumBeeChromosome.TEMPERATURE_TOLERANCE, EnumBeeChromosome.HUMIDITY_TOLERANCE, EnumButterflyChromosome.TEMPERATURE_TOLERANCE, EnumButterflyChromosome.HUMIDITY_TOLERANCE);
            this.createAlleles(EnumAllele.Flowers.class, EnumBeeChromosome.FLOWER_PROVIDER, EnumButterflyChromosome.FLOWER_PROVIDER);
        }
        if (ModuleHelper.isEnabled("arboriculture")) {
            this.createAlleles(EnumAllele.Height.class, EnumTreeChromosome.HEIGHT);
            this.createAlleles(EnumAllele.Saplings.class, EnumTreeChromosome.FERTILITY);
            this.createAlleles(EnumAllele.Yield.class, EnumTreeChromosome.YIELD);
            this.createAlleles(EnumAllele.Fireproof.class, EnumTreeChromosome.FIREPROOF);
            this.createAlleles(EnumAllele.Maturation.class, EnumTreeChromosome.MATURATION);
            this.createAlleles(EnumAllele.Sappiness.class, EnumTreeChromosome.SAPPINESS);
        }
        if (ModuleHelper.isEnabled("lepidopterology")) {
            this.createAlleles(EnumAllele.Size.class, EnumButterflyChromosome.SIZE);
        }
        final Map<Integer, IAlleleInteger> integers = new HashMap<Integer, IAlleleInteger>();
        for (int i = 1; i <= 10; ++i) {
            final IAlleleInteger alleleInteger = new AlleleInteger("forestry", "i", i + "d", i, true);
            AlleleManager.alleleRegistry.registerAllele(alleleInteger, EnumTreeChromosome.GIRTH, EnumButterflyChromosome.METABOLISM, EnumButterflyChromosome.FERTILITY);
            integers.put(i, alleleInteger);
        }
        this.alleleMaps.put(Integer.class, integers);
        final Map<Boolean, IAlleleBoolean> booleans = new HashMap<Boolean, IAlleleBoolean>();
        booleans.put(true, new AlleleBoolean("forestry", "bool", true, false));
        booleans.put(false, new AlleleBoolean("forestry", "bool", false, false));
        for (final IAlleleBoolean alleleBoolean : booleans.values()) {
            AlleleManager.alleleRegistry.registerAllele(alleleBoolean, EnumBeeChromosome.NEVER_SLEEPS, EnumBeeChromosome.TOLERATES_RAIN, EnumBeeChromosome.CAVE_DWELLING, EnumButterflyChromosome.NOCTURNAL, EnumButterflyChromosome.TOLERANT_FLYER, EnumButterflyChromosome.FIRE_RESIST);
        }
        this.alleleMaps.put(Boolean.class, booleans);
    }
    
    private IAllele get(final Object value) {
        final Class<?> valueClass = value.getClass();
        final Map<?, ? extends IAllele> map = this.alleleMaps.get(valueClass);
        if (map == null) {
            throw new IllegalArgumentException("There is no IAllele type for: " + valueClass + ' ' + value);
        }
        final IAllele allele = (IAllele)map.get(value);
        if (allele == null) {
            throw new IllegalArgumentException("There is no IAllele for: " + valueClass + ' ' + value);
        }
        return allele;
    }
    
    @Override
    public <T extends Enum<T> & IChromosomeType> void set(final IAllele[] alleles, final T chromosomeType, final IAllele allele) {
        if (!chromosomeType.getAlleleClass().isInstance(allele)) {
            throw new IllegalArgumentException("Allele is the wrong type. Expected: " + chromosomeType + " Got: " + allele);
        }
        final Collection<IChromosomeType> validTypes = AlleleManager.alleleRegistry.getChromosomeTypes(allele);
        if (validTypes.size() > 0 && !validTypes.contains(chromosomeType)) {
            throw new IllegalArgumentException("Allele can't applied to this Chromosome type. Expected: " + validTypes + " Got: " + chromosomeType);
        }
        alleles[chromosomeType.ordinal()] = allele;
    }
    
    @Override
    public <T extends Enum<T> & IChromosomeType> void set(final IAllele[] alleles, final T chromosomeType, final IAlleleValue value) {
        this.set(alleles, chromosomeType, this.get(value));
    }
    
    @Override
    public <T extends Enum<T> & IChromosomeType> void set(final IAllele[] alleles, final T chromosomeType, final boolean value) {
        this.set(alleles, chromosomeType, this.get(value));
    }
    
    @Override
    public <T extends Enum<T> & IChromosomeType> void set(final IAllele[] alleles, final T chromosomeType, final int value) {
        this.set(alleles, chromosomeType, this.get(value));
    }
    
    private <K extends Enum<K> & IAlleleValue<V>, V> void createAlleles(final Class<K> enumClass, final IChromosomeType... types) {
        final String category = enumClass.getSimpleName().toLowerCase(Locale.ENGLISH);
        final EnumMap<K, IAllele> map = new EnumMap<K, IAllele>(enumClass);
        for (final K enumValue : enumClass.getEnumConstants()) {
            final IAllele allele = createAllele(category, enumValue, types);
            map.put(enumValue, allele);
        }
        this.alleleMaps.put(enumClass, map);
    }
    
    private static <K extends IAlleleValue<V>, V> IAllele createAllele(final String category, final K enumValue, final IChromosomeType... types) {
        final V value = enumValue.getValue();
        final boolean isDominant = enumValue.isDominant();
        final String name = enumValue.toString().toLowerCase(Locale.ENGLISH);
        final Class<?> valueClass = value.getClass();
        if (Float.class.isAssignableFrom(valueClass)) {
            return AlleleManager.alleleFactory.createFloat("forestry", category, name, (float)value, isDominant, types);
        }
        if (Integer.class.isAssignableFrom(valueClass)) {
            return AlleleManager.alleleFactory.createInteger("forestry", category, name, (int)value, isDominant, types);
        }
        if (Vec3i.class.isAssignableFrom(valueClass)) {
            final Vec3i area = (Vec3i)value;
            return AlleleManager.alleleFactory.createArea("forestry", category, name, area, isDominant, types);
        }
        if (Boolean.class.isAssignableFrom(valueClass)) {
            return AlleleManager.alleleFactory.createBoolean("forestry", category, (boolean)value, isDominant, types);
        }
        if (EnumTolerance.class.isAssignableFrom(valueClass)) {
            final IAlleleTolerance alleleTolerance = new AlleleTolerance("forestry", category, name, (EnumTolerance)value, isDominant);
            AlleleManager.alleleRegistry.registerAllele(alleleTolerance, types);
            return alleleTolerance;
        }
        if (FlowerProvider.class.isAssignableFrom(valueClass)) {
            return AlleleManager.alleleFactory.createFlowers("forestry", category, name, (IFlowerProvider)value, isDominant, types);
        }
        throw new RuntimeException("could not create allele for category: " + category + " and value " + valueClass);
    }
}
