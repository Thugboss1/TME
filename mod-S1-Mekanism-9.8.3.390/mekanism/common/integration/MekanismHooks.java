// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration;

import net.minecraft.block.Block;
import appeng.api.definitions.IBlocks;
import appeng.api.definitions.IMaterials;
import appeng.api.definitions.IItems;
import mekanism.common.recipe.inputs.MachineInput;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import appeng.api.AEApi;
import mekanism.common.MekanismBlocks;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.block.states.BlockStateTransmitter;
import net.minecraft.init.Blocks;
import mekanism.common.util.StackUtils;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import li.cil.oc.api.driver.DriverBlock;
import li.cil.oc.api.Driver;
import mekanism.common.integration.computer.OCDriver;
import dan200.computercraft.api.peripheral.IPeripheralProvider;
import dan200.computercraft.api.ComputerCraftAPI;
import mekanism.common.integration.computer.CCPeripheral;
import net.minecraftforge.fml.common.Optional;
import java.util.List;
import java.util.Iterator;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.Resource;
import mekanism.common.MekanismItems;
import java.util.Collection;
import mekanism.common.OreDictCache;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.RecipeHandler;
import ic2.api.recipe.IRecipeInput;
import ic2.api.recipe.MachineRecipe;
import ic2.api.recipe.Recipes;
import mekanism.common.integration.wrenches.Wrenches;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import mekanism.common.Mekanism;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fml.common.Loader;

public final class MekanismHooks
{
    public static final String COFH_API_MOD_ID = "cofhapi";
    public static final String IC2_MOD_ID = "ic2";
    public static final String COMPUTERCRAFT_MOD_ID = "computercraft";
    public static final String APPLIED_ENERGISTICS_2_MOD_ID = "appliedenergistics2";
    public static final String TESLA_MOD_ID = "tesla";
    public static final String MCMULTIPART_MOD_ID = "mcmultipart";
    public static final String REDSTONEFLUX_MOD_ID = "redstoneflux";
    public static final String METALLURGY_MOD_ID = "metallurgy";
    public static final String OPENCOMPUTERS_MOD_ID = "opencomputers";
    public static final String GALACTICRAFT_MOD_ID = "Galacticraft API";
    public static final String WAILA_MOD_ID = "Waila";
    public static final String TOP_MOD_ID = "theoneprobe";
    public static final String BUILDCRAFT_MOD_ID = "buildcraftcore";
    public static final String CYCLIC_MOD_ID = "cyclicmagic";
    public static final String MYSTICALAGRICULTURE_MOD_ID = "mysticalagriculture";
    public static final String CRAFTTWEAKER_MOD_ID = "crafttweaker";
    public boolean AE2Loaded;
    public boolean BuildCraftLoaded;
    public boolean CCLoaded;
    public boolean CraftTweakerLoaded;
    public boolean CyclicLoaded;
    public boolean IC2Loaded;
    public boolean MALoaded;
    public boolean MCMPLoaded;
    public boolean MetallurgyLoaded;
    public boolean OCLoaded;
    public boolean RFLoaded;
    public boolean TeslaLoaded;
    
    public MekanismHooks() {
        this.AE2Loaded = false;
        this.BuildCraftLoaded = false;
        this.CCLoaded = false;
        this.CraftTweakerLoaded = false;
        this.CyclicLoaded = false;
        this.IC2Loaded = false;
        this.MALoaded = false;
        this.MCMPLoaded = false;
        this.MetallurgyLoaded = false;
        this.OCLoaded = false;
        this.RFLoaded = false;
        this.TeslaLoaded = false;
    }
    
    public void hookPreInit() {
        this.AE2Loaded = Loader.isModLoaded("appliedenergistics2");
        this.BuildCraftLoaded = Loader.isModLoaded("buildcraftcore");
        this.CCLoaded = Loader.isModLoaded("computercraft");
        this.CraftTweakerLoaded = Loader.isModLoaded("crafttweaker");
        this.CyclicLoaded = Loader.isModLoaded("cyclicmagic");
        this.IC2Loaded = Loader.isModLoaded("ic2");
        this.MCMPLoaded = Loader.isModLoaded("mcmultipart");
        this.MetallurgyLoaded = Loader.isModLoaded("metallurgy");
        this.MALoaded = Loader.isModLoaded("mysticalagriculture");
        this.OCLoaded = Loader.isModLoaded("opencomputers");
        this.RFLoaded = Loader.isModLoaded("redstoneflux");
        this.TeslaLoaded = Loader.isModLoaded("tesla");
    }
    
    public void hookInit() {
        FMLInterModComms.sendMessage("Waila", "register", "mekanism.common.integration.WailaDataProvider.register");
        FMLInterModComms.sendFunctionMessage("theoneprobe", "getTheOneProbe", "mekanism.common.integration.TOPProvider");
        if (this.OCLoaded) {
            this.loadOCDrivers();
        }
        if (this.AE2Loaded) {
            this.registerAE2P2P();
        }
    }
    
    public void hookPostInit() {
        if (this.IC2Loaded) {
            this.hookIC2Recipes();
            Mekanism.logger.info("Hooked into IC2 successfully.");
        }
        if (this.AE2Loaded) {
            this.registerAE2Recipes();
            Mekanism.logger.info("Hooked into AE2 successfully.");
        }
        if (this.CCLoaded) {
            this.loadCCPeripheralProviders();
            Mekanism.logger.info("Hooked into Computer Craft successfully.");
        }
        if (this.CyclicLoaded) {
            this.registerCyclicRecipes();
            Mekanism.logger.info("Hooked into Cyclic successfully.");
        }
        if (this.MetallurgyLoaded) {
            this.addMetallurgy();
            Mekanism.logger.info("Hooked into Metallurgy successfully.");
        }
        if (this.MALoaded) {
            this.registerMysticalAgricultureRecipes();
        }
        if (this.CraftTweakerLoaded) {
            CrafttweakerIntegration.registerCommands();
            CrafttweakerIntegration.applyRecipeChanges();
        }
        Wrenches.initialise();
    }
    
    @Optional.Method(modid = "ic2")
    private void hookIC2Recipes() {
        for (final MachineRecipe<IRecipeInput, Collection<ItemStack>> entry : Recipes.macerator.getRecipes()) {
            if (!((IRecipeInput)entry.getInput()).getInputs().isEmpty() && !RecipeHandler.Recipe.CRUSHER.containsRecipe(((IRecipeInput)entry.getInput()).getInputs().get(0))) {
                final List<String> names = OreDictCache.getOreDictName(((IRecipeInput)entry.getInput()).getInputs().get(0));
                for (final String name : names) {
                    if (name.startsWith("ingot") || name.startsWith("crystal")) {
                        RecipeHandler.addCrusherRecipe(((IRecipeInput)entry.getInput()).getInputs().get(0), ((Collection)entry.getOutput()).iterator().next());
                        break;
                    }
                }
            }
        }
        try {
            Recipes.macerator.addRecipe(Recipes.inputFactory.forOreDict("oreOsmium"), (NBTTagCompound)null, false, new ItemStack[] { new ItemStack(MekanismItems.Dust, 2, Resource.OSMIUM.ordinal()) });
        }
        catch (final Exception ex) {}
        try {
            Recipes.macerator.addRecipe(Recipes.inputFactory.forOreDict("ingotOsmium"), (NBTTagCompound)null, false, new ItemStack[] { new ItemStack(MekanismItems.Dust, 1, Resource.OSMIUM.ordinal()) });
            Recipes.macerator.addRecipe(Recipes.inputFactory.forOreDict("ingotRefinedObsidian"), (NBTTagCompound)null, false, new ItemStack[] { new ItemStack(MekanismItems.OtherDust, 1, 5) });
            Recipes.macerator.addRecipe(Recipes.inputFactory.forOreDict("ingotRefinedGlowstone"), (NBTTagCompound)null, false, new ItemStack[] { new ItemStack(Items.field_151114_aO) });
            Recipes.macerator.addRecipe(Recipes.inputFactory.forOreDict("ingotSteel"), (NBTTagCompound)null, false, new ItemStack[] { new ItemStack(MekanismItems.OtherDust, 1, 1) });
        }
        catch (final Exception ex2) {}
        try {
            for (final Resource resource : Resource.values()) {
                Recipes.macerator.addRecipe(Recipes.inputFactory.forOreDict("clump" + resource.getName()), (NBTTagCompound)null, false, new ItemStack[] { new ItemStack(MekanismItems.DirtyDust, 1, resource.ordinal()) });
            }
        }
        catch (final Exception ex3) {}
    }
    
    @Optional.Method(modid = "computercraft")
    private void loadCCPeripheralProviders() {
        try {
            ComputerCraftAPI.registerPeripheralProvider((IPeripheralProvider)new CCPeripheral.CCPeripheralProvider());
        }
        catch (final Exception ex) {}
    }
    
    @Optional.Method(modid = "opencomputers")
    private void loadOCDrivers() {
        try {
            Driver.add((DriverBlock)new OCDriver());
        }
        catch (final Exception ex) {}
    }
    
    private void registerCyclicCombinerOreRecipe(final String ore, final int quantity, final ItemStack extra, final String outputName) {
        final Item outputItem = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("cyclicmagic", outputName));
        if (outputItem != null) {
            for (final ItemStack stack : OreDictionary.getOres(ore, false)) {
                RecipeHandler.addCombinerRecipe(StackUtils.size(stack, quantity), extra, new ItemStack(outputItem));
            }
        }
    }
    
    private void registerCyclicCombinerRecipe(final ItemStack input, final ItemStack extra, final String outputName) {
        final Item outputItem = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("cyclicmagic", outputName));
        if (outputItem != null) {
            RecipeHandler.addCombinerRecipe(input, extra, new ItemStack(outputItem));
        }
    }
    
    private void registerCyclicRecipes() {
        final ItemStack netherrack = new ItemStack(Item.func_150898_a(Blocks.field_150424_aL));
        this.registerCyclicCombinerRecipe(new ItemStack(Items.field_151137_ax, 3), netherrack, "nether_redstone_ore");
        this.registerCyclicCombinerOreRecipe("dustIron", 8, netherrack, "nether_iron_ore");
        this.registerCyclicCombinerOreRecipe("dustGold", 8, netherrack, "nether_gold_ore");
        this.registerCyclicCombinerRecipe(new ItemStack(Items.field_151044_h, 3), netherrack, "nether_coal_ore");
        this.registerCyclicCombinerRecipe(new ItemStack(Items.field_151100_aR, 5, 4), netherrack, "nether_lapis_ore");
        this.registerCyclicCombinerRecipe(new ItemStack(Items.field_151166_bC, 3), netherrack, "nether_emerald_ore");
        this.registerCyclicCombinerOreRecipe("dustDiamond", 3, netherrack, "nether_diamond_ore");
        final ItemStack end_stone = new ItemStack(Item.func_150898_a(Blocks.field_150377_bs));
        this.registerCyclicCombinerRecipe(new ItemStack(Items.field_151137_ax, 3), end_stone, "end_redstone_ore");
        this.registerCyclicCombinerRecipe(new ItemStack(Items.field_151044_h, 3), end_stone, "end_coal_ore");
        this.registerCyclicCombinerRecipe(new ItemStack(Items.field_151100_aR, 5, 4), end_stone, "end_lapis_ore");
        this.registerCyclicCombinerRecipe(new ItemStack(Items.field_151166_bC, 3), end_stone, "end_emerald_ore");
        this.registerCyclicCombinerOreRecipe("dustDiamond", 3, end_stone, "end_diamond_ore");
        this.registerCyclicCombinerOreRecipe("dustGold", 8, end_stone, "end_gold_ore");
        this.registerCyclicCombinerOreRecipe("dustIron", 8, end_stone, "end_iron_ore");
    }
    
    private void registerAE2P2P() {
        for (final BlockStateTransmitter.TransmitterType type : BlockStateTransmitter.TransmitterType.values()) {
            if (type.getTransmission().equals(TransmissionType.ITEM)) {
                FMLInterModComms.sendMessage("appliedenergistics2", "add-p2p-attunement-item", new ItemStack(MekanismBlocks.Transmitter, 1, type.ordinal()));
            }
            else if (type.getTransmission().equals(TransmissionType.FLUID)) {
                FMLInterModComms.sendMessage("appliedenergistics2", "add-p2p-attunement-fluid", new ItemStack(MekanismBlocks.Transmitter, 1, type.ordinal()));
            }
            else if (type.getTransmission().equals(TransmissionType.ENERGY)) {
                FMLInterModComms.sendMessage("appliedenergistics2", "add-p2p-attunement-fe-power", new ItemStack(MekanismBlocks.Transmitter, 1, type.ordinal()));
            }
        }
    }
    
    private void registerAE2Recipes() {
        try {
            final IItems itemApi = AEApi.instance().definitions().items();
            final IMaterials materialsApi = AEApi.instance().definitions().materials();
            final IBlocks blocksApi = AEApi.instance().definitions().blocks();
            final java.util.Optional<ItemStack> certusCrystal = materialsApi.certusQuartzCrystal().maybeStack(1);
            final java.util.Optional<ItemStack> certusDust = materialsApi.certusQuartzDust().maybeStack(1);
            final java.util.Optional<ItemStack> pureCertus = materialsApi.purifiedCertusQuartzCrystal().maybeStack(1);
            final java.util.Optional<ItemStack> chargedCrystal = materialsApi.certusQuartzCrystalCharged().maybeStack(1);
            final java.util.Optional<ItemStack> fluixCrystal = materialsApi.fluixCrystal().maybeStack(1);
            final java.util.Optional<ItemStack> pureFluix = materialsApi.purifiedFluixCrystal().maybeStack(1);
            final java.util.Optional<ItemStack> fluixDust = materialsApi.fluixDust().maybeStack(1);
            final java.util.Optional<ItemStack> certusOre = blocksApi.quartzOre().maybeStack(1);
            final java.util.Optional<ItemStack> chargedOre = blocksApi.quartzOreCharged().maybeStack(1);
            final java.util.Optional<Item> crystalSeed = itemApi.crystalSeed().maybeItem();
            final java.util.Optional<ItemStack> pureNether = materialsApi.purifiedNetherQuartzCrystal().maybeStack(1);
            if (certusCrystal.isPresent() && certusDust.isPresent()) {
                RecipeHandler.addCrusherRecipe(certusCrystal.get().func_77946_l(), certusDust.get().func_77946_l());
            }
            if (chargedCrystal.isPresent() && certusDust.isPresent()) {
                RecipeHandler.addCrusherRecipe(chargedCrystal.get().func_77946_l(), certusDust.get().func_77946_l());
            }
            if (fluixCrystal.isPresent() && fluixDust.isPresent()) {
                RecipeHandler.addCrusherRecipe(fluixCrystal.get().func_77946_l(), fluixDust.get().func_77946_l());
            }
            if (certusOre.isPresent() && certusCrystal.isPresent()) {
                final ItemStack crystalOut = certusCrystal.get().func_77946_l();
                crystalOut.func_190920_e(4);
                RecipeHandler.addEnrichmentChamberRecipe(certusOre.get().func_77946_l(), crystalOut);
            }
            if (chargedOre.isPresent() && chargedCrystal.isPresent()) {
                final ItemStack crystalOut = chargedCrystal.get().func_77946_l();
                crystalOut.func_190920_e(4);
                RecipeHandler.addEnrichmentChamberRecipe(chargedOre.get().func_77946_l(), crystalOut);
            }
            if (certusDust.isPresent() && pureCertus.isPresent()) {
                final ItemStack crystalOut = pureCertus.get().func_77946_l();
                RecipeHandler.addEnrichmentChamberRecipe(certusDust.get().func_77946_l(), crystalOut);
            }
            if (fluixDust.isPresent() && pureFluix.isPresent()) {
                final ItemStack crystalOut = pureFluix.get().func_77946_l();
                RecipeHandler.addEnrichmentChamberRecipe(fluixDust.get().func_77946_l(), crystalOut);
            }
            if (fluixCrystal.isPresent() && pureFluix.isPresent()) {
                RecipeHandler.addEnrichmentChamberRecipe(fluixCrystal.get().func_77946_l(), pureFluix.get().func_77946_l());
            }
            if (certusCrystal.isPresent() && pureCertus.isPresent()) {
                RecipeHandler.addEnrichmentChamberRecipe(certusCrystal.get().func_77946_l(), pureCertus.get().func_77946_l());
            }
            if (crystalSeed.isPresent()) {
                final NonNullList<ItemStack> seeds = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                crystalSeed.get().func_150895_a(CreativeTabs.field_78027_g, (NonNullList)seeds);
                MachineInput.addCustomItemMatcher(crystalSeed.get().getClass(), (def, test) -> def.func_77973_b() == test.func_77973_b() && def.func_77960_j() == test.func_77960_j());
                for (final ItemStack stack : seeds) {
                    final String unloc = crystalSeed.get().func_77667_c(stack);
                    if (unloc.endsWith("certus") && pureCertus.isPresent()) {
                        RecipeHandler.addEnrichmentChamberRecipe(stack, pureCertus.get().func_77946_l());
                    }
                    else if (unloc.endsWith("nether") && pureNether.isPresent()) {
                        RecipeHandler.addEnrichmentChamberRecipe(stack, pureNether.get().func_77946_l());
                    }
                    else {
                        if (!unloc.endsWith("fluix") || !pureFluix.isPresent()) {
                            continue;
                        }
                        RecipeHandler.addEnrichmentChamberRecipe(stack, pureFluix.get().func_77946_l());
                    }
                }
            }
        }
        catch (final Exception e) {
            Mekanism.logger.error("Something went wrong with ae2 integration", (Throwable)e);
        }
        catch (final IncompatibleClassChangeError e2) {
            Mekanism.logger.error("AE2 api has changed unexpectedly", (Throwable)e2);
        }
    }
    
    private void addMetallurgy() {
        OreDictManager.addStandardOredictMetal("Adamantine");
        OreDictManager.addStandardOredictMetal("Alduorite");
        OreDictManager.addStandardOredictMetal("Angmallen");
        OreDictManager.addStandardOredictMetal("AstralSilver");
        OreDictManager.addStandardOredictMetal("Atlarus");
        OreDictManager.addStandardOredictMetal("Amordrine");
        OreDictManager.addStandardOredictMetal("BlackSteel");
        OreDictManager.addStandardOredictMetal("Brass");
        OreDictManager.addStandardOredictMetal("Bronze");
        OreDictManager.addStandardOredictMetal("Carmot");
        OreDictManager.addStandardOredictMetal("Celenegil");
        OreDictManager.addStandardOredictMetal("Ceruclase");
        OreDictManager.addStandardOredictMetal("DamascusSteel");
        OreDictManager.addStandardOredictMetal("DeepIron");
        OreDictManager.addStandardOredictMetal("Desichalkos");
        OreDictManager.addStandardOredictMetal("Electrum");
        OreDictManager.addStandardOredictMetal("Eximite");
        OreDictManager.addStandardOredictMetal("Haderoth");
        OreDictManager.addStandardOredictMetal("Hepatizon");
        OreDictManager.addStandardOredictMetal("Ignatius");
        OreDictManager.addStandardOredictMetal("Infuscolium");
        OreDictManager.addStandardOredictMetal("Inolashite");
        OreDictManager.addStandardOredictMetal("Kalendrite");
        OreDictManager.addStandardOredictMetal("Lemurite");
        OreDictManager.addStandardOredictMetal("Manganese");
        OreDictManager.addStandardOredictMetal("Meutoite");
        OreDictManager.addStandardOredictMetal("Midasium");
        OreDictManager.addStandardOredictMetal("Orichalcum");
        OreDictManager.addStandardOredictMetal("Oureclase");
        OreDictManager.addStandardOredictMetal("Prometheum");
        OreDictManager.addStandardOredictMetal("Quicksilver");
        OreDictManager.addStandardOredictMetal("Rubracium");
        OreDictManager.addStandardOredictMetal("Sanguinite");
        OreDictManager.addStandardOredictMetal("ShadowIron");
        OreDictManager.addStandardOredictMetal("ShadowSteel");
        OreDictManager.addStandardOredictMetal("Tartarite");
        OreDictManager.addStandardOredictMetal("Vulcanite");
        OreDictManager.addStandardOredictMetal("Vyroxeres");
        OreDictManager.addStandardOredictMetal("Zinc");
    }
    
    private void registerMARecipeSet(final MAOre ore, final MAOreType type) {
        final String oreName = type.orePrefix + ore.name().toLowerCase() + "_ore";
        final Item oreItem = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("mysticalagriculture", oreName));
        final Item dropItem = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation("mysticalagriculture", ore.itemName));
        if (oreItem != null && dropItem != null) {
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(oreItem), new ItemStack(dropItem, type.quantity, ore.itemMeta));
            RecipeHandler.addCombinerRecipe(new ItemStack(dropItem, type.quantity + 2, ore.itemMeta), new ItemStack(type.baseBlock), new ItemStack(oreItem));
        }
    }
    
    private void registerMysticalAgricultureRecipes() {
        this.registerMARecipeSet(MAOre.INFERIUM, MAOreType.OVERWORLD);
        this.registerMARecipeSet(MAOre.INFERIUM, MAOreType.NETHER);
        this.registerMARecipeSet(MAOre.INFERIUM, MAOreType.END);
        this.registerMARecipeSet(MAOre.PROSPERITY, MAOreType.OVERWORLD);
        this.registerMARecipeSet(MAOre.PROSPERITY, MAOreType.NETHER);
        this.registerMARecipeSet(MAOre.PROSPERITY, MAOreType.END);
    }
    
    private enum MAOre
    {
        INFERIUM("crafting", 0), 
        PROSPERITY("crafting", 5);
        
        private final String itemName;
        private final int itemMeta;
        
        private MAOre(final String name, final int meta) {
            this.itemName = name;
            this.itemMeta = meta;
        }
    }
    
    private enum MAOreType
    {
        OVERWORLD("", Blocks.field_150347_e, 4), 
        NETHER("nether_", Blocks.field_150424_aL, 6), 
        END("end_", Blocks.field_150377_bs, 8);
        
        private final String orePrefix;
        private final Block baseBlock;
        private final int quantity;
        
        private MAOreType(final String prefix, final Block base, final int quantity) {
            this.orePrefix = prefix;
            this.baseBlock = base;
            this.quantity = quantity;
        }
    }
}
