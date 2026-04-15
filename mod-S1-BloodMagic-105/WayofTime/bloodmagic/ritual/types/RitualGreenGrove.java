// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockFarmland;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.potion.PotionEffect;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.util.Utils;
import java.util.Random;
import net.minecraft.block.BlockReed;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.IGrowable;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("green_grove")
public class RitualGreenGrove extends Ritual
{
    public static final String GROW_RANGE = "growing";
    public static final String LEECH_RANGE = "leech";
    public static final String HYDRATE_RANGE = "hydrate";
    public static double corrosiveWillDrain;
    public static double rawWillDrain;
    public static double vengefulWillDrain;
    public static double steadfastWillDrain;
    public static int defaultRefreshTime;
    public static double defaultGrowthChance;
    public static IBlockState farmlandState;
    public int refreshTime;
    
    public RitualGreenGrove() {
        super("ritualGreenGrove", 0, 5000, "ritual.bloodmagic.greenGroveRitual");
        this.refreshTime = 20;
        this.addBlockRange("growing", new AreaDescriptor.Rectangle(new BlockPos(-1, 2, -1), 3, 1, 3));
        this.addBlockRange("leech", new AreaDescriptor.Rectangle(new BlockPos(0, 0, 0), 1));
        this.addBlockRange("hydrate", new AreaDescriptor.Rectangle(new BlockPos(0, 0, 0), 1));
        this.setMaximumVolumeAndDistanceOfRange("growing", 81, 4, 4);
        this.setMaximumVolumeAndDistanceOfRange("leech", 0, 15, 15);
        this.setMaximumVolumeAndDistanceOfRange("hydrate", 0, 15, 15);
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final BlockPos pos = masterRitualStone.getBlockPos();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final int maxGrowths = currentEssence / this.getRefreshCost();
        int totalGrowths = 0;
        final List<EnumDemonWillType> willConfig = masterRitualStone.getActiveWillConfig();
        final DemonWillHolder holder = WorldDemonWillHandler.getWillHolder(world, pos);
        double corrosiveWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.CORROSIVE, willConfig);
        double rawWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.DEFAULT, willConfig);
        double steadfastWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.STEADFAST, willConfig);
        double vengefulWill = this.getWillRespectingConfig(world, pos, EnumDemonWillType.VENGEFUL, willConfig);
        this.refreshTime = this.getRefreshTimeForRawWill(rawWill);
        final double growthChance = this.getPlantGrowthChanceForWill(vengefulWill);
        final boolean consumeRawWill = rawWill >= RitualGreenGrove.rawWillDrain && this.refreshTime != RitualGreenGrove.defaultRefreshTime;
        final boolean consumeVengefulWill = vengefulWill >= RitualGreenGrove.vengefulWillDrain && growthChance != RitualGreenGrove.defaultGrowthChance;
        double rawDrain = 0.0;
        double vengefulDrain = 0.0;
        final AreaDescriptor growingRange = masterRitualStone.getBlockRange("growing");
        final int maxGrowthVolume = this.getMaxVolumeForRange("growing", willConfig, holder);
        if (!growingRange.isWithinRange(this.getMaxVerticalRadiusForRange("growing", willConfig, holder), this.getMaxHorizontalRadiusForRange("growing", willConfig, holder)) || (maxGrowthVolume != 0 && growingRange.getVolume() > maxGrowthVolume)) {
            return;
        }
        for (final BlockPos newPos : growingRange.getContainedPositions(pos)) {
            final IBlockState state = world.func_180495_p(newPos);
            if (!BloodMagicAPI.INSTANCE.getBlacklist().getGreenGrove().contains(state)) {
                final boolean flag = state.func_177230_c() instanceof IGrowable || state.func_177230_c() instanceof BlockCactus || state.func_177230_c() instanceof BlockReed;
                if (flag && world.field_73012_v.nextDouble() < growthChance) {
                    state.func_177230_c().func_180650_b(world, newPos, state, new Random());
                    final IBlockState newState = world.func_180495_p(newPos);
                    if (!newState.equals(state)) {
                        world.func_175718_b(2005, newPos, 0);
                        ++totalGrowths;
                        if (consumeRawWill) {
                            rawWill -= RitualGreenGrove.rawWillDrain;
                            rawDrain += RitualGreenGrove.rawWillDrain;
                        }
                        if (consumeVengefulWill) {
                            vengefulWill -= RitualGreenGrove.vengefulWillDrain;
                            vengefulDrain += RitualGreenGrove.vengefulWillDrain;
                        }
                    }
                }
            }
            if (totalGrowths >= maxGrowths || (consumeRawWill && rawWill < RitualGreenGrove.rawWillDrain)) {
                break;
            }
            if (consumeVengefulWill && vengefulWill < RitualGreenGrove.vengefulWillDrain) {
                break;
            }
        }
        if (rawDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.DEFAULT, rawDrain, true);
        }
        if (vengefulDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.VENGEFUL, vengefulDrain, true);
        }
        final AreaDescriptor hydrateRange = masterRitualStone.getBlockRange("hydrate");
        double steadfastDrain = 0.0;
        if (steadfastWill > RitualGreenGrove.steadfastWillDrain) {
            final AxisAlignedBB aabb = hydrateRange.getAABB(pos);
            steadfastDrain += RitualGreenGrove.steadfastWillDrain * Utils.plantSeedsInArea(world, aabb, 2, 1);
            steadfastWill -= steadfastDrain;
            for (final BlockPos newPos2 : hydrateRange.getContainedPositions(pos)) {
                if (steadfastWill < RitualGreenGrove.steadfastWillDrain) {
                    break;
                }
                final IBlockState state2 = world.func_180495_p(newPos2);
                final Block block = state2.func_177230_c();
                boolean hydratedBlock = false;
                if (block == Blocks.field_150346_d || block == Blocks.field_150349_c) {
                    world.func_175656_a(newPos2, RitualGreenGrove.farmlandState);
                    hydratedBlock = true;
                }
                else if (block == Blocks.field_150458_ak) {
                    final int meta = block.func_176201_c(state2);
                    if (meta < 7) {
                        world.func_175656_a(newPos2, RitualGreenGrove.farmlandState);
                        hydratedBlock = true;
                    }
                }
                if (!hydratedBlock) {
                    continue;
                }
                steadfastWill -= RitualGreenGrove.steadfastWillDrain;
                steadfastDrain += RitualGreenGrove.steadfastWillDrain;
            }
        }
        if (steadfastDrain > 0.0) {
            WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.STEADFAST, steadfastDrain, true);
        }
        double corrosiveDrain = 0.0;
        if (corrosiveWill > RitualGreenGrove.corrosiveWillDrain) {
            final AreaDescriptor leechRange = masterRitualStone.getBlockRange("leech");
            final AxisAlignedBB mobArea = leechRange.getAABB(pos);
            final List<EntityLivingBase> entityList = world.func_72872_a((Class)EntityLivingBase.class, mobArea);
            for (final EntityLivingBase entityLiving : entityList) {
                if (corrosiveWill < RitualGreenGrove.corrosiveWillDrain) {
                    break;
                }
                if (entityLiving instanceof EntityPlayer) {
                    continue;
                }
                if (entityLiving.func_70644_a(RegistrarBloodMagic.PLANT_LEECH)) {
                    continue;
                }
                if (!entityLiving.func_70687_e(new PotionEffect(RegistrarBloodMagic.PLANT_LEECH))) {
                    continue;
                }
                entityLiving.func_70690_d(new PotionEffect(RegistrarBloodMagic.PLANT_LEECH, 200, 0));
                corrosiveWill -= RitualGreenGrove.corrosiveWillDrain;
                corrosiveDrain += RitualGreenGrove.corrosiveWillDrain;
            }
            if (corrosiveDrain > 0.0) {
                WorldDemonWillHandler.drainWill(world, pos, EnumDemonWillType.CORROSIVE, corrosiveDrain, true);
            }
        }
        masterRitualStone.getOwnerNetwork().syphon(masterRitualStone.ticket(totalGrowths * this.getRefreshCost()));
    }
    
    public double getPlantGrowthChanceForWill(final double will) {
        if (will > 0.0) {
            return 0.3 + will / 200.0;
        }
        return RitualGreenGrove.defaultGrowthChance;
    }
    
    public int getRefreshTimeForRawWill(final double rawWill) {
        if (rawWill > 0.0) {
            return 10;
        }
        return RitualGreenGrove.defaultRefreshTime;
    }
    
    @Override
    public int getRefreshTime() {
        return this.refreshTime;
    }
    
    @Override
    public int getMaxVolumeForRange(final String range, final List<EnumDemonWillType> activeTypes, final DemonWillHolder holder) {
        if ("growing".equals(range) && activeTypes.contains(EnumDemonWillType.DESTRUCTIVE)) {
            final double destructiveWill = holder.getWill(EnumDemonWillType.DESTRUCTIVE);
            if (destructiveWill > 0.0) {
                return 81 + (int)Math.pow(destructiveWill / 4.0, 1.5);
            }
        }
        return this.volumeRangeMap.get(range);
    }
    
    @Override
    public int getMaxVerticalRadiusForRange(final String range, final List<EnumDemonWillType> activeTypes, final DemonWillHolder holder) {
        if ("growing".equals(range) && activeTypes.contains(EnumDemonWillType.DESTRUCTIVE)) {
            final double destructiveWill = holder.getWill(EnumDemonWillType.DESTRUCTIVE);
            if (destructiveWill > 0.0) {
                return (int)(4.0 + destructiveWill / 10.0);
            }
        }
        return this.verticalRangeMap.get(range);
    }
    
    @Override
    public int getMaxHorizontalRadiusForRange(final String range, final List<EnumDemonWillType> activeTypes, final DemonWillHolder holder) {
        if ("growing".equals(range) && activeTypes.contains(EnumDemonWillType.DESTRUCTIVE)) {
            final double destructiveWill = holder.getWill(EnumDemonWillType.DESTRUCTIVE);
            if (destructiveWill > 0.0) {
                return (int)(4.0 + destructiveWill / 10.0);
            }
        }
        return this.horizontalRangeMap.get(range);
    }
    
    @Override
    public int getRefreshCost() {
        return 20;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addCornerRunes(components, 1, 0, EnumRuneType.EARTH);
        this.addParallelRunes(components, 1, 0, EnumRuneType.WATER);
    }
    
    @Override
    public ITextComponent[] provideInformationOfRitualToPlayer(final EntityPlayer player) {
        return new ITextComponent[] { (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".default.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".corrosive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".steadfast.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".destructive.info", new Object[0]), (ITextComponent)new TextComponentTranslation(this.getTranslationKey() + ".vengeful.info", new Object[0]) };
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualGreenGrove();
    }
    
    static {
        RitualGreenGrove.corrosiveWillDrain = 0.2;
        RitualGreenGrove.rawWillDrain = 0.05;
        RitualGreenGrove.vengefulWillDrain = 0.05;
        RitualGreenGrove.steadfastWillDrain = 0.05;
        RitualGreenGrove.defaultRefreshTime = 20;
        RitualGreenGrove.defaultGrowthChance = 0.3;
        RitualGreenGrove.farmlandState = Blocks.field_150458_ak.func_176223_P().func_177226_a((IProperty)BlockFarmland.field_176531_a, (Comparable)7);
    }
}
