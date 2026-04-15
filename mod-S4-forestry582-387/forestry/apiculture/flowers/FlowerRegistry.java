// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.flowers;

import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import java.util.Random;
import java.util.Collections;
import java.util.Collection;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.BeeManager;
import java.util.Iterator;
import forestry.api.core.IBlockPosPredicate;
import net.minecraft.world.World;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import forestry.api.apiculture.IBee;
import forestry.api.apiculture.IBeeHousing;
import forestry.core.utils.VectUtil;
import net.minecraft.util.math.Vec3i;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.apiculture.IBeeGenome;
import java.util.Set;
import net.minecraft.init.Blocks;
import com.google.common.base.Preconditions;
import net.minecraft.block.state.IBlockState;
import java.util.HashMap;
import forestry.core.utils.WeightedCollection;
import forestry.api.genetics.IFlowerGrowthRule;
import com.google.common.collect.ArrayListMultimap;
import forestry.core.utils.BlockStateSet;
import java.util.Map;
import net.minecraft.block.Block;
import forestry.api.genetics.IFlowerAcceptableRule;
import com.google.common.collect.HashMultimap;
import forestry.api.genetics.IFlowerGrowthHelper;
import forestry.api.genetics.IFlowerRegistry;

public final class FlowerRegistry implements IFlowerRegistry, IFlowerGrowthHelper
{
    private final HashMultimap<String, IFlowerAcceptableRule> registeredRules;
    private final HashMultimap<String, Block> acceptableBlocks;
    private final Map<String, BlockStateSet> acceptableBlockStates;
    private final HashMultimap<String, Flower> plantableFlowers;
    private final ArrayListMultimap<String, IFlowerGrowthRule> growthRules;
    private final Map<String, WeightedCollection<Flower>> chances;
    
    public FlowerRegistry() {
        this.registeredRules = (HashMultimap<String, IFlowerAcceptableRule>)HashMultimap.create();
        this.acceptableBlocks = (HashMultimap<String, Block>)HashMultimap.create();
        this.acceptableBlockStates = new HashMap<String, BlockStateSet>();
        this.plantableFlowers = (HashMultimap<String, Flower>)HashMultimap.create();
        this.growthRules = (ArrayListMultimap<String, IFlowerGrowthRule>)ArrayListMultimap.create();
        this.chances = new HashMap<String, WeightedCollection<Flower>>();
        this.registerVanillaGrowthRules();
    }
    
    @Override
    public void registerAcceptableFlower(final Block block, final String... flowerTypes) {
        for (final String flowerType : flowerTypes) {
            if (flowerType == null) {
                throw new NullPointerException("Tried to register flower with null type. " + block);
            }
            this.acceptableBlocks.get((Object)flowerType).add(block);
        }
    }
    
    @Override
    public void registerAcceptableFlower(final IBlockState blockState, final String... flowerTypes) {
        for (final String flowerType : flowerTypes) {
            if (flowerType == null) {
                throw new NullPointerException("Tried to register flower with null type. " + blockState);
            }
            this.getAcceptedBlockStates(flowerType).add(blockState);
        }
    }
    
    @Override
    public void registerAcceptableFlowerRule(final IFlowerAcceptableRule acceptableFlower, final String... flowerTypes) {
        for (final String flowerType : flowerTypes) {
            if (flowerType == null) {
                throw new NullPointerException("Tried to register flower with null type. " + acceptableFlower);
            }
            this.registeredRules.put((Object)flowerType, (Object)acceptableFlower);
        }
    }
    
    @Override
    public void registerPlantableFlower(final IBlockState blockState, double weight, final String... flowerTypes) {
        Preconditions.checkNotNull((Object)blockState);
        Preconditions.checkArgument(blockState.func_177230_c() != Blocks.field_150350_a, (Object)"Tried to register AIR as a flower. Bad idea.");
        if (weight <= 0.0) {
            weight = 0.0;
        }
        if (weight >= 1.0) {
            weight = 1.0;
        }
        final Flower newFlower = new Flower(blockState, weight);
        for (final String flowerType : flowerTypes) {
            Preconditions.checkNotNull((Object)flowerType, (Object)("Tried to register flower with null type. " + blockState));
            final Set<Flower> flowers = this.plantableFlowers.get((Object)flowerType);
            flowers.add(newFlower);
            final Set<IBlockState> blocks = this.getAcceptedBlockStates(flowerType);
            blocks.add(blockState);
            this.chances.remove(flowerType);
        }
    }
    
    private static Vec3i getArea(final IBeeGenome genome, final IBeeModifier beeModifier) {
        final Vec3i genomeTerritory = genome.getTerritory();
        final float housingModifier = beeModifier.getTerritoryModifier(genome, 1.0f);
        return (Vec3i)VectUtil.scale(genomeTerritory, housingModifier * 3.0f);
    }
    
    @Override
    public List<BlockPos> getAcceptedFlowerCoordinates(final IBeeHousing beeHousing, final IBee bee, final String flowerType, final int maxFlowers) {
        final List<BlockPos> flowerCoords = new ArrayList<BlockPos>();
        final World world = beeHousing.getWorldObj();
        final IBlockPosPredicate acceptedFlowerPredicate = this.createAcceptedFlowerPredicate(flowerType);
        final Iterator<BlockPos.MutableBlockPos> areaIterator = this.getAreaIterator(beeHousing, bee);
        while (areaIterator.hasNext() && flowerCoords.size() < maxFlowers) {
            final BlockPos.MutableBlockPos pos = areaIterator.next();
            if (acceptedFlowerPredicate.test(world, (BlockPos)pos)) {
                flowerCoords.add(pos.func_185334_h());
            }
        }
        return flowerCoords;
    }
    
    @Override
    public Iterator<BlockPos.MutableBlockPos> getAreaIterator(final IBeeHousing beeHousing, final IBee bee) {
        final IBeeModifier beeModifier = BeeManager.beeRoot.createBeeHousingModifier(beeHousing);
        final Vec3i area = getArea(bee.getGenome(), beeModifier);
        final BlockPos minPos = beeHousing.getCoordinates().func_177982_a(-area.func_177958_n() / 2, -area.func_177956_o() / 2, -area.func_177952_p() / 2);
        final BlockPos maxPos = minPos.func_177971_a(area);
        final World world = beeHousing.getWorldObj();
        return VectUtil.getAllInBoxFromCenterMutable(world, minPos, beeHousing.getCoordinates(), maxPos);
    }
    
    @Deprecated
    @Override
    public boolean isAcceptedFlower(final String flowerType, final World world, final BlockPos pos) {
        if (!world.func_175667_e(pos)) {
            return true;
        }
        final IBlockState blockState = world.func_180495_p(pos);
        final Set<IFlowerAcceptableRule> acceptedCustom = this.registeredRules.get((Object)flowerType);
        for (final IFlowerAcceptableRule acceptableFlower : acceptedCustom) {
            if (acceptableFlower.isAcceptableFlower(blockState, world, pos, flowerType)) {
                return true;
            }
        }
        final Set<IBlockState> acceptedBlockStates = this.getAcceptedBlockStates(flowerType);
        final Set<Block> acceptedBlocks = this.acceptableBlocks.get((Object)flowerType);
        return isAcceptedFlower(blockState, acceptedBlocks, acceptedBlockStates);
    }
    
    private Set<IBlockState> getAcceptedBlockStates(final String flowerType) {
        return this.acceptableBlockStates.computeIfAbsent(flowerType, k -> new BlockStateSet());
    }
    
    @Override
    public IBlockPosPredicate createAcceptedFlowerPredicate(final String flowerType) {
        final Set<IFlowerAcceptableRule> acceptableRules = this.registeredRules.get((Object)flowerType);
        final Set<IBlockState> acceptedBlockStates = this.getAcceptedBlockStates(flowerType);
        final Set<Block> acceptedBlocks = this.acceptableBlocks.get((Object)flowerType);
        return new AcceptedFlowerPredicate(flowerType, acceptableRules, acceptedBlocks, acceptedBlockStates);
    }
    
    private static boolean isAcceptedFlower(final IBlockState blockState, final Set<Block> acceptedBlocks, final Set<IBlockState> acceptedBlockStates) {
        final Block block = blockState.func_177230_c();
        return acceptedBlocks.contains(block) || acceptedBlockStates.contains(blockState);
    }
    
    @Deprecated
    @Override
    public boolean growFlower(final String flowerType, final World world, final IIndividual individual, final BlockPos pos) {
        if (!this.growthRules.containsKey((Object)flowerType)) {
            return false;
        }
        for (final IFlowerGrowthRule rule : this.growthRules.get((Object)flowerType)) {
            if (rule.growFlower(this, flowerType, world, pos)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean growFlower(final String flowerType, final World world, final IIndividual individual, final BlockPos pos, final Collection<IBlockState> potentialFlowers) {
        if (!this.growthRules.containsKey((Object)flowerType)) {
            return false;
        }
        final List<IFlowerGrowthRule> growthRules = this.growthRules.get((Object)flowerType);
        Collections.shuffle(growthRules);
        for (final IFlowerGrowthRule rule : growthRules) {
            if (rule.growFlower(this, flowerType, world, pos, potentialFlowers)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void registerGrowthRule(final IFlowerGrowthRule rule, final String... flowerTypes) {
        Preconditions.checkNotNull((Object)rule);
        for (final String flowerType : flowerTypes) {
            this.growthRules.get((Object)flowerType).add(rule);
        }
    }
    
    @Nullable
    public Flower getRandomPlantableFlower(final String flowerType, final Random rand) {
        final WeightedCollection<Flower> chancesMap = this.getFlowerChances(flowerType);
        return chancesMap.getRandom(rand);
    }
    
    private WeightedCollection<Flower> getFlowerChances(final String flowerType) {
        if (!this.chances.containsKey(flowerType)) {
            final WeightedCollection<Flower> flowerChances = new WeightedCollection<Flower>();
            for (final Flower flower : this.plantableFlowers.get((Object)flowerType)) {
                if (flower.isPlantable()) {
                    flowerChances.put(flower.getWeight(), flower);
                }
            }
            this.chances.put(flowerType, flowerChances);
        }
        return this.chances.get(flowerType);
    }
    
    private void registerVanillaGrowthRules() {
        this.registerGrowthRule(new GrowthRuleDirtGrass(), "flowersVanilla", "flowersSnow");
        this.registerGrowthRule(new GrowthRuleSnow(), "flowersSnow");
        this.registerGrowthRule(new GrowthRuleMycelium(), "flowersMushrooms");
        this.registerGrowthRule(new GrowthRuleNone(), "flowersEnd");
        this.registerGrowthRule(new GrowthRuleFertilize(new Block[] { Blocks.field_150394_bc, Blocks.field_150393_bb }), "flowersGourd");
        this.registerGrowthRule(new GrowthRuleFertilize(new Block[] { Blocks.field_150464_aj }), "flowersWheat");
    }
    
    @Override
    public boolean plantRandomFlower(final String flowerType, final World world, final BlockPos pos) {
        final Flower flower = this.getRandomPlantableFlower(flowerType, world.field_73012_v);
        return flower != null && world.func_175656_a(pos, flower.getBlockState());
    }
    
    @Override
    public boolean plantRandomFlower(final String flowerType, final World world, final BlockPos pos, final Collection<IBlockState> potentialFlowers) {
        final WeightedCollection<Flower> chances = this.getFlowerChances(flowerType);
        final WeightedCollection<IBlockState> potentialChances = new WeightedCollection<IBlockState>();
        for (final Map.Entry<Double, Flower> entry : chances.entrySet()) {
            final Flower flower = entry.getValue();
            final IBlockState blockState = flower.getBlockState();
            if (potentialFlowers.contains(blockState)) {
                potentialChances.put(entry.getKey(), blockState);
            }
        }
        final IBlockState blockState2 = potentialChances.getRandom(world.field_73012_v);
        return blockState2 != null && world.func_175656_a(pos, blockState2);
    }
    
    private static class AcceptedFlowerPredicate implements IBlockPosPredicate
    {
        private final String flowerType;
        private final Set<IFlowerAcceptableRule> acceptableRules;
        private final Set<Block> acceptedBlocks;
        private final Set<IBlockState> acceptedBlockStates;
        
        public AcceptedFlowerPredicate(final String flowerType, final Set<IFlowerAcceptableRule> acceptableRules, final Set<Block> acceptedBlocks, final Set<IBlockState> acceptedBlockStates) {
            this.flowerType = flowerType;
            this.acceptableRules = acceptableRules;
            this.acceptedBlocks = acceptedBlocks;
            this.acceptedBlockStates = acceptedBlockStates;
        }
        
        @Override
        public boolean test(final World world, final BlockPos blockPos) {
            if (world.func_175667_e(blockPos)) {
                IBlockState blockState = world.func_180495_p(blockPos);
                blockState = blockState.func_177230_c().func_176221_a(blockState, (IBlockAccess)world, blockPos);
                if (!blockState.func_177230_c().isAir(blockState, (IBlockAccess)world, blockPos)) {
                    for (final IFlowerAcceptableRule acceptableRule : this.acceptableRules) {
                        if (acceptableRule.isAcceptableFlower(blockState, world, blockPos, this.flowerType)) {
                            return true;
                        }
                    }
                    return isAcceptedFlower(blockState, this.acceptedBlocks, this.acceptedBlockStates);
                }
            }
            return false;
        }
    }
}
