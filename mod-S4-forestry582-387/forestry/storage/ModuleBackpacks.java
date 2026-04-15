// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage;

import java.util.Set;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.api.recipes.RecipeManagers;
import forestry.core.recipes.RecipeUtil;
import forestry.lepidopterology.blocks.BlockRegistryLepidopterology;
import forestry.lepidopterology.ModuleLepidopterology;
import forestry.core.IResupplyHandler;
import forestry.core.IPickupHandler;
import forestry.core.utils.IMCUtil;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.common.config.Property;
import forestry.core.utils.Log;
import net.minecraftforge.oredict.OreDictionary;
import forestry.core.utils.Translator;
import java.util.Collections;
import forestry.api.storage.IBackpackFilterConfigurable;
import forestry.core.utils.ItemStackUtil;
import java.util.ArrayList;
import forestry.apiculture.blocks.BlockRegistryApiculture;
import forestry.core.items.ItemRegistryCore;
import java.util.Collection;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import forestry.core.ModuleCore;
import java.util.Iterator;
import forestry.core.config.LocalizedConfiguration;
import java.io.File;
import forestry.Forestry;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import forestry.api.storage.IBackpackDefinition;
import java.awt.Color;
import forestry.modules.ModuleHelper;
import forestry.api.storage.BackpackManager;
import forestry.api.storage.StorageManager;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import forestry.storage.items.ItemRegistryBackpacks;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(moduleID = "backpacks", containerID = "forestry", name = "Backpack", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.backpacks.description", lootTable = "storage")
public class ModuleBackpacks extends BlankForestryModule
{
    private static final String CONFIG_CATEGORY = "backpacks";
    @Nullable
    private static ItemRegistryBackpacks items;
    private final Map<String, List<String>> backpackAcceptedOreDictRegexpDefaults;
    private final Map<String, List<String>> backpackRejectedOreDictRegexpDefaults;
    private final Map<String, List<String>> backpackAcceptedItemDefaults;
    private final Map<String, List<String>> backpackRejectedItemDefaults;
    private final List<String> forestryBackpackUids;
    
    public ModuleBackpacks() {
        this.backpackAcceptedOreDictRegexpDefaults = new HashMap<String, List<String>>();
        this.backpackRejectedOreDictRegexpDefaults = new HashMap<String, List<String>>();
        this.backpackAcceptedItemDefaults = new HashMap<String, List<String>>();
        this.backpackRejectedItemDefaults = new HashMap<String, List<String>>();
        this.forestryBackpackUids = Arrays.asList("forestry.miner", "forestry.digger", "forestry.forester", "forestry.hunter", "forestry.adventurer", "forestry.builder");
    }
    
    public static ItemRegistryBackpacks getItems() {
        Preconditions.checkNotNull((Object)ModuleBackpacks.items);
        return ModuleBackpacks.items;
    }
    
    @Override
    public void setupAPI() {
        StorageManager.crateRegistry = new CrateRegistry();
        BackpackManager.backpackInterface = new BackpackInterface();
        if (ModuleHelper.isEnabled("apiculture")) {
            final Predicate<ItemStack> filter = BackpackManager.backpackInterface.createNaturalistBackpackFilter("rootBees");
            final BackpackDefinition definition = new BackpackDefinition(new Color(12882493), Color.WHITE, filter);
            BackpackManager.backpackInterface.registerBackpackDefinition("apiarist", definition);
        }
        if (ModuleHelper.isEnabled("lepidopterology")) {
            final Predicate<ItemStack> filter = BackpackManager.backpackInterface.createNaturalistBackpackFilter("rootButterflies");
            final BackpackDefinition definition = new BackpackDefinition(new Color(10050353), Color.WHITE, filter);
            BackpackManager.backpackInterface.registerBackpackDefinition("lepidopterist", definition);
        }
        BackpackDefinition definition = new BackpackDefinition(new Color(3545213), Color.WHITE);
        BackpackManager.backpackInterface.registerBackpackDefinition("forestry.miner", definition);
        definition = new BackpackDefinition(new Color(3554501), Color.WHITE);
        BackpackManager.backpackInterface.registerBackpackDefinition("forestry.digger", definition);
        definition = new BackpackDefinition(new Color(3437607), Color.WHITE);
        BackpackManager.backpackInterface.registerBackpackDefinition("forestry.forester", definition);
        definition = new BackpackDefinition(new Color(4268565), Color.WHITE);
        BackpackManager.backpackInterface.registerBackpackDefinition("forestry.hunter", definition);
        definition = new BackpackDefinition(new Color(8370370), Color.WHITE);
        BackpackManager.backpackInterface.registerBackpackDefinition("forestry.adventurer", definition);
        definition = new BackpackDefinition(new Color(14498362), Color.WHITE);
        BackpackManager.backpackInterface.registerBackpackDefinition("forestry.builder", definition);
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleBackpacks.items = new ItemRegistryBackpacks();
    }
    
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public void postInit() {
        final String newConfig = "backpacks.cfg";
        final File configFile = new File(Forestry.instance.getConfigFolder(), "backpacks.cfg");
        LocalizedConfiguration config = new LocalizedConfiguration(configFile, "2.0.0");
        if (!config.getDefinedConfigVersion().equals(config.getLoadedConfigVersion())) {
            final boolean deleted = configFile.delete();
            if (deleted) {
                config = new LocalizedConfiguration(configFile, "2.0.0");
            }
        }
        this.setDefaultsForConfig();
        for (final String backpackUid : this.forestryBackpackUids) {
            this.handleBackpackConfig(config, backpackUid);
        }
        config.save();
    }
    
    private void setDefaultsForConfig() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        this.backpackAcceptedOreDictRegexpDefaults.put("forestry.miner", Arrays.asList("obsidian", "ore[A-Z].*", "dust[A-Z].*", "gem[A-Z].*", "ingot[A-Z].*", "nugget[A-Z].*", "crushed[A-Z].*", "cluster[A-Z].*", "denseore[A-Z].*"));
        this.backpackAcceptedOreDictRegexpDefaults.put("forestry.digger", Arrays.asList("cobblestone", "dirt", "gravel", "netherrack", "stone", "stone[A-Z].*", "sand"));
        this.backpackAcceptedOreDictRegexpDefaults.put("forestry.hunter", Arrays.asList("bone", "egg", "enderpearl", "feather", "fish[A-Z].*", "gunpowder", "leather", "slimeball", "string"));
        this.backpackAcceptedOreDictRegexpDefaults.put("forestry.forester", Arrays.asList("logWood", "stickWood", "woodStick", "saplingTree", "treeSapling", "vine", "sugarcane", "blockCactus", "crop[A-Z].*", "seed[A-Z].*", "tree[A-Z].*"));
        this.backpackAcceptedOreDictRegexpDefaults.put("forestry.builder", Arrays.asList("block[A-Z].*", "paneGlass[A-Z].*", "slabWood[A-Z].*", "stainedClay[A-Z].*", "stainedGlass[A-Z].*", "stone", "sandstone", "plankWood", "stairWood", "slabWood", "fenceWood", "fenceGateWood", "trapdoorWood", "glass", "paneGlass", "torch", "chest", "chest[A-Z].*", "workbench", "doorWood"));
        this.backpackAcceptedItemDefaults.put("forestry.miner", getItemStrings(Arrays.asList(new ItemStack(Blocks.field_150365_q), new ItemStack(Items.field_151044_h), coreItems.bronzePickaxe.getItemStack(), coreItems.kitPickaxe.getItemStack(), coreItems.brokenBronzePickaxe.getItemStack())));
        this.backpackAcceptedItemDefaults.put("forestry.digger", getItemStrings(Arrays.asList(new ItemStack(Blocks.field_150346_d, 1, 32767), new ItemStack(Items.field_151145_ak), new ItemStack(Blocks.field_150322_A, 1, 0), new ItemStack(Items.field_151119_aD), new ItemStack(Items.field_151126_ay), new ItemStack(Blocks.field_150425_aM), coreItems.bronzeShovel.getItemStack(), coreItems.kitShovel.getItemStack(), coreItems.brokenBronzeShovel.getItemStack())));
        this.backpackAcceptedItemDefaults.put("forestry.forester", getItemStrings(Arrays.asList(new ItemStack((Block)Blocks.field_150337_Q), new ItemStack((Block)Blocks.field_150338_P), new ItemStack((Block)Blocks.field_150328_O, 1, 32767), new ItemStack((Block)Blocks.field_150327_N), new ItemStack((Block)Blocks.field_150329_H, 1, 32767), new ItemStack((Block)Blocks.field_150398_cm, 1, 32767), new ItemStack(Blocks.field_150423_aK), new ItemStack(Blocks.field_150440_ba), new ItemStack(Items.field_151153_ao), new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151014_N), new ItemStack(Items.field_151080_bb), new ItemStack(Items.field_151081_bc), new ItemStack(Items.field_185163_cU), new ItemStack(Items.field_185164_cV), new ItemStack(Items.field_185161_cS), new ItemStack(Items.field_151034_e))));
        this.backpackAcceptedItemDefaults.put("forestry.hunter", getItemStrings(Arrays.asList(new ItemStack(Items.field_151065_br), new ItemStack(Items.field_151072_bj), new ItemStack(Items.field_151078_bh), new ItemStack(Items.field_151144_bL, 1, 32767), new ItemStack(Items.field_151073_bk), new ItemStack(Items.field_151074_bl), new ItemStack(Items.field_151032_g), new ItemStack(Items.field_185166_h), new ItemStack(Items.field_185167_i), new ItemStack(Items.field_151147_al), new ItemStack(Items.field_151157_am), new ItemStack(Items.field_151082_bd), new ItemStack(Items.field_151083_be), new ItemStack(Items.field_151076_bf), new ItemStack(Items.field_151077_bg), new ItemStack(Items.field_179561_bm), new ItemStack(Items.field_179557_bn), new ItemStack(Items.field_179558_bo), new ItemStack(Items.field_179559_bp), new ItemStack(Items.field_179556_br), new ItemStack(Items.field_179555_bs), new ItemStack(Items.field_151070_bp), new ItemStack(Items.field_151071_bq), new ItemStack(Items.field_151100_aR, 1, 0), new ItemStack(Blocks.field_150407_cf), new ItemStack(Blocks.field_150325_L, 1, 32767), new ItemStack(Items.field_151061_bv), new ItemStack(Items.field_151064_bs), new ItemStack(Items.field_151060_bw), new ItemStack(Items.field_151115_aP, 1, 32767), new ItemStack(Items.field_179566_aV, 1, 32767), new ItemStack(Items.field_151058_ca), new ItemStack((Item)Items.field_151112_aM), new ItemStack(Items.field_151057_cb), new ItemStack(Items.field_151141_av), new ItemStack(Items.field_151125_bZ), new ItemStack(Items.field_151136_bY), new ItemStack(Items.field_151138_bX))));
        this.backpackAcceptedItemDefaults.put("forestry.builder", getItemStrings(Arrays.asList(new ItemStack(Blocks.field_150429_aA), new ItemStack(Blocks.field_150379_bu), new ItemStack(Blocks.field_180398_cJ), new ItemStack(Blocks.field_185764_cQ), new ItemStack(Blocks.field_150417_aV, 1, 32767), new ItemStack(Blocks.field_150336_V), new ItemStack(Blocks.field_150435_aG), new ItemStack(Blocks.field_150405_ch, 1, 32767), new ItemStack(Blocks.field_150406_ce, 1, 32767), new ItemStack(Blocks.field_150403_cj), new ItemStack(Blocks.field_150385_bj), new ItemStack(Blocks.field_150386_bk), new ItemStack(Blocks.field_150462_ai), new ItemStack(Blocks.field_150460_al), new ItemStack(Blocks.field_150442_at), new ItemStack(Blocks.field_150367_z), new ItemStack(Blocks.field_150409_cd), new ItemStack(Blocks.field_150468_ap), new ItemStack(Blocks.field_150411_aY), new ItemStack(Blocks.field_150371_ca, 1, 32767), new ItemStack(Blocks.field_150370_cb), new ItemStack(Blocks.field_150372_bz), new ItemStack(Blocks.field_180396_cN), new ItemStack(Blocks.field_150463_bK, 1, 32767), new ItemStack(Blocks.field_150430_aB), new ItemStack(Blocks.field_150471_bO), new ItemStack((Block)Blocks.field_150333_U, 1, 32767), new ItemStack((Block)Blocks.field_180389_cP, 1, 32767), new ItemStack((Block)Blocks.field_150376_bx, 1, 32767), new ItemStack(Blocks.field_185767_cT), new ItemStack(Blocks.field_185768_cU), new ItemStack(Blocks.field_185769_cV), new ItemStack((Block)Blocks.field_185771_cX), new ItemStack(Blocks.field_185772_cY), new ItemStack(Blocks.field_150404_cg, 1, 32767), new ItemStack(Blocks.field_180400_cw), new ItemStack(Blocks.field_150456_au), new ItemStack(Blocks.field_150452_aw), new ItemStack(Blocks.field_150445_bS), new ItemStack(Blocks.field_150443_bT), new ItemStack(Items.field_151155_ap), new ItemStack(Items.field_151160_bD), new ItemStack(Items.field_179572_au), new ItemStack(Items.field_179568_as), new ItemStack(Items.field_179571_av), new ItemStack(Items.field_151139_aw), new ItemStack(Items.field_179567_at), new ItemStack(Items.field_179570_aq), new ItemStack(Items.field_179569_ar))));
        if (ModuleHelper.isEnabled("apiculture")) {
            final BlockRegistryApiculture beeBlocks = ModuleApiculture.getBlocks();
            this.backpackAcceptedItemDefaults.get("forestry.builder").addAll(getItemStrings(Arrays.asList(new ItemStack((Block)beeBlocks.candle, 1, 32767), new ItemStack((Block)beeBlocks.stump, 1, 32767))));
        }
        final BackpackInterface backpackInterface = (BackpackInterface)BackpackManager.backpackInterface;
        this.backpackAcceptedItemDefaults.putAll(backpackInterface.getBackpackAcceptedItems());
    }
    
    private static List<String> getItemStrings(final List<ItemStack> itemStacks) {
        final List<String> itemStrings = new ArrayList<String>(itemStacks.size());
        for (final ItemStack itemStack : itemStacks) {
            final String itemString = ItemStackUtil.getStringForItemStack(itemStack);
            if (itemString != null) {
                itemStrings.add(itemString);
            }
        }
        return itemStrings;
    }
    
    private void handleBackpackConfig(final LocalizedConfiguration config, final String backpackUid) {
        final BackpackDefinition backpackDefinition = (BackpackDefinition)BackpackManager.backpackInterface.getBackpackDefinition(backpackUid);
        if (backpackDefinition == null) {
            return;
        }
        final Predicate<ItemStack> filter = backpackDefinition.getFilter();
        if (filter instanceof IBackpackFilterConfigurable) {
            final IBackpackFilterConfigurable backpackFilter = (IBackpackFilterConfigurable)filter;
            backpackFilter.clear();
            String[] defaultValidItems = new String[0];
            final List<String> defaultAcceptedItemNames = this.backpackAcceptedItemDefaults.get(backpackUid);
            if (defaultAcceptedItemNames != null) {
                Collections.sort(defaultAcceptedItemNames);
                defaultValidItems = defaultAcceptedItemNames.toArray(new String[defaultAcceptedItemNames.size()]);
            }
            Property backpackConf = config.get("backpacks." + backpackUid, "item.stacks.accepted", defaultValidItems);
            backpackConf.setComment(Translator.translateToLocalFormatted("for.config.backpacks.item.stacks.format", backpackUid));
            String[] backpackItemList = backpackConf.getStringList();
            List<ItemStack> backpackItems = ItemStackUtil.parseItemStackStrings(backpackItemList, 32767);
            for (final ItemStack backpackItem : backpackItems) {
                backpackFilter.acceptItem(backpackItem);
            }
            String[] defaultRejectedItems = new String[0];
            final List<String> defaultRejectedItemNames = this.backpackRejectedItemDefaults.get(backpackUid);
            if (defaultRejectedItemNames != null) {
                Collections.sort(defaultRejectedItemNames);
                defaultRejectedItems = defaultRejectedItemNames.toArray(new String[defaultRejectedItemNames.size()]);
            }
            backpackConf = config.get("backpacks." + backpackUid, "item.stacks.rejected", defaultRejectedItems);
            backpackConf.setComment(Translator.translateToLocalFormatted("for.config.backpacks.item.stacks.format", backpackUid));
            backpackItemList = backpackConf.getStringList();
            backpackItems = ItemStackUtil.parseItemStackStrings(backpackItemList, 32767);
            for (final ItemStack backpackItem : backpackItems) {
                backpackFilter.rejectItem(backpackItem);
            }
            String[] defaultOreRegexpNames = new String[0];
            List<String> defaultOreRegexpList = this.backpackAcceptedOreDictRegexpDefaults.get(backpackUid);
            if (defaultOreRegexpList != null) {
                Collections.sort(defaultOreRegexpList);
                defaultOreRegexpNames = defaultOreRegexpList.toArray(new String[defaultOreRegexpList.size()]);
            }
            backpackConf = config.get("backpacks." + backpackUid, "ore.dict.accepted", defaultOreRegexpNames);
            backpackConf.setComment(Translator.translateToLocalFormatted("for.config.backpacks.ore.dict.format", backpackUid));
            for (final String name : OreDictionary.getOreNames()) {
                if (name == null) {
                    Log.error("Found a null oreName in the ore dictionary", new Object[0]);
                }
                else {
                    for (final String regex : backpackConf.getStringList()) {
                        if (name.matches(regex)) {
                            backpackFilter.acceptOreDictName(name);
                        }
                    }
                }
            }
            defaultOreRegexpNames = new String[0];
            defaultOreRegexpList = this.backpackRejectedOreDictRegexpDefaults.get(backpackUid);
            if (defaultOreRegexpList != null) {
                Collections.sort(defaultOreRegexpList);
                defaultOreRegexpNames = defaultOreRegexpList.toArray(new String[defaultOreRegexpList.size()]);
            }
            backpackConf = config.get("backpacks." + backpackUid, "ore.dict.rejected", defaultOreRegexpNames);
            backpackConf.setComment(Translator.translateToLocalFormatted("for.config.backpacks.ore.dict.format", backpackUid));
            for (final String name : OreDictionary.getOreNames()) {
                if (name == null) {
                    Log.error("Found a null oreName in the ore dictionary", new Object[0]);
                }
                else {
                    for (final String regex : backpackConf.getStringList()) {
                        if (name.matches(regex)) {
                            backpackFilter.rejectOreDictName(name);
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public boolean processIMCMessage(final FMLInterModComms.IMCMessage message) {
        if (!message.key.equals("add-backpack-items")) {
            return false;
        }
        final String[] tokens = message.getStringValue().split("@");
        if (tokens.length != 2) {
            IMCUtil.logInvalidIMCMessage(message);
            return true;
        }
        final String backpackUid = tokens[0];
        final String itemStackStrings = tokens[1];
        final IBackpackDefinition backpackDefinition = BackpackManager.backpackInterface.getBackpackDefinition(backpackUid);
        if (backpackDefinition == null) {
            final String errorMessage = IMCUtil.getInvalidIMCMessageText(message);
            Log.error("{} For non-existent backpack {}.", errorMessage, backpackUid);
            return true;
        }
        final List<ItemStack> itemStacks = ItemStackUtil.parseItemStackStrings(itemStackStrings, 0);
        for (final ItemStack itemStack : itemStacks) {
            BackpackManager.backpackInterface.addItemToForestryBackpack(backpackUid, itemStack);
        }
        return true;
    }
    
    @Override
    public IPickupHandler getPickupHandler() {
        return new PickupHandlerStorage();
    }
    
    @Override
    public IResupplyHandler getResupplyHandler() {
        return new ResupplyHandler();
    }
    
    @Override
    public void registerRecipes() {
        final ItemRegistryBackpacks items = getItems();
        if (items.apiaristBackpack != null && ModuleHelper.isEnabled("apiculture")) {
            final BlockRegistryApiculture beeBlocks = ModuleApiculture.getBlocks();
            addBackpackRecipe("bee", items.apiaristBackpack, "stickWood", beeBlocks.beeChest);
        }
        if (items.lepidopteristBackpack != null && ModuleHelper.isEnabled("lepidopterology")) {
            final BlockRegistryLepidopterology butterflyBlocks = ModuleLepidopterology.getBlocks();
            final ItemStack chest = new ItemStack((Block)butterflyBlocks.butterflyChest);
            addBackpackRecipe("butterfly", items.lepidopteristBackpack, "stickWood", chest);
        }
        addBackpackRecipe("mining", items.minerBackpack, "ingotIron");
        addBackpackRecipe("digging", items.diggerBackpack, "stone");
        addBackpackRecipe("foresting", items.foresterBackpack, "logWood");
        addBackpackRecipe("hunting", items.hunterBackpack, Items.field_151008_G);
        addBackpackRecipe("adventuring", items.adventurerBackpack, Items.field_151103_aS);
        addBackpackRecipe("building", items.builderBackpack, Items.field_151119_aD);
        if (ModuleHelper.isEnabled("factory")) {
            addT2BackpackRecipe(items.minerBackpack, items.minerBackpackT2);
            addT2BackpackRecipe(items.diggerBackpack, items.diggerBackpackT2);
            addT2BackpackRecipe(items.foresterBackpack, items.foresterBackpackT2);
            addT2BackpackRecipe(items.hunterBackpack, items.hunterBackpackT2);
            addT2BackpackRecipe(items.adventurerBackpack, items.adventurerBackpackT2);
            addT2BackpackRecipe(items.builderBackpack, items.builderBackpackT2);
        }
    }
    
    private static void addBackpackRecipe(final String recipeName, final Item backpack, final Object material) {
        addBackpackRecipe(recipeName, backpack, material, "chestWood");
    }
    
    private static void addBackpackRecipe(final String recipeName, final Item backpack, final Object material, final Object chest) {
        RecipeUtil.addRecipe("backpack_" + recipeName, backpack, "X#X", "VYV", "X#X", '#', Blocks.field_150325_L, 'X', Items.field_151007_F, 'V', material, 'Y', chest);
    }
    
    private static void addT2BackpackRecipe(final Item backpackT1, final Item backpackT2) {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final ItemStack wovenSilk = coreItems.craftingMaterial.getWovenSilk();
        RecipeManagers.carpenterManager.addRecipe(200, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, new ItemStack(backpackT2), "WXW", "WTW", "WWW", 'X', "gemDiamond", 'W', wovenSilk, 'T', backpackT1);
    }
    
    @Override
    public void addLootPoolNames(final Set<String> lootPoolNames) {
        lootPoolNames.add("forestry_storage_items");
    }
}
