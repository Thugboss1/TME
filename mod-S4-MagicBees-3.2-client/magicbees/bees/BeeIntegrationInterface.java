// 
// Decompiled by Procyon v0.6.0
// 

package magicbees.bees;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import magicbees.util.MagicBeesResourceLocation;
import forestry.api.climate.IClimateProvider;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IAllele;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import magicbees.elec332.corerepack.compat.forestry.EffectData;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBeeGenome;
import magicbees.elec332.corerepack.compat.forestry.allele.AlleleEffectThrottled;
import forestry.api.apiculture.IAlleleBeeEffect;
import net.minecraft.item.EnumDyeColor;
import forestry.api.apiculture.IAlleleBeeSpeciesBuilder;
import magicbees.elec332.corerepack.compat.forestry.ForestryAlleles;
import magicbees.elec332.corerepack.compat.forestry.bee.BeeGenomeTemplate;
import forestry.api.genetics.IMutationCondition;
import java.util.function.IntFunction;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import magicbees.elec332.corerepack.compat.forestry.allele.AlleleFlowerProvider;
import forestry.api.genetics.IAlleleEffect;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;

public final class BeeIntegrationInterface
{
    public static final ResourceLocation bot_flowers_name;
    public static final ResourceLocation bot_dreaming_name;
    public static final ResourceLocation te_spawnBlizz_name;
    public static final ResourceLocation te_spawnBlitz_name;
    public static final ResourceLocation te_spawnBasalz_name;
    public static final ResourceLocation tc_visRecharge_name;
    public static final ResourceLocation tc_nodeEmpower_name;
    public static final ResourceLocation tc_nodeRepair_name;
    public static final ResourceLocation tc_nodeConversionTaint_name;
    public static final ResourceLocation tc_nodeConversionPure_name;
    public static final ResourceLocation tc_nodeConversionHungry_name;
    public static final ResourceLocation tc_spawnWhisp_name;
    public static final ResourceLocation tc_flowers_name;
    public static final ResourceLocation tc_flowersAuraNode_name;
    public static IBlockState blockRSAFluxedElectrum;
    public static ItemStack itemRSAFluxedElectrumNugget;
    public static IAlleleEffect effectSpawnBlizz;
    public static IAlleleEffect effectSpawnBlitz;
    public static IAlleleEffect effectSpawnBasalz;
    public static AlleleFlowerProvider flowersBotania;
    public static IAlleleEffect effectDreaming;
    public static IBlockState livingWood;
    public static IBlockState aeSkyStone;
    public static Item itemPetal;
    public static Item itemPastureSeed;
    public static Item itemManaResource;
    public static int seedTypes;
    public static AlleleFlowerProvider flowerAuraNode;
    public static AlleleFlowerProvider flowersThaumcraft;
    public static IAlleleEffect effectNodeEmpower;
    public static IAlleleEffect effectNodeRepair;
    public static IAlleleEffect effectNodeConversionTaint;
    public static IAlleleEffect effectNodeConversionPure;
    public static IAlleleEffect effectNodeConversionHungry;
    public static IAlleleEffect effectVisRecharge;
    public static IAlleleEffect effectSpawnWhisp;
    public static Block blockTCAirShard;
    public static Block blockTCFireShard;
    public static Block blockTCWaterShard;
    public static Block blockTCEarthShard;
    public static Block blockTCOrderShard;
    public static Block blockTCEntropyShard;
    public static Block blockTCFluxShard;
    public static IntFunction<IMutationCondition> TCVisMutationRequirement;
    public static ItemStack zombieBrain;
    public static ItemStack nuggetPork;
    public static ItemStack nuggetBeef;
    public static ItemStack nuggetChicken;
    public static ItemStack voidMetalNugget;
    
    public static void getTemplateTE(final BeeGenomeTemplate template) {
        final BeeGenomeTemplate ret = new BeeGenomeTemplate();
        ret.setHumidityTolerance(ForestryAlleles.TOLERANCE_BOTH_2);
        ret.setTemperatureTolerance(ForestryAlleles.TOLERANCE_BOTH_2);
        ret.setToleratesRain(ForestryAlleles.TRUE_RECESSIVE);
        ret.setSpeed(ForestryAlleles.SPEED_FAST);
        ret.setFertility(ForestryAlleles.FERTILITY_HIGH);
        ret.setLifeSpan(ForestryAlleles.LIFESPAN_LONGER);
        for (int i = 1; i < ret.getAlleles().length; ++i) {
            template.getAlleles()[i] = ret.getAlleles()[i];
        }
    }
    
    public static void getTemplateTENether(final BeeGenomeTemplate template) {
        getTemplateTE(template);
        template.setHumidityTolerance(ForestryAlleles.TOLERANCE_NONE);
        template.setTemperatureTolerance(ForestryAlleles.TOLERANCE_NONE);
        template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
        template.setSpeed(ForestryAlleles.SPEED_SLOW);
        template.setFertility(ForestryAlleles.FERTILITY_NORMAL);
        template.setFlowerProvider(ForestryAlleles.FLOWERS_NETHER);
        template.setEffect((IAlleleEffect)EnumBeeSpecies.getForestryAllele("effectIgnition"));
        template.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
    }
    
    public static void getTemplateTEEnd(final BeeGenomeTemplate template) {
        getTemplateTE(template);
        template.setNeverSleeps(ForestryAlleles.TRUE_RECESSIVE);
        template.setCaveDwelling(ForestryAlleles.TRUE_RECESSIVE);
        template.setSpeed(ForestryAlleles.SPEED_FASTEST);
        template.setLifeSpan(ForestryAlleles.LIFESPAN_LONGEST);
    }
    
    public static void addPetals(final IAlleleBeeSpeciesBuilder species, final float chance) {
        if (BeeIntegrationInterface.itemPetal == null) {
            return;
        }
        for (int i = 0; i < EnumDyeColor.values().length; ++i) {
            species.addSpecialty(new ItemStack(BeeIntegrationInterface.itemPetal, 1, i), Float.valueOf(chance));
        }
    }
    
    private BeeIntegrationInterface() {
        throw new RuntimeException();
    }
    
    private static IAlleleBeeEffect getPlaceholderEffect(final ResourceLocation name) {
        return (IAlleleBeeEffect)new AlleleEffectThrottled(name) {
            @Override
            public IEffectData doEffectThrottled(final IBeeGenome beeGenome, final IEffectData effectData, final IBeeHousing beeHousing) {
                return effectData;
            }
            
            @Override
            public IEffectData validateStorage(final IEffectData effectData) {
                if (effectData == null) {
                    return (IEffectData)new EffectData(1, 0, 0);
                }
                return effectData;
            }
        };
    }
    
    static {
        bot_flowers_name = new MagicBeesResourceLocation("flowersBotania");
        bot_dreaming_name = new MagicBeesResourceLocation("effectDreaming");
        te_spawnBlizz_name = new MagicBeesResourceLocation("spawnBlizz");
        te_spawnBlitz_name = new MagicBeesResourceLocation("spawnBlitz");
        te_spawnBasalz_name = new MagicBeesResourceLocation("spawnBasalz");
        tc_visRecharge_name = new MagicBeesResourceLocation("visRecharge");
        tc_nodeEmpower_name = new MagicBeesResourceLocation("nodeEmpower");
        tc_nodeRepair_name = new MagicBeesResourceLocation("nodeRepair");
        tc_nodeConversionTaint_name = new MagicBeesResourceLocation("nodeConversionTaint");
        tc_nodeConversionPure_name = new MagicBeesResourceLocation("nodeConversionPure");
        tc_nodeConversionHungry_name = new MagicBeesResourceLocation("nodeConversionHungry");
        tc_spawnWhisp_name = new MagicBeesResourceLocation("spawnWhisp");
        tc_flowers_name = new MagicBeesResourceLocation("flowersThaumcraft");
        tc_flowersAuraNode_name = new MagicBeesResourceLocation("flowersThaumcraftAuraNode");
        final Item nullItem = Items.field_151162_bE;
        final IBlockState nullBlock = Blocks.field_150327_N.func_176223_P();
        BeeIntegrationInterface.flowersBotania = new AlleleFlowerProvider(BeeIntegrationInterface.bot_flowers_name, ForestryAlleles.FLOWERS_VANILLA.getProvider());
        BeeIntegrationInterface.effectDreaming = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.bot_dreaming_name);
        BeeIntegrationInterface.effectSpawnBlizz = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.te_spawnBlizz_name);
        BeeIntegrationInterface.effectSpawnBlitz = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.te_spawnBlitz_name);
        BeeIntegrationInterface.effectSpawnBasalz = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.te_spawnBasalz_name);
        BeeIntegrationInterface.blockRSAFluxedElectrum = (BeeIntegrationInterface.livingWood = (BeeIntegrationInterface.aeSkyStone = nullBlock));
        BeeIntegrationInterface.itemPetal = (BeeIntegrationInterface.itemPastureSeed = (BeeIntegrationInterface.itemManaResource = nullItem));
        BeeIntegrationInterface.itemRSAFluxedElectrumNugget = new ItemStack(nullItem);
        BeeIntegrationInterface.blockTCAirShard = (BeeIntegrationInterface.blockTCEarthShard = (BeeIntegrationInterface.blockTCFireShard = (BeeIntegrationInterface.blockTCWaterShard = (BeeIntegrationInterface.blockTCOrderShard = (BeeIntegrationInterface.blockTCEntropyShard = (BeeIntegrationInterface.blockTCFluxShard = Blocks.field_150483_bI))))));
        BeeIntegrationInterface.TCVisMutationRequirement = (IntFunction<IMutationCondition>)(integer -> new IMutationCondition() {
            public float getChance(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IAllele allele0, @Nonnull final IAllele allele1, @Nonnull final IGenome genome0, @Nonnull final IGenome genome1, @Nonnull final IClimateProvider climate) {
                return 0.0f;
            }
            
            @Nonnull
            public String getDescription() {
                return "No mutations for you...";
            }
        });
        BeeIntegrationInterface.zombieBrain = (BeeIntegrationInterface.nuggetPork = (BeeIntegrationInterface.nuggetBeef = (BeeIntegrationInterface.nuggetChicken = (BeeIntegrationInterface.voidMetalNugget = new ItemStack(nullItem)))));
        BeeIntegrationInterface.effectVisRecharge = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.tc_visRecharge_name);
        BeeIntegrationInterface.effectNodeEmpower = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.tc_nodeEmpower_name);
        BeeIntegrationInterface.effectNodeRepair = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.tc_nodeRepair_name);
        BeeIntegrationInterface.effectNodeConversionTaint = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.tc_nodeConversionTaint_name);
        BeeIntegrationInterface.effectNodeConversionPure = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.tc_nodeConversionPure_name);
        BeeIntegrationInterface.effectNodeConversionHungry = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.tc_nodeConversionHungry_name);
        BeeIntegrationInterface.effectSpawnWhisp = (IAlleleEffect)getPlaceholderEffect(BeeIntegrationInterface.tc_spawnWhisp_name);
        BeeIntegrationInterface.flowersThaumcraft = new AlleleFlowerProvider(BeeIntegrationInterface.tc_flowers_name, ForestryAlleles.FLOWERS_VANILLA.getProvider());
        BeeIntegrationInterface.flowerAuraNode = new AlleleFlowerProvider(BeeIntegrationInterface.tc_flowersAuraNode_name, ForestryAlleles.FLOWERS_VANILLA.getProvider());
    }
}
