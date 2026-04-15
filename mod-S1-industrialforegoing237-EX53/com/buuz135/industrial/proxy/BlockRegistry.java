// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy;

import net.minecraft.entity.Entity;
import com.buuz135.industrial.entity.EntityPinkSlime;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fluids.BlockFluidClassic;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.function.Consumer;
import com.buuz135.industrial.fluid.IFCustomFluid;
import net.minecraft.block.material.Material;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.buuz135.industrial.proxy.client.BlockRenderRegistry;
import com.buuz135.industrial.proxy.client.FluidsRenderRegistry;
import com.buuz135.industrial.proxy.client.ItemRenderRegistry;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import com.buuz135.industrial.proxy.block.BlockBase;
import com.buuz135.industrial.tile.block.CustomOrientedBlock;
import com.buuz135.industrial.proxy.block.BlockLabel;
import com.buuz135.industrial.proxy.block.BlockConveyor;
import com.buuz135.industrial.fluid.IFCustomFluidBlock;
import com.buuz135.industrial.tile.block.PitifulFuelGeneratorBlock;
import com.buuz135.industrial.tile.block.OreSieveBlock;
import com.buuz135.industrial.tile.block.OreFermenterBlock;
import com.buuz135.industrial.tile.block.OreWasherBlock;
import com.buuz135.industrial.tile.block.FrosterBlock;
import com.buuz135.industrial.tile.block.FluidDictionaryConverterBlock;
import com.buuz135.industrial.tile.block.ItemSplitterBlock;
import com.buuz135.industrial.tile.block.PlantInteractorBlock;
import com.buuz135.industrial.tile.block.FluidCrafterBlock;
import com.buuz135.industrial.tile.block.FluidPumpBlock;
import com.buuz135.industrial.tile.block.WitherBuilderBlock;
import com.buuz135.industrial.tile.block.HydratorBlock;
import com.buuz135.industrial.tile.block.ProteinGeneratorBlock;
import com.buuz135.industrial.tile.block.ProteinReactorBlock;
import com.buuz135.industrial.tile.block.OreDictionaryConverterBlock;
import com.buuz135.industrial.tile.block.EnergyFieldProviderBlock;
import com.buuz135.industrial.tile.block.VillagerTradeExchangerBlock;
import com.buuz135.industrial.tile.block.ResourcefulFurnaceBlock;
import com.buuz135.industrial.tile.block.BlackHoleTankBlock;
import com.buuz135.industrial.tile.block.MaterialStoneWorkFactoryBlock;
import com.buuz135.industrial.tile.block.AnimalGrowthIncreaserBlock;
import com.buuz135.industrial.tile.block.SporesRecreatorBlock;
import com.buuz135.industrial.tile.block.EnchantmentInvokerBlock;
import com.buuz135.industrial.tile.block.DyeMixerBlock;
import com.buuz135.industrial.tile.block.BlackHoleControllerBlock;
import com.buuz135.industrial.tile.block.BlackHoleControllerBlockDeprecated;
import com.buuz135.industrial.tile.block.OreProcessorBlock;
import com.buuz135.industrial.tile.block.LaserDrillBlock;
import com.buuz135.industrial.tile.block.LaserBaseBlock;
import com.buuz135.industrial.tile.block.BiofuelGeneratorBlock;
import com.buuz135.industrial.tile.block.BioReactorBlock;
import com.buuz135.industrial.tile.block.LavaFabricatorBlock;
import com.buuz135.industrial.tile.block.MobDetectorBlock;
import com.buuz135.industrial.tile.block.SludgeRefinerBlock;
import com.buuz135.industrial.tile.block.AnimalByproductRecolectorBlock;
import com.buuz135.industrial.tile.block.SewageCompostSolidiferBlock;
import com.buuz135.industrial.tile.block.LatexProcessingUnitBlock;
import com.buuz135.industrial.tile.block.TreeFluidExtractorBlock;
import com.buuz135.industrial.tile.block.BlockPlacerBlock;
import com.buuz135.industrial.tile.block.BlockDestroyerBlock;
import com.buuz135.industrial.tile.block.MobDuplicatorBlock;
import com.buuz135.industrial.tile.block.MobSlaughterFactoryBlock;
import com.buuz135.industrial.tile.block.AnimalResourceHarvesterBlock;
import com.buuz135.industrial.tile.block.WaterResourcesCollectorBlock;
import com.buuz135.industrial.tile.block.WaterCondensatorBlock;
import com.buuz135.industrial.tile.block.BlackHoleUnitBlock;
import com.buuz135.industrial.tile.block.CropRecolectorBlock;
import com.buuz135.industrial.tile.block.CropEnrichMaterialInjectorBlock;
import com.buuz135.industrial.tile.block.CropSowerBlock;
import com.buuz135.industrial.tile.block.AnimalStockIncreaserBlock;
import com.buuz135.industrial.tile.block.AnimalIndependenceSelectorBlock;
import com.buuz135.industrial.tile.block.PotionEnervatorBlock;
import com.buuz135.industrial.tile.block.MobRelocatorBlock;
import com.buuz135.industrial.tile.block.EnchantmentAplicatorBlock;
import com.buuz135.industrial.tile.block.EnchantmentExtractorBlock;
import com.buuz135.industrial.tile.block.EnchantmentRefinerBlock;
import com.buuz135.industrial.tile.block.PetrifiedFuelGeneratorBlock;

public class BlockRegistry
{
    public static PetrifiedFuelGeneratorBlock petrifiedFuelGeneratorBlock;
    public static EnchantmentRefinerBlock enchantmentRefinerBlock;
    public static EnchantmentExtractorBlock enchantmentExtractorBlock;
    public static EnchantmentAplicatorBlock enchantmentAplicatorBlock;
    public static MobRelocatorBlock mobRelocatorBlock;
    public static PotionEnervatorBlock potionEnervatorBlock;
    public static AnimalIndependenceSelectorBlock animalIndependenceSelectorBlock;
    public static AnimalStockIncreaserBlock animalStockIncreaserBlock;
    public static CropSowerBlock cropSowerBlock;
    public static CropEnrichMaterialInjectorBlock cropEnrichMaterialInjectorBlock;
    public static CropRecolectorBlock cropRecolectorBlock;
    public static BlackHoleUnitBlock blackHoleUnitBlock;
    public static WaterCondensatorBlock waterCondensatorBlock;
    public static WaterResourcesCollectorBlock waterResourcesCollectorBlock;
    public static AnimalResourceHarvesterBlock animalResourceHarvesterBlock;
    public static MobSlaughterFactoryBlock mobSlaughterFactoryBlock;
    public static MobDuplicatorBlock mobDuplicatorBlock;
    public static BlockDestroyerBlock blockDestroyerBlock;
    public static BlockPlacerBlock blockPlacerBlock;
    public static TreeFluidExtractorBlock treeFluidExtractorBlock;
    public static LatexProcessingUnitBlock latexProcessingUnitBlock;
    public static SewageCompostSolidiferBlock sewageCompostSolidiferBlock;
    public static AnimalByproductRecolectorBlock animalByproductRecolectorBlock;
    public static SludgeRefinerBlock sludgeRefinerBlock;
    public static MobDetectorBlock mobDetectorBlock;
    public static LavaFabricatorBlock lavaFabricatorBlock;
    public static BioReactorBlock bioReactorBlock;
    public static BiofuelGeneratorBlock biofuelGeneratorBlock;
    public static LaserBaseBlock laserBaseBlock;
    public static LaserDrillBlock laserDrillBlock;
    public static OreProcessorBlock oreProcessorBlock;
    public static BlackHoleControllerBlockDeprecated blackHoleControllerBlockDeprecated;
    public static BlackHoleControllerBlock blackHoleControllerBlock;
    public static DyeMixerBlock dyeMixerBlock;
    public static EnchantmentInvokerBlock enchantmentInvokerBlock;
    public static SporesRecreatorBlock sporesRecreatorBlock;
    public static AnimalGrowthIncreaserBlock animalGrowthIncreaserBlock;
    public static MaterialStoneWorkFactoryBlock materialStoneWorkFactoryBlock;
    public static BlackHoleTankBlock blackHoleTankBlock;
    public static ResourcefulFurnaceBlock resourcefulFurnaceBlock;
    public static VillagerTradeExchangerBlock villagerTradeExchangerBlock;
    public static EnergyFieldProviderBlock energyFieldProviderBlock;
    public static OreDictionaryConverterBlock oreDictionaryConverterBlock;
    public static ProteinReactorBlock proteinReactorBlock;
    public static ProteinGeneratorBlock proteinGeneratorBlock;
    public static HydratorBlock hydratorBlock;
    public static WitherBuilderBlock witherBuilderBlock;
    public static FluidPumpBlock fluidPumpBlock;
    public static FluidCrafterBlock fluidCrafterBlock;
    public static PlantInteractorBlock plantInteractorBlock;
    public static ItemSplitterBlock itemSplitterBlock;
    public static FluidDictionaryConverterBlock fluidDictionaryConverterBlock;
    public static FrosterBlock frosterBlock;
    public static OreWasherBlock oreWasherBlock;
    public static OreFermenterBlock oreFermenterBlock;
    public static OreSieveBlock oreSieveBlock;
    public static PitifulFuelGeneratorBlock pitifulFuelGeneratorBlock;
    public static IFCustomFluidBlock BLOCK_ESSENCE;
    public static IFCustomFluidBlock BLOCK_MILK;
    public static IFCustomFluidBlock BLOCK_MEAT;
    public static IFCustomFluidBlock BLOCK_LATEX;
    public static IFCustomFluidBlock BLOCK_SEWAGE;
    public static IFCustomFluidBlock BLOCK_SLUDGE;
    public static IFCustomFluidBlock BLOCK_BIOFUEL;
    public static IFCustomFluidBlock BLOCK_PINK_SLIME;
    public static IFCustomFluidBlock BLOCK_PROTEIN;
    public static BlockConveyor blockConveyor;
    public static BlockLabel blockLabel;
    
    public static void createRecipes() {
        CustomOrientedBlock.blockList.forEach(CustomOrientedBlock::createRecipe);
        BlockBase.BLOCKS.forEach(BlockBase::createRecipe);
    }
    
    public static void poke() {
    }
    
    @SubscribeEvent
    public void registerBlocks(final RegistryEvent.Register<Block> ev) {
        CustomOrientedBlock.blockList.stream().filter(CustomOrientedBlock::isEnabled).forEach(customOrientedBlock -> customOrientedBlock.registerBlock(ev.getRegistry()));
        BlockRegistry.BLOCK_ESSENCE.register((IForgeRegistry<Block>)ev.getRegistry());
        BlockRegistry.BLOCK_MILK.register((IForgeRegistry<Block>)ev.getRegistry());
        BlockRegistry.BLOCK_MEAT.register((IForgeRegistry<Block>)ev.getRegistry());
        BlockRegistry.BLOCK_LATEX.register((IForgeRegistry<Block>)ev.getRegistry());
        BlockRegistry.BLOCK_SEWAGE.register((IForgeRegistry<Block>)ev.getRegistry());
        BlockRegistry.BLOCK_SLUDGE.register((IForgeRegistry<Block>)ev.getRegistry());
        BlockRegistry.BLOCK_BIOFUEL.register((IForgeRegistry<Block>)ev.getRegistry());
        BlockRegistry.BLOCK_PINK_SLIME.register((IForgeRegistry<Block>)ev.getRegistry());
        BlockRegistry.BLOCK_PROTEIN.register((IForgeRegistry<Block>)ev.getRegistry());
        BlockBase.BLOCKS.forEach(blockBase -> blockBase.registerBlock((IForgeRegistry<Block>)ev.getRegistry()));
    }
    
    @SubscribeEvent
    public void registerItems(final RegistryEvent.Register<Item> ev) {
        CustomOrientedBlock.blockList.stream().filter(CustomOrientedBlock::isEnabled).forEach(customOrientedBlock -> customOrientedBlock.registerItem(ev.getRegistry()));
        ItemRegistry.registerItems((IForgeRegistry<Item>)ev.getRegistry());
        BlockBase.BLOCKS.forEach(blockBase -> blockBase.registerItem((IForgeRegistry<Item>)ev.getRegistry()));
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void modelRegistryEvent(final ModelRegistryEvent event) {
        ItemRenderRegistry.registerRender();
        FluidsRenderRegistry.registerRender();
        BlockRenderRegistry.registerRender();
        BlockRegistry.blockConveyor.registerRender();
        BlockBase.BLOCKS.forEach(BlockBase::registerRender);
    }
    
    static {
        BlockRegistry.petrifiedFuelGeneratorBlock = new PetrifiedFuelGeneratorBlock();
        BlockRegistry.enchantmentRefinerBlock = new EnchantmentRefinerBlock();
        BlockRegistry.enchantmentExtractorBlock = new EnchantmentExtractorBlock();
        BlockRegistry.enchantmentAplicatorBlock = new EnchantmentAplicatorBlock();
        BlockRegistry.mobRelocatorBlock = new MobRelocatorBlock();
        BlockRegistry.potionEnervatorBlock = new PotionEnervatorBlock();
        BlockRegistry.animalIndependenceSelectorBlock = new AnimalIndependenceSelectorBlock();
        BlockRegistry.animalStockIncreaserBlock = new AnimalStockIncreaserBlock();
        BlockRegistry.cropSowerBlock = new CropSowerBlock();
        BlockRegistry.cropEnrichMaterialInjectorBlock = new CropEnrichMaterialInjectorBlock();
        BlockRegistry.cropRecolectorBlock = new CropRecolectorBlock();
        BlockRegistry.blackHoleUnitBlock = new BlackHoleUnitBlock();
        BlockRegistry.waterCondensatorBlock = new WaterCondensatorBlock();
        BlockRegistry.waterResourcesCollectorBlock = new WaterResourcesCollectorBlock();
        BlockRegistry.animalResourceHarvesterBlock = new AnimalResourceHarvesterBlock();
        BlockRegistry.mobSlaughterFactoryBlock = new MobSlaughterFactoryBlock();
        BlockRegistry.mobDuplicatorBlock = new MobDuplicatorBlock();
        BlockRegistry.blockDestroyerBlock = new BlockDestroyerBlock();
        BlockRegistry.blockPlacerBlock = new BlockPlacerBlock();
        BlockRegistry.treeFluidExtractorBlock = new TreeFluidExtractorBlock();
        BlockRegistry.latexProcessingUnitBlock = new LatexProcessingUnitBlock();
        BlockRegistry.sewageCompostSolidiferBlock = new SewageCompostSolidiferBlock();
        BlockRegistry.animalByproductRecolectorBlock = new AnimalByproductRecolectorBlock();
        BlockRegistry.sludgeRefinerBlock = new SludgeRefinerBlock();
        BlockRegistry.mobDetectorBlock = new MobDetectorBlock();
        BlockRegistry.lavaFabricatorBlock = new LavaFabricatorBlock();
        BlockRegistry.bioReactorBlock = new BioReactorBlock();
        BlockRegistry.biofuelGeneratorBlock = new BiofuelGeneratorBlock();
        BlockRegistry.laserBaseBlock = new LaserBaseBlock();
        BlockRegistry.laserDrillBlock = new LaserDrillBlock();
        BlockRegistry.oreProcessorBlock = new OreProcessorBlock();
        BlockRegistry.blackHoleControllerBlockDeprecated = new BlackHoleControllerBlockDeprecated();
        BlockRegistry.blackHoleControllerBlock = new BlackHoleControllerBlock();
        BlockRegistry.dyeMixerBlock = new DyeMixerBlock();
        BlockRegistry.enchantmentInvokerBlock = new EnchantmentInvokerBlock();
        BlockRegistry.sporesRecreatorBlock = new SporesRecreatorBlock();
        BlockRegistry.animalGrowthIncreaserBlock = new AnimalGrowthIncreaserBlock();
        BlockRegistry.materialStoneWorkFactoryBlock = new MaterialStoneWorkFactoryBlock();
        BlockRegistry.blackHoleTankBlock = new BlackHoleTankBlock();
        BlockRegistry.resourcefulFurnaceBlock = new ResourcefulFurnaceBlock();
        BlockRegistry.villagerTradeExchangerBlock = new VillagerTradeExchangerBlock();
        BlockRegistry.energyFieldProviderBlock = new EnergyFieldProviderBlock();
        BlockRegistry.oreDictionaryConverterBlock = new OreDictionaryConverterBlock();
        BlockRegistry.proteinReactorBlock = new ProteinReactorBlock();
        BlockRegistry.proteinGeneratorBlock = new ProteinGeneratorBlock();
        BlockRegistry.hydratorBlock = new HydratorBlock();
        BlockRegistry.witherBuilderBlock = new WitherBuilderBlock();
        BlockRegistry.fluidPumpBlock = new FluidPumpBlock();
        BlockRegistry.fluidCrafterBlock = new FluidCrafterBlock();
        BlockRegistry.plantInteractorBlock = new PlantInteractorBlock();
        BlockRegistry.itemSplitterBlock = new ItemSplitterBlock();
        BlockRegistry.fluidDictionaryConverterBlock = new FluidDictionaryConverterBlock();
        BlockRegistry.frosterBlock = new FrosterBlock();
        BlockRegistry.oreWasherBlock = new OreWasherBlock();
        BlockRegistry.oreFermenterBlock = new OreFermenterBlock();
        BlockRegistry.oreSieveBlock = new OreSieveBlock();
        BlockRegistry.pitifulFuelGeneratorBlock = new PitifulFuelGeneratorBlock();
        BlockRegistry.BLOCK_ESSENCE = new IFCustomFluidBlock(FluidsRegistry.ESSENCE, Material.field_151586_h, entityLivingBase -> entityLivingBase.func_70690_d(new PotionEffect(MobEffects.field_76439_r, 300, 0)));
        BlockRegistry.BLOCK_MILK = new IFCustomFluidBlock(FluidsRegistry.MILK, Material.field_151586_h, EntityLivingBase::func_70674_bp);
        BlockRegistry.BLOCK_MEAT = new IFCustomFluidBlock(FluidsRegistry.MEAT, Material.field_151586_h, entityLivingBase -> entityLivingBase.func_70690_d(new PotionEffect(MobEffects.field_76443_y, 1, 1)));
        BlockRegistry.BLOCK_LATEX = new IFCustomFluidBlock(FluidsRegistry.LATEX, Material.field_151586_h, entityLivingBase -> entityLivingBase.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 300, 5)));
        BlockRegistry.BLOCK_SEWAGE = new IFCustomFluidBlock(FluidsRegistry.SEWAGE, Material.field_151586_h, entityLivingBase -> entityLivingBase.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 20, 0)));
        BlockRegistry.BLOCK_SLUDGE = new IFCustomFluidBlock(FluidsRegistry.SLUDGE, Material.field_151587_i, entityLivingBase -> entityLivingBase.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 1, 0)));
        BlockRegistry.BLOCK_BIOFUEL = new IFCustomFluidBlock(FluidsRegistry.BIOFUEL, Material.field_151586_h, entityLivingBase -> entityLivingBase.func_70690_d(new PotionEffect(MobEffects.field_76424_c, 20, 1)));
        BlockRegistry.BLOCK_PINK_SLIME = (IFCustomFluidBlock)new IFCustomFluidBlock(FluidsRegistry.PINK_SLIME, Material.field_151586_h, entityLivingBase -> entityLivingBase.func_70690_d(new PotionEffect(MobEffects.field_188423_x, 200, 0))) {
            public void func_180645_a(final World worldIn, final BlockPos pos, final IBlockState state, final Random random) {
                if (state.func_177230_c() instanceof BlockFluidClassic && ((BlockFluidClassic)state.func_177230_c()).isSourceBlock((IBlockAccess)worldIn, pos)) {
                    worldIn.func_175698_g(pos);
                    final EntityPinkSlime pinkSlime = new EntityPinkSlime(worldIn);
                    pinkSlime.func_70107_b(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5);
                    worldIn.func_72838_d((Entity)pinkSlime);
                }
            }
        }.func_149675_a(true);
        BlockRegistry.BLOCK_PROTEIN = new IFCustomFluidBlock(FluidsRegistry.PROTEIN, Material.field_151586_h, entityLivingBase -> entityLivingBase.func_70690_d(new PotionEffect(MobEffects.field_76422_e, 60, 0)));
        BlockRegistry.blockConveyor = new BlockConveyor();
        BlockRegistry.blockLabel = new BlockLabel();
    }
}
