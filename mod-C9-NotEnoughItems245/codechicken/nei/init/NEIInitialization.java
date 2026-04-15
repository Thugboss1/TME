// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.init;

import codechicken.nei.jei.JEIIntegrationManager;
import codechicken.nei.widget.dumps.ItemPanelDumper;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.util.SoundEvent;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.world.biome.Biome;
import net.minecraft.potion.Potion;
import codechicken.nei.widget.dumps.FluidRegistryDumper;
import codechicken.nei.config.Option;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.Block;
import net.minecraftforge.registries.IForgeRegistry;
import codechicken.nei.widget.dumps.ForgeRegistryDumper;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.Map;
import java.util.HashMap;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.potion.PotionType;
import net.minecraft.potion.PotionEffect;
import codechicken.nei.util.helper.potion.IPotionRecipe;
import net.minecraft.client.resources.I18n;
import codechicken.lib.item.filtering.IItemFilter;
import net.minecraft.potion.PotionHelper;
import net.minecraft.item.ItemFood;
import net.minecraft.init.Items;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemPickaxe;
import java.util.List;
import net.minecraft.util.NonNullList;
import java.util.LinkedList;
import java.util.ArrayList;
import net.minecraft.creativetab.CreativeTabs;
import codechicken.nei.util.ItemStackSet;
import net.minecraftforge.fml.common.ProgressManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import java.util.Iterator;
import codechicken.nei.api.NEIPlugin;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import com.google.common.collect.UnmodifiableIterator;
import java.util.concurrent.TimeUnit;
import codechicken.nei.ItemSorter;
import codechicken.nei.NEIController;
import codechicken.nei.LayoutManager;
import codechicken.nei.api.GuiInfo;
import codechicken.nei.NEIDummySlotHandler;
import codechicken.nei.api.INEIGuiHandler;
import codechicken.nei.handler.NEIChestGuiHandler;
import codechicken.nei.util.ItemList;
import codechicken.nei.util.ItemInfo;
import codechicken.nei.api.API;
import codechicken.nei.util.helper.potion.PotionRecipeHelper;
import codechicken.nei.NEIClientConfig;
import codechicken.nei.util.LogHelper;
import codechicken.nei.api.IConfigureNEI;
import com.google.common.collect.ImmutableList;

public class NEIInitialization
{
    public static ImmutableList<IConfigureNEI> plugins;
    
    public static void bootNEI() {
        final long start = System.nanoTime();
        LogHelper.info((Object)"Loading NEI.");
        LogHelper.trace((Object)"Loading save states..");
        NEIClientConfig.loadStates();
        LogHelper.trace((Object)"Loading potion helper..");
        PotionRecipeHelper.init();
        LogHelper.trace((Object)"Loading default hide's..");
        hideVanillaItems();
        LogHelper.trace((Object)"Loading subsets..");
        LogHelper.trace((Object)" Base subsets..");
        addBaseSubsets();
        LogHelper.trace((Object)" Default subsets..");
        loadDefaultSubsets();
        LogHelper.trace((Object)" Potion subsets..");
        loadPotionSubsets();
        LogHelper.trace((Object)" Mod subsets..");
        loadModSubsets();
        LogHelper.trace((Object)"Loading dumps..");
        loadRegistryDumps();
        LogHelper.trace((Object)"Adding filters..");
        API.addItemFilter(() -> item -> !ItemInfo.hiddenItems.contains(item));
        API.addItemFilter(() -> item -> !JEIIntegrationManager.isBlacklisted(item));
        LogHelper.trace((Object)"Registering search callback..");
        ItemList.registerLoadCallback(ItemInfo.itemSearchNames::clear);
        LogHelper.trace((Object)"Registering gui handlers..");
        API.registerNEIGuiHandler(new NEIChestGuiHandler());
        API.registerNEIGuiHandler(new NEIDummySlotHandler());
        GuiInfo.load();
        LogHelper.trace((Object)"Loading LayoutManager..");
        LayoutManager.load();
        LogHelper.trace((Object)"Loading NEIController..");
        NEIController.load();
        LogHelper.trace((Object)"Loading plugins..");
        for (final IConfigureNEI plugin : NEIInitialization.plugins) {
            try {
                plugin.loadConfig();
                LogHelper.debug("Loaded Plugin: %s[%s]", plugin.getName(), plugin.getClass().getName());
            }
            catch (final Exception e) {
                LogHelper.fatalError("Caught fatal exception from an NEI plugin! Class: ", e, plugin.getClass().getName());
            }
        }
        replaceMetadata();
        LogHelper.trace((Object)"Loading ItemSorter..");
        ItemSorter.loadConfig();
        LogHelper.info("Finished NEI Initialization after %s ms", TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start));
    }
    
    private static void replaceMetadata() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: ldc_w           "\n\n"
        //     7: invokespecial   java/lang/StringBuilder.<init>:(Ljava/lang/String;)V
        //    10: astore_0        /* builder */
        //    11: getstatic       codechicken/nei/init/NEIInitialization.plugins:Lcom/google/common/collect/ImmutableList;
        //    14: invokevirtual   com/google/common/collect/ImmutableList.isEmpty:()Z
        //    17: ifeq            37
        //    20: aload_0         /* builder */
        //    21: getstatic       net/minecraft/util/text/TextFormatting.RED:Lnet/minecraft/util/text/TextFormatting;
        //    24: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    27: ldc_w           "No installed plugins."
        //    30: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    33: pop            
        //    34: goto            128
        //    37: aload_0         /* builder */
        //    38: getstatic       net/minecraft/util/text/TextFormatting.GREEN:Lnet/minecraft/util/text/TextFormatting;
        //    41: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    44: ldc_w           "Installed plugins: "
        //    47: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    50: pop            
        //    51: getstatic       codechicken/nei/init/NEIInitialization.plugins:Lcom/google/common/collect/ImmutableList;
        //    54: invokevirtual   com/google/common/collect/ImmutableList.iterator:()Lcom/google/common/collect/UnmodifiableIterator;
        //    57: astore_1       
        //    58: aload_1        
        //    59: invokeinterface java/util/Iterator.hasNext:()Z
        //    64: ifeq            128
        //    67: aload_1        
        //    68: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    73: checkcast       Lcodechicken/nei/api/IConfigureNEI;
        //    76: astore_2       
        //    77: aload_0         /* builder */
        //    78: ldc_w           "\n"
        //    81: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    84: pop            
        //    85: aload_0         /* builder */
        //    86: ldc_w           "      "
        //    89: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    92: getstatic       net/minecraft/util/text/TextFormatting.GREEN:Lnet/minecraft/util/text/TextFormatting;
        //    95: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    98: pop            
        //    99: aload_0         /* builder */
        //   100: aload_2        
        //   101: invokeinterface codechicken/nei/api/IConfigureNEI.getName:()Ljava/lang/String;
        //   106: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   109: ldc_w           ", Version: "
        //   112: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   115: aload_2        
        //   116: invokeinterface codechicken/nei/api/IConfigureNEI.getVersion:()Ljava/lang/String;
        //   121: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   124: pop            
        //   125: goto            58
        //   128: aload_0         /* builder */
        //   129: ldc_w           "\n\n"
        //   132: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   135: pop            
        //   136: getstatic       getstatic      !!! ERROR
        //   139: getstatic       getstatic      !!! ERROR
        //   142: getfield        net/minecraftforge/fml/common/ModMetadata.description:Ljava/lang/String;
        //   145: ldc_w           "<plugins>"
        //   148: aload_0         /* builder */
        //   149: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   152: invokevirtual   java/lang/String.replace:(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
        //   155: putfield        net/minecraftforge/fml/common/ModMetadata.description:Ljava/lang/String;
        //   158: return         
        //    StackMapTable: 00 03 FC 00 25 07 01 1E FC 00 14 07 00 DA FA 00 45
        // 
        // The error that occurred was:
        // 
        // java.lang.SecurityException: SHA-256 digest error for codechicken/nei/NotEnoughItems.class
        //     at sun.security.util.ManifestEntryVerifier.verify(ManifestEntryVerifier.java:256)
        //     at java.util.jar.JarVerifier.processEntry(JarVerifier.java:252)
        //     at java.util.jar.JarVerifier.update(JarVerifier.java:239)
        //     at java.util.jar.JarVerifier$VerifierStream.read(JarVerifier.java:495)
        //     at com.strobel.assembler.metadata.JarTypeLoader.tryLoadType(JarTypeLoader.java:66)
        //     at com.strobel.assembler.metadata.CompositeTypeLoader.tryLoadType(CompositeTypeLoader.java:31)
        //     at com.strobel.assembler.metadata.MetadataSystem.resolveType(MetadataSystem.java:125)
        //     at com.strobel.decompiler.NoRetryMetadataSystem.resolveType(DecompilerDriver.java:475)
        //     at com.strobel.assembler.metadata.MetadataSystem.resolveCore(MetadataSystem.java:81)
        //     at com.strobel.assembler.metadata.MetadataResolver.resolve(MetadataResolver.java:104)
        //     at com.strobel.assembler.metadata.CoreMetadataFactory$UnresolvedType.resolve(CoreMetadataFactory.java:616)
        //     at com.strobel.assembler.metadata.MetadataResolver.resolve(MetadataResolver.java:111)
        //     at com.strobel.assembler.metadata.CoreMetadataFactory$UnresolvedType.resolve(CoreMetadataFactory.java:621)
        //     at com.strobel.assembler.metadata.FieldReference.resolve(FieldReference.java:61)
        //     at com.strobel.decompiler.ast.TypeAnalysis.getFieldType(TypeAnalysis.java:2940)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1062)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:782)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:778)
        //     at com.strobel.decompiler.ast.TypeAnalysis.doInferTypeForExpression(TypeAnalysis.java:1067)
        //     at com.strobel.decompiler.ast.TypeAnalysis.inferTypeForExpression(TypeAnalysis.java:815)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:684)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:667)
        //     at com.strobel.decompiler.ast.TypeAnalysis.runInference(TypeAnalysis.java:373)
        //     at com.strobel.decompiler.ast.TypeAnalysis.run(TypeAnalysis.java:95)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:109)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static void scrapeData(final ASMDataTable dataTable) {
        final ImmutableList.Builder<IConfigureNEI> plugins = (ImmutableList.Builder<IConfigureNEI>)ImmutableList.builder();
        for (final ASMDataTable.ASMData data : dataTable.getAll(NEIPlugin.class.getName())) {
            try {
                final Class<?> pluginClass = Class.forName(data.getClassName());
                if (IConfigureNEI.class.isAssignableFrom(pluginClass)) {
                    final IConfigureNEI pluginInstance = (IConfigureNEI)pluginClass.newInstance();
                    plugins.add((Object)pluginInstance);
                }
                else {
                    LogHelper.error((Object)("Found class with annotation @NEIPlugin but class does not implement IConfigureNEI.. Class: " + data.getClassName()));
                }
            }
            catch (final Exception e) {
                LogHelper.fatalError("Fatal exception occurred whilst loading a plugin! Class: %s", e, data.getClassName());
            }
        }
        NEIInitialization.plugins = (ImmutableList<IConfigureNEI>)plugins.build();
    }
    
    private static void hideVanillaItems() {
        API.hideItem(new ItemStack(Blocks.field_150458_ak));
        API.hideItem(new ItemStack(Blocks.field_150470_am));
    }
    
    private static void addBaseSubsets() {
        API.addSubset("Items", item -> Block.func_149634_a(item.func_77973_b()) == Blocks.field_150350_a);
        API.addSubset("Blocks", item -> Block.func_149634_a(item.func_77973_b()) != Blocks.field_150350_a);
    }
    
    private static void loadDefaultSubsets() {
        final ProgressManager.ProgressBar bar = ProgressManager.push("Subset calculation", Item.field_150901_e.func_148742_b().size());
        final ItemStackSet tools = new ItemStackSet();
        final ItemStackSet picks = new ItemStackSet();
        final ItemStackSet shovels = new ItemStackSet();
        final ItemStackSet axes = new ItemStackSet();
        final ItemStackSet hoes = new ItemStackSet();
        final ItemStackSet swords = new ItemStackSet();
        final ItemStackSet chest = new ItemStackSet();
        final ItemStackSet helmets = new ItemStackSet();
        final ItemStackSet legs = new ItemStackSet();
        final ItemStackSet boots = new ItemStackSet();
        final ItemStackSet other = new ItemStackSet();
        final ItemStackSet ranged = new ItemStackSet();
        final ItemStackSet food = new ItemStackSet();
        final ItemStackSet potioningredients = new ItemStackSet();
        final ArrayList<ItemStackSet> creativeTabRanges = new ArrayList<ItemStackSet>(CreativeTabs.field_78032_a.length);
        final List<ItemStack> stackList = new LinkedList<ItemStack>();
        final NonNullList<ItemStack> nonNullStackList = (NonNullList<ItemStack>)new NonNullList((List)stackList, (Object)null);
        for (final Item item : Item.field_150901_e) {
            bar.step((item == null) ? "null item" : item.toString());
            if (item == null) {
                continue;
            }
            for (final CreativeTabs itemTab : item.getCreativeTabs()) {
                if (itemTab != null) {
                    while (itemTab.func_78021_a() >= creativeTabRanges.size()) {
                        creativeTabRanges.add(null);
                    }
                    ItemStackSet set = creativeTabRanges.get(itemTab.func_78021_a());
                    if (set == null) {
                        creativeTabRanges.set(itemTab.func_78021_a(), set = new ItemStackSet());
                    }
                    stackList.clear();
                    item.func_150895_a(itemTab, (NonNullList)nonNullStackList);
                    for (final ItemStack stack : stackList) {
                        set.add(stack);
                    }
                }
            }
            if (item.func_77645_m()) {
                tools.with(item);
                if (item instanceof ItemPickaxe) {
                    picks.with(item);
                }
                else if (item instanceof ItemSpade) {
                    shovels.with(item);
                }
                else if (item instanceof ItemAxe) {
                    axes.with(item);
                }
                else if (item instanceof ItemHoe) {
                    hoes.with(item);
                }
                else if (item instanceof ItemSword) {
                    swords.with(item);
                }
                else if (item instanceof ItemArmor) {
                    switch (((ItemArmor)item).field_77881_a) {
                        case HEAD: {
                            helmets.with(item);
                            break;
                        }
                        case CHEST: {
                            chest.with(item);
                            break;
                        }
                        case LEGS: {
                            legs.with(item);
                            break;
                        }
                        case FEET: {
                            boots.with(item);
                            break;
                        }
                    }
                }
                else if (item == Items.field_151032_g || item == Items.field_151031_f) {
                    ranged.with(item);
                }
                else if (item == Items.field_151112_aM || item == Items.field_151033_d || item == Items.field_151097_aZ) {
                    other.with(item);
                }
            }
            if (item instanceof ItemFood) {
                food.with(item);
            }
            try {
                final NonNullList<ItemStack> subItems = (NonNullList<ItemStack>)new NonNullList((List)new LinkedList(), (Object)null);
                item.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)subItems);
                for (final ItemStack stack2 : subItems) {
                    if (PotionHelper.func_185205_a(stack2)) {
                        potioningredients.add(stack2);
                    }
                }
            }
            catch (final Exception e) {
                LogHelper.errorError("Error loading brewing ingredients for: " + item, e);
            }
        }
        ProgressManager.pop(bar);
        API.addSubset("Items.Tools.Pickaxes", (IItemFilter)picks);
        API.addSubset("Items.Tools.Shovels", (IItemFilter)shovels);
        API.addSubset("Items.Tools.Axes", (IItemFilter)axes);
        API.addSubset("Items.Tools.Hoes", (IItemFilter)hoes);
        API.addSubset("Items.Tools.Other", (IItemFilter)other);
        API.addSubset("Items.Weapons.Swords", (IItemFilter)swords);
        API.addSubset("Items.Weapons.Ranged", (IItemFilter)ranged);
        API.addSubset("Items.Armor.ChestPlates", (IItemFilter)chest);
        API.addSubset("Items.Armor.Leggings", (IItemFilter)legs);
        API.addSubset("Items.Armor.Helmets", (IItemFilter)helmets);
        API.addSubset("Items.Armor.Boots", (IItemFilter)boots);
        API.addSubset("Items.Food", (IItemFilter)food);
        API.addSubset("Items.Potions.Ingredients", (IItemFilter)potioningredients);
        for (final CreativeTabs tab : CreativeTabs.field_78032_a) {
            if (tab.func_78021_a() < creativeTabRanges.size()) {
                final ItemStackSet set2 = creativeTabRanges.get(tab.func_78021_a());
                if (set2 != null && !set2.isEmpty()) {
                    API.addSubset("CreativeTabs." + I18n.func_135052_a(tab.func_78024_c(), new Object[0]), (IItemFilter)set2);
                }
            }
        }
    }
    
    public static void loadPotionSubsets() {
        final ArrayList<ItemStack> allPotions = new ArrayList<ItemStack>();
        for (final IPotionRecipe recipe : PotionRecipeHelper.getRecipes()) {
            allPotions.add(recipe.getRecipeOutput());
        }
        final ItemStackSet positiveEffects = new ItemStackSet();
        final ItemStackSet negativeEffects = new ItemStackSet();
        final ItemStackSet neutralEffects = new ItemStackSet();
        for (final ItemStack potionStack : allPotions) {
            final PotionType potionType = PotionRecipeHelper.getPotionTypeFromStack(potionStack);
            if (potionType == null) {
                continue;
            }
            final List<PotionEffect> stackEffects = potionType.func_185170_a();
            if (stackEffects.isEmpty()) {
                neutralEffects.add(potionStack);
            }
            else {
                for (final PotionEffect effect : stackEffects) {
                    if (effect.func_188419_a().func_76398_f()) {
                        if (negativeEffects.contains(potionStack)) {
                            continue;
                        }
                        negativeEffects.add(potionStack);
                    }
                    else {
                        if (positiveEffects.contains(potionStack)) {
                            continue;
                        }
                        positiveEffects.add(potionStack);
                    }
                }
            }
        }
        API.addSubset("Items.Potions", (IItemFilter)new ItemStackSet().with((Item)Items.field_151068_bn).with((Item)Items.field_185155_bH).with((Item)Items.field_185156_bI));
        API.addSubset("Items.Potions.Splash", (IItemFilter)new ItemStackSet().with((Item)Items.field_185155_bH));
        API.addSubset("Items.Potions.Lingering", (IItemFilter)new ItemStackSet().with((Item)Items.field_185156_bI));
        API.addSubset("Items.Potions.Positive", (IItemFilter)positiveEffects);
        API.addSubset("Items.Potions.Negative", (IItemFilter)negativeEffects);
        API.addSubset("Items.Potions.Neutral", (IItemFilter)neutralEffects);
    }
    
    private static void loadModSubsets() {
        final ProgressManager.ProgressBar bar = ProgressManager.push("Mod Subsets", ForgeRegistries.ITEMS.getKeys().size());
        final HashMap<String, ItemStackSet> modSubsets = new HashMap<String, ItemStackSet>();
        for (final Item item : ForgeRegistries.ITEMS) {
            try {
                final ResourceLocation ident = item.getRegistryName();
                bar.step(ident.toString());
                if (ident == null) {
                    LogHelper.error((Object)("Failed to find identifier for: " + item));
                }
                else {
                    final String modId = ident.func_110624_b();
                    ItemInfo.itemOwners.put(item, modId);
                    final ItemStackSet itemset = modSubsets.computeIfAbsent(modId, k -> new ItemStackSet());
                    itemset.with(item);
                }
            }
            catch (final Throwable t) {
                LogHelper.errorError("Failed to process mod subset item %s %s", t, String.valueOf(item), String.valueOf(item.getRegistryName()));
            }
        }
        ProgressManager.pop(bar);
        API.addSubset("Mod.Minecraft", (IItemFilter)modSubsets.remove("minecraft"));
        for (final Map.Entry<String, ItemStackSet> entry : modSubsets.entrySet()) {
            final ModContainer mc = FMLCommonHandler.instance().findContainerFor((Object)entry.getKey());
            if (mc == null) {
                LogHelper.error((Object)("Missing container for " + entry.getKey()));
            }
            else {
                API.addSubset("Mod." + mc.getName(), (IItemFilter)entry.getValue());
            }
        }
    }
    
    private static void loadRegistryDumps() {
        API.addOption(new ForgeRegistryDumper<Item>("tools.dump.item") {
            @Override
            public IForgeRegistry<Item> registry() {
                return (IForgeRegistry<Item>)ForgeRegistries.ITEMS;
            }
            
            @Override
            public String[] dump(final Item obj, final ResourceLocation registryName) {
                final int id = Item.func_150891_b(obj);
                final boolean hasBlock = Block.func_149634_a(obj) != null && Block.func_149634_a(obj) != Blocks.field_150350_a;
                return new String[] { registryName.toString(), Integer.toString(id), Boolean.toString(hasBlock), obj.getClass().getCanonicalName() };
            }
            
            @Override
            public String[] header() {
                return new String[] { "Registry Name", "ID", "Has Block", "Class" };
            }
        });
        API.addOption(new ForgeRegistryDumper<Block>("tools.dump.block") {
            @Override
            public IForgeRegistry<Block> registry() {
                return (IForgeRegistry<Block>)ForgeRegistries.BLOCKS;
            }
            
            @Override
            public String[] dump(final Block obj, final ResourceLocation registryName) {
                final int id = Block.func_149682_b(obj);
                final boolean hasBlock = Item.func_150898_a(obj) != null;
                return new String[] { registryName.toString(), Integer.toString(id), Boolean.toString(hasBlock), obj.getClass().getCanonicalName() };
            }
            
            @Override
            public String[] header() {
                return new String[] { "Registry Name", "ID", "Has Item", "Class" };
            }
        });
        API.addOption(new FluidRegistryDumper());
        API.addOption(new ForgeRegistryDumper<Potion>("tools.dump.potion") {
            @Override
            public IForgeRegistry<Potion> registry() {
                return (IForgeRegistry<Potion>)ForgeRegistries.POTIONS;
            }
            
            @Override
            public String[] dump(final Potion obj, final ResourceLocation registryName) {
                final int id = Potion.func_188409_a(obj);
                return new String[] { registryName.toString(), Integer.toString(id), Boolean.toString(obj.func_76398_f()), Boolean.toString(obj.func_188408_i()), obj.getClass().getCanonicalName() };
            }
            
            @Override
            public String[] header() {
                return new String[] { "Registry Name", "ID", "Is bad Effect", "Is beneficial", "Class" };
            }
        });
        API.addOption(new ForgeRegistryDumper<Biome>("tools.dump.biome") {
            @Override
            public IForgeRegistry<Biome> registry() {
                return (IForgeRegistry<Biome>)ForgeRegistries.BIOMES;
            }
            
            @Override
            public String[] dump(final Biome obj, final ResourceLocation registryName) {
                final int id = Biome.func_185362_a(obj);
                final Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(obj);
                final StringBuilder s_types = new StringBuilder();
                for (final BiomeDictionary.Type t : types) {
                    if (s_types.length() > 0) {
                        s_types.append(", ");
                    }
                    s_types.append(t.getName());
                }
                return new String[] { registryName.toString(), Integer.toString(id), obj.func_185359_l(), Float.toString(obj.func_180626_a(BlockPos.field_177992_a)), Float.toString(obj.func_76727_i()), Float.toString(obj.func_76741_f()), Float.toString(obj.func_185355_j()), Float.toString(obj.func_185360_m()), s_types.toString(), obj.getClass().getCanonicalName() };
            }
            
            @Override
            public String[] header() {
                return new String[] { "Registry Name", "ID", "Name", "Temperature", "Rainfall", "Spawn Chance", "Root Height", "Height Variation", "Types", "Class" };
            }
        });
        API.addOption(new ForgeRegistryDumper<SoundEvent>("tools.dump.sound_event") {
            @Override
            public IForgeRegistry<SoundEvent> registry() {
                return (IForgeRegistry<SoundEvent>)ForgeRegistries.SOUND_EVENTS;
            }
            
            @Override
            public String[] dump(final SoundEvent obj, final ResourceLocation registryName) {
                final int id = SoundEvent.field_187505_a.func_148757_b((Object)obj);
                return new String[] { registryName.toString(), Integer.toString(id), obj.getClass().getCanonicalName() };
            }
            
            @Override
            public String[] header() {
                return new String[] { "Registry Name", "ID", "Class" };
            }
        });
        API.addOption(new ForgeRegistryDumper<Enchantment>("tools.dump.enchantment") {
            @Override
            public IForgeRegistry<Enchantment> registry() {
                return (IForgeRegistry<Enchantment>)ForgeRegistries.ENCHANTMENTS;
            }
            
            @Override
            public String[] dump(final Enchantment obj, final ResourceLocation registryName) {
                final int id = Enchantment.func_185258_b(obj);
                final StringBuilder s_slots = new StringBuilder();
                for (final EntityEquipmentSlot slot : obj.field_185263_a) {
                    if (s_slots.length() > 0) {
                        s_slots.append(", ");
                    }
                    s_slots.append(slot.func_188450_d());
                }
                return new String[] { registryName.toString(), Integer.toString(id), obj.func_77320_a(), obj.field_77351_y.toString(), Integer.toString(obj.func_77319_d()), Integer.toString(obj.func_77319_d()), obj.func_77324_c().name(), s_slots.toString(), obj.getClass().getCanonicalName() };
            }
            
            @Override
            public String[] header() {
                return new String[] { "Registry Name", "ID", "Name", "Type", "Min Level", "Max Level", "Rarity", "Slots", "Class" };
            }
        });
        API.addOption(new ItemPanelDumper("tools.dump.itempanel"));
    }
}
