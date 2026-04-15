// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.modules;

import net.minecraftforge.fml.common.eventhandler.Event;
import binnie.core.util.TileUtil;
import net.minecraftforge.event.entity.player.BonemealEvent;
import net.minecraft.world.IBlockAccess;
import binnie.botany.api.gardening.IBlockSoil;
import binnie.botany.api.genetics.IFlowerRoot;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import binnie.botany.api.genetics.IFlower;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IIndividual;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import java.lang.reflect.Method;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import forestry.api.apiculture.FlowerManager;
import binnie.core.util.RecipeUtil;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import forestry.core.genetics.alleles.EnumAllele;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import forestry.core.genetics.alleles.AlleleHelper;
import binnie.core.Binnie;
import binnie.botany.genetics.FlowerBreedingSystem;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.ItemStack;
import forestry.api.storage.IBackpackInterface;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import binnie.botany.tile.TileEntityFlower;
import binnie.core.BinnieCore;
import net.minecraft.block.Block;
import binnie.botany.api.genetics.EnumFlowerStage;
import binnie.botany.CreativeTabBotany;
import binnie.botany.Botany;
import forestry.api.storage.IBackpackDefinition;
import java.util.function.Predicate;
import forestry.storage.BackpackDefinition;
import java.awt.Color;
import forestry.api.core.ForestryAPI;
import forestry.api.storage.BackpackManager;
import binnie.botany.genetics.FlowerDefinition;
import binnie.botany.genetics.FlowerColorMutations;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.ISpeciesRoot;
import binnie.botany.core.BotanyCore;
import forestry.api.genetics.AlleleManager;
import binnie.botany.api.BotanyAPI;
import binnie.botany.genetics.FlowerFactory;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.botany.items.ItemFlowerGE;
import binnie.botany.blocks.BlockFlower;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import binnie.botany.genetics.allele.AlleleEffectNone;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "botany.flowers", containerID = "botany", name = "Flowers", unlocalizedDescription = "botany.module.flowers")
public class ModuleFlowers extends BlankModule
{
    public static final AlleleEffectNone alleleEffectNone;
    @Nullable
    public static Item botanistBackpack;
    public static BlockFlower flower;
    public static ItemFlowerGE flowerItem;
    public static ItemFlowerGE seed;
    public static ItemFlowerGE pollen;
    public static IBreedingSystem flowerBreedingSystem;
    
    public ModuleFlowers() {
        super("botany", "botany.gardening");
    }
    
    public void setupAPI() {
        BotanyAPI.flowerFactory = new FlowerFactory();
        AlleleManager.alleleRegistry.registerSpeciesRoot((ISpeciesRoot)BotanyCore.getFlowerRoot());
    }
    
    public void registerItemsAndBlocks() {
        AlleleManager.alleleRegistry.registerAllele((IAllele)ModuleFlowers.alleleEffectNone, new IChromosomeType[0]);
        FlowerColorMutations.registerFlowerColorMutations();
        FlowerDefinition.preInitFlowers();
        final IBackpackInterface backpackInterface = BackpackManager.backpackInterface;
        if (ForestryAPI.moduleManager.isModuleEnabled("forestry", "backpacks")) {
            final Predicate<ItemStack> filter = BackpackManager.backpackInterface.createNaturalistBackpackFilter("rootFlowers");
            final BackpackDefinition definition = new BackpackDefinition(new Color(16181310), Color.WHITE, (Predicate)filter);
            BackpackManager.backpackInterface.registerBackpackDefinition("botanist", (IBackpackDefinition)definition);
            ModuleFlowers.botanistBackpack = ((Item)backpackInterface.createNaturalistBackpack("botanist", (ISpeciesRoot)BotanyAPI.flowerRoot).setRegistryName("botanist_bag")).func_77655_b("botany.botanist_bag");
            Botany.proxy.registerItem(ModuleFlowers.botanistBackpack);
            ModuleFlowers.botanistBackpack.func_77637_a(CreativeTabBotany.INSTANCE);
        }
        else {
            ModuleFlowers.botanistBackpack = null;
        }
        ModuleFlowers.flower = new BlockFlower();
        ModuleFlowers.flowerItem = new ItemFlowerGE("itemFlower", EnumFlowerStage.FLOWER, "");
        ModuleFlowers.pollen = new ItemFlowerGE("pollen", EnumFlowerStage.POLLEN, "pollen");
        ModuleFlowers.seed = new ItemFlowerGE("seed", EnumFlowerStage.SEED, "germling");
        Botany.proxy.registerBlock((Block)ModuleFlowers.flower);
        Botany.proxy.registerItem(ModuleFlowers.flowerItem);
        Botany.proxy.registerItem(ModuleFlowers.pollen);
        Botany.proxy.registerItem(ModuleFlowers.seed);
        BinnieCore.getBinnieProxy().registerTileEntity(TileEntityFlower.class, new ResourceLocation("botany:tile.flower"));
    }
    
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        ModuleFlowers.flowerBreedingSystem = new FlowerBreedingSystem();
        Binnie.GENETICS.registerBreedingSystem(ModuleFlowers.flowerBreedingSystem);
    }
    
    public void doInit() {
        if (!ForestryAPI.moduleManager.isModuleEnabled("forestry", "apiculture")) {
            try {
                final Method createAlleles = ReflectionHelper.findMethod((Class)AlleleHelper.class, "createAlleles", (String)null, new Class[] { Class.class, IChromosomeType[].class });
                createAlleles.invoke(AlleleHelper.getInstance(), EnumAllele.Fertility.class, new EnumFlowerChromosome[] { EnumFlowerChromosome.FERTILITY });
                createAlleles.invoke(AlleleHelper.getInstance(), EnumAllele.Territory.class, new EnumFlowerChromosome[] { EnumFlowerChromosome.TERRITORY });
                if (!ForestryAPI.moduleManager.isModuleEnabled("forestry", "lepidopterology")) {
                    createAlleles.invoke(AlleleHelper.getInstance(), EnumAllele.Tolerance.class, new EnumFlowerChromosome[] { EnumFlowerChromosome.TEMPERATURE_TOLERANCE, EnumFlowerChromosome.HUMIDITY_TOLERANCE });
                    createAlleles.invoke(AlleleHelper.getInstance(), EnumAllele.Lifespan.class, new EnumFlowerChromosome[] { EnumFlowerChromosome.LIFESPAN });
                }
            }
            catch (final Exception e) {
                throw new IllegalStateException("Failed to find method 'createAlleles' of the " + AlleleHelper.class, e);
            }
        }
        FlowerColorMutations.registerFlowerColorAlleles();
        FlowerDefinition.initFlowers();
        final RecipeUtil recipeUtil = new RecipeUtil("botany");
        if (FlowerManager.flowerRegistry != null) {
            FlowerManager.flowerRegistry.registerAcceptableFlower((Block)ModuleFlowers.flower, new String[] { "flowersVanilla" });
        }
        recipeUtil.addRecipe("botanist_backpack", ModuleFlowers.botanistBackpack, "X#X", "VYZ", "X#X", '#', Blocks.field_150325_L, 'X', Items.field_151007_F, 'V', ModuleGardening.soilMeter, 'Z', "toolTrowel", 'Y', "chestWood");
    }
    
    @SubscribeEvent
    public void onShearFlower(final PlayerInteractEvent.RightClickBlock event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (player == null) {
            return;
        }
        final ItemStack heldItem = player.func_184614_ca();
        if (heldItem.func_190926_b()) {
            return;
        }
        final TileEntity tile = event.getWorld().func_175625_s(event.getPos());
        if (!(tile instanceof TileEntityFlower)) {
            return;
        }
        final TileEntityFlower flower = (TileEntityFlower)tile;
        if (heldItem.func_77973_b() == Items.field_151097_aZ) {
            if (flower.onShear()) {
                heldItem.func_77972_a(1, (EntityLivingBase)player);
            }
        }
        else if (heldItem.func_77973_b() == ModuleFlowers.pollen) {
            final IFlower pollen = BotanyCore.getFlowerRoot().getMember(heldItem);
            if (pollen != null && flower.canMateWith((IIndividual)pollen)) {
                flower.mateWith((IIndividual)pollen);
                if (!player.field_71075_bZ.field_75098_d) {
                    heldItem.func_190918_g(1);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void plantVanilla(final BlockEvent.PlaceEvent event) {
        final World world = event.getWorld();
        final BlockPos pos = event.getPos();
        final Block block = world.func_180495_p(pos.func_177977_b()).func_177230_c();
        if (!BotanyCore.getGardening().isSoil(block)) {
            return;
        }
        final EntityPlayer player = event.getPlayer();
        final ItemStack heldItem = player.func_184586_b(event.getHand());
        final IFlowerRoot flowerRoot = BotanyCore.getFlowerRoot();
        final IFlower flower = flowerRoot.getConversion(heldItem);
        if (flower != null) {
            flowerRoot.plant(world, pos, flower, player.func_146103_bH());
        }
    }
    
    @Deprecated
    public void onPlantVanilla(final PlayerInteractEvent.RightClickBlock event) {
        final BlockPos pos = event.getPos();
        final World world = event.getWorld();
        final EntityPlayer player = event.getEntityPlayer();
        final ItemStack heldItem = player.func_184614_ca();
        if (event.getWorld().field_72995_K) {
            return;
        }
        if (heldItem.func_190926_b()) {
            return;
        }
        final Block block = world.func_180495_p(pos).func_177230_c();
        int py = -1;
        if (block instanceof IBlockSoil && (world.func_175623_d(pos.func_177984_a()) || block.func_176200_f((IBlockAccess)world, pos))) {
            py = 1;
        }
        if (py < 0) {
            return;
        }
        final IFlowerRoot flowerRoot = BotanyCore.getFlowerRoot();
        final IFlower flower = flowerRoot.getConversion(heldItem);
        if (flower != null && flowerRoot.plant(world, pos.func_177982_a(0, py, 0), flower, player.func_146103_bH()) && !player.field_71075_bZ.field_75098_d) {
            heldItem.func_190918_g(1);
        }
    }
    
    @SubscribeEvent
    public void onBonemeal(final BonemealEvent event) {
        final BlockPos pos = event.getPos();
        final TileEntityFlower tile = TileUtil.getTile((IBlockAccess)event.getWorld(), pos, TileEntityFlower.class);
        if (tile != null && tile.onBonemeal()) {
            event.setResult(Event.Result.ALLOW);
        }
    }
    
    static {
        alleleEffectNone = new AlleleEffectNone();
    }
}
