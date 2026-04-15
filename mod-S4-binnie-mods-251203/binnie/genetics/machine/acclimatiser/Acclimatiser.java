// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.acclimatiser;

import java.util.HashMap;
import java.util.ArrayList;
import forestry.api.genetics.EnumTolerance;
import binnie.core.genetics.Tolerance;
import net.minecraftforge.fluids.FluidRegistry;
import binnie.core.liquid.FluidContainerType;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.api.apiculture.EnumBeeChromosome;
import binnie.core.BinnieCore;
import binnie.core.util.ItemStackUtil;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.base.Preconditions;
import forestry.api.genetics.IChromosomeType;
import javax.annotation.Nullable;
import java.util.Iterator;
import forestry.api.genetics.ISpeciesRoot;
import java.util.Objects;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import java.util.Map;
import binnie.genetics.api.acclimatiser.IToleranceType;
import java.util.List;

public class Acclimatiser
{
    public static final int[] SLOT_RESERVE;
    public static final int SLOT_TARGET = 4;
    public static final int[] SLOT_ACCLIMATISER;
    public static final int[] SLOT_DRONE;
    private static final List<ToleranceSystem> toleranceSystems;
    private static final List<IToleranceType> toleranceTypes;
    private static final Map<ItemStack, Float> temperatureItems;
    private static final Map<ItemStack, Float> humidityItems;
    private static final Map<Integer, Float> temperatureDicts;
    private static final Map<Integer, Float> humidityDicts;
    
    @Nullable
    private static ToleranceSystem getToleranceSystem(final ItemStack stack, final ItemStack acclim) {
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(stack);
        if (root != null) {
            for (final ToleranceSystem system : Acclimatiser.toleranceSystems) {
                if (Objects.equals(root.getUID(), system.getSpeciesRootUid()) && system.getType().hasEffect(acclim)) {
                    return system;
                }
            }
        }
        return null;
    }
    
    public static void addTolerance(final IChromosomeType chromosome, final IToleranceType type) {
        Preconditions.checkNotNull((Object)chromosome, (Object)"chromosome must not be null");
        Preconditions.checkNotNull((Object)type, (Object)"type must not be null");
        Acclimatiser.toleranceSystems.add(new ToleranceSystem(chromosome, type));
        Acclimatiser.toleranceTypes.add(type);
    }
    
    public static List<IToleranceType> getToleranceTypes() {
        return Acclimatiser.toleranceTypes;
    }
    
    public static float getTemperatureEffect(final ItemStack item) {
        for (final int oreDict : Acclimatiser.temperatureDicts.keySet()) {
            for (final int id : OreDictionary.getOreIDs(item)) {
                if (id == oreDict) {
                    return Acclimatiser.temperatureDicts.get(oreDict);
                }
            }
        }
        for (final ItemStack stack : Acclimatiser.temperatureItems.keySet()) {
            if (ItemStackUtil.isItemEqual(stack, item, false, true)) {
                return Acclimatiser.temperatureItems.get(stack);
            }
        }
        return 0.0f;
    }
    
    public static float getHumidityEffect(final ItemStack item) {
        for (final int oreDict : Acclimatiser.humidityDicts.keySet()) {
            for (final int id : OreDictionary.getOreIDs(item)) {
                if (id == oreDict) {
                    return Acclimatiser.humidityDicts.get(oreDict);
                }
            }
        }
        for (final ItemStack stack : Acclimatiser.humidityItems.keySet()) {
            if (ItemStackUtil.isItemEqual(stack, item, false, true)) {
                return Acclimatiser.humidityItems.get(stack);
            }
        }
        return 0.0f;
    }
    
    public static void addTemperatureItem(final ItemStack itemstack, final float amount) {
        if (itemstack.func_190926_b()) {
            return;
        }
        Acclimatiser.temperatureItems.put(itemstack, amount);
    }
    
    public static void addHumidityItem(final ItemStack itemstack, final float amount) {
        if (itemstack.func_190926_b()) {
            return;
        }
        Acclimatiser.humidityItems.put(itemstack, amount);
    }
    
    public static void addTemperatureDict(final String oreDict, final float amount) {
        if (oreDict.isEmpty()) {
            return;
        }
        Acclimatiser.temperatureDicts.put(OreDictionary.getOreID(oreDict), amount);
    }
    
    public static void addHumidityDict(final String oreDict, final float amount) {
        if (oreDict.isEmpty()) {
            return;
        }
        Acclimatiser.humidityDicts.put(OreDictionary.getOreID(oreDict), amount);
    }
    
    public static void setupRecipes() {
        if (BinnieCore.isApicultureActive()) {
            addTolerance((IChromosomeType)EnumBeeChromosome.HUMIDITY_TOLERANCE, ToleranceType.Humidity);
            addTolerance((IChromosomeType)EnumBeeChromosome.TEMPERATURE_TOLERANCE, ToleranceType.Temperature);
        }
        if (BinnieCore.isLepidopteryActive()) {
            addTolerance((IChromosomeType)EnumButterflyChromosome.HUMIDITY_TOLERANCE, ToleranceType.Humidity);
            addTolerance((IChromosomeType)EnumButterflyChromosome.TEMPERATURE_TOLERANCE, ToleranceType.Temperature);
        }
        addTemperatureItem(new ItemStack(Items.field_151065_br), 0.5f);
        addTemperatureItem(new ItemStack(Items.field_151072_bj), 0.75f);
        addTemperatureItem(new ItemStack(Items.field_151129_at), 0.75f);
        addTemperatureItem(new ItemStack(Items.field_151126_ay), -0.15f);
        addTemperatureItem(new ItemStack(Blocks.field_150432_aD), -0.75f);
        addHumidityItem(new ItemStack(Items.field_151131_as), 0.75f);
        addHumidityDict("sand", -0.15f);
        addTemperatureItem(FluidContainerType.CAN.getFilled(FluidRegistry.LAVA), 0.75f);
        addTemperatureItem(FluidContainerType.REFRACTORY.getFilled(FluidRegistry.LAVA), 0.75f);
        addHumidityItem(FluidContainerType.CAN.getFilled(FluidRegistry.WATER), 0.75f);
        addHumidityItem(FluidContainerType.REFRACTORY.getFilled(FluidRegistry.WATER), 0.75f);
        addHumidityItem(FluidContainerType.CAPSULE.getFilled(FluidRegistry.WATER), 0.75f);
    }
    
    public static boolean canAcclimatise(final ItemStack stack, final List<ItemStack> acclimatisers) {
        if (stack.func_190926_b() || acclimatisers.isEmpty()) {
            return true;
        }
        for (final ItemStack acclim : acclimatisers) {
            if (canAcclimatise(stack, acclim)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean canAcclimatise(final ItemStack stack, final ItemStack acclim) {
        final ToleranceSystem system = getToleranceSystem(stack, acclim);
        return system != null && system.canAlter(stack, acclim);
    }
    
    public static ItemStack acclimatise(final ItemStack stack, final ItemStack acc) {
        final ToleranceSystem system = getToleranceSystem(stack, acc);
        if (system == null) {
            return stack;
        }
        return system.alter(stack, acc);
    }
    
    public static Tolerance alterTolerance(final Tolerance tol, final float effect) {
        final int[] bounds = tol.getBounds();
        int[] range;
        if (effect < 0.0f) {
            range = new int[] { bounds[0] - 1, bounds[1] };
        }
        else {
            range = new int[] { bounds[0], bounds[1] + 1 };
        }
        if (range[0] < -5) {
            range[0] = -5;
        }
        if (range[1] > 5) {
            range[1] = 5;
        }
        final EnumTolerance[] up = { EnumTolerance.NONE, EnumTolerance.UP_1, EnumTolerance.UP_2, EnumTolerance.UP_3, EnumTolerance.UP_4, EnumTolerance.UP_5 };
        final EnumTolerance[] down = { EnumTolerance.NONE, EnumTolerance.DOWN_1, EnumTolerance.DOWN_2, EnumTolerance.DOWN_3, EnumTolerance.DOWN_4, EnumTolerance.DOWN_5 };
        final EnumTolerance[] both = { EnumTolerance.NONE, EnumTolerance.BOTH_1, EnumTolerance.BOTH_2, EnumTolerance.BOTH_3, EnumTolerance.BOTH_4, EnumTolerance.BOTH_5 };
        if (range[0] == 0) {
            return Tolerance.get(up[range[1]]);
        }
        if (range[1] == 0) {
            return Tolerance.get(down[-range[0]]);
        }
        final int avg = (int)((-range[0] + range[1]) / 2.0f + 0.6f);
        return Tolerance.get(both[avg]);
    }
    
    static {
        SLOT_RESERVE = new int[] { 0, 1, 2, 3 };
        SLOT_ACCLIMATISER = new int[] { 5, 6, 7 };
        SLOT_DRONE = new int[] { 8, 9, 10, 11 };
        toleranceSystems = new ArrayList<ToleranceSystem>();
        toleranceTypes = new ArrayList<IToleranceType>();
        temperatureItems = new HashMap<ItemStack, Float>();
        humidityItems = new HashMap<ItemStack, Float>();
        temperatureDicts = new HashMap<Integer, Float>();
        humidityDicts = new HashMap<Integer, Float>();
    }
}
