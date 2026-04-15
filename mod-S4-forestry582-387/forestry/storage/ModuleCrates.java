// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage;

import com.google.common.collect.HashMultimap;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.api.recipes.RecipeManagers;
import forestry.modules.ModuleHelper;
import com.google.common.collect.ImmutableSet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import forestry.core.utils.IMCUtil;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.util.Iterator;
import forestry.core.utils.Log;
import net.minecraftforge.oredict.OreDictionary;
import forestry.core.utils.ItemStackUtil;
import forestry.core.config.Constants;
import forestry.core.config.LocalizedConfiguration;
import java.io.File;
import forestry.Forestry;
import net.minecraftforge.common.MinecraftForge;
import forestry.api.storage.StorageManager;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.storage.items.ItemRegistryCrates;
import net.minecraftforge.fml.common.SidedProxy;
import forestry.storage.proxy.ProxyCrates;
import forestry.storage.items.ItemCrated;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import com.google.common.collect.Multimap;
import java.util.List;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(moduleID = "crates", containerID = "forestry", name = "Crate", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.crates.description")
public class ModuleCrates extends BlankForestryModule
{
    private static final String CONFIG_CATEGORY = "crates";
    public static final List<String> cratesRejectedOreDict;
    public static Multimap<Item, ItemStack> cratesRejectedItem;
    private static final List<ItemCrated> crates;
    @SidedProxy(clientSide = "forestry.storage.proxy.ProxyCratesClient", serverSide = "forestry.storage.proxy.ProxyCrates")
    public static ProxyCrates proxy;
    @Nullable
    private static ItemRegistryCrates items;
    
    public static ItemRegistryCrates getItems() {
        Preconditions.checkNotNull((Object)ModuleCrates.items);
        return ModuleCrates.items;
    }
    
    @Override
    public void setupAPI() {
        StorageManager.crateRegistry = new CrateRegistry();
        ModuleCrates.proxy.registerCrateModel();
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleCrates.items = new ItemRegistryCrates();
    }
    
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        final String newConfig = "crates.cfg";
        final File configFile = new File(Forestry.instance.getConfigFolder(), "crates.cfg");
        LocalizedConfiguration config = new LocalizedConfiguration(configFile, "1.0.0");
        if (!config.getDefinedConfigVersion().equals(config.getLoadedConfigVersion())) {
            final boolean deleted = configFile.delete();
            if (deleted) {
                config = new LocalizedConfiguration(configFile, "1.0.0");
            }
        }
        this.handleConfig(config);
        config.save();
    }
    
    private void handleConfig(final LocalizedConfiguration config) {
        String[] crateItemList = config.getStringListLocalized("crates.items", "accepted", Constants.EMPTY_STRINGS);
        final List<ItemStack> crateItems = ItemStackUtil.parseItemStackStrings(crateItemList, 32767);
        for (final ItemStack crateItem : crateItems) {
            StorageManager.crateRegistry.registerCrate(crateItem);
        }
        crateItemList = config.getStringListLocalized("crates.items", "rejected", Constants.EMPTY_STRINGS);
        for (final ItemStack stack : ItemStackUtil.parseItemStackStrings(crateItemList, 32767)) {
            ModuleCrates.cratesRejectedItem.put((Object)stack.func_77973_b(), (Object)stack);
        }
        String[] crateOreDictList = config.getStringListLocalized("crates.oredict", "accepted", Constants.EMPTY_STRINGS);
        for (final String name : OreDictionary.getOreNames()) {
            if (name == null) {
                Log.error("Found a null oreName in the ore dictionary", new Object[0]);
            }
            else {
                for (final String regex : crateOreDictList) {
                    if (name.matches(regex)) {
                        StorageManager.crateRegistry.registerCrate(name);
                    }
                }
            }
        }
        crateOreDictList = config.getStringListLocalized("crates.oredict", "rejected", Constants.EMPTY_STRINGS);
        for (final String name : OreDictionary.getOreNames()) {
            if (name == null) {
                Log.error("Found a null oreName in the ore dictionary", new Object[0]);
            }
            else {
                for (final String regex : crateOreDictList) {
                    if (name.matches(regex)) {
                        ModuleCrates.cratesRejectedOreDict.add(name);
                    }
                }
            }
        }
    }
    
    @Override
    public boolean processIMCMessage(final FMLInterModComms.IMCMessage message) {
        if (message.key.equals("add-crate-items")) {
            final ItemStack value = message.getItemStackValue();
            if (value != null) {
                StorageManager.crateRegistry.registerCrate(value);
            }
            else {
                IMCUtil.logInvalidIMCMessage(message);
            }
            return true;
        }
        if (message.key.equals("add-crate-oredict")) {
            final String value2 = message.getStringValue();
            StorageManager.crateRegistry.registerCrate(value2);
            return true;
        }
        if (message.key.equals("blacklist-crate-item")) {
            final ItemStack value = message.getItemStackValue();
            if (value != null) {
                ModuleCrates.cratesRejectedItem.put((Object)value.func_77973_b(), (Object)value);
            }
            else {
                IMCUtil.logInvalidIMCMessage(message);
            }
            return true;
        }
        if (message.key.equals("blacklist-crate-oredict")) {
            ModuleCrates.cratesRejectedOreDict.add(message.getStringValue());
            return true;
        }
        return false;
    }
    
    @Override
    public Set<ResourceLocation> getDependencyUids() {
        return (Set<ResourceLocation>)ImmutableSet.of((Object)new ResourceLocation("forestry", "core"));
    }
    
    @Override
    public void registerRecipes() {
        final ItemRegistryCrates items = getItems();
        if (ModuleHelper.isEnabled("factory")) {
            RecipeManagers.carpenterManager.addRecipe(20, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, items.crate.getItemStack(24), " # ", "# #", " # ", '#', "logWood");
        }
    }
    
    public static void registerCrate(final ItemCrated crate) {
        ModuleCrates.crates.add(crate);
    }
    
    public static void createCrateRecipes() {
        for (final ItemCrated crate : ModuleCrates.crates) {
            final ItemStack crateStack = new ItemStack((Item)crate);
            final ItemStack uncrated = crate.getContained();
            if (!uncrated.func_190926_b()) {
                if (crate.getOreDictName() != null) {
                    addCrating(crateStack, crate.getOreDictName());
                }
                else {
                    addCrating(crateStack, uncrated);
                }
                addUncrating(crateStack, uncrated);
            }
        }
    }
    
    private static void addCrating(final ItemStack crateStack, final Object uncrated) {
        final FluidStack water = new FluidStack(FluidRegistry.WATER, 100);
        final ItemStack box = getItems().crate.getItemStack();
        RecipeManagers.carpenterManager.addRecipe(5, water, box, crateStack, "###", "###", "###", '#', uncrated);
    }
    
    private static void addUncrating(final ItemStack crateStack, final ItemStack uncrated) {
        final ItemStack product = new ItemStack(uncrated.func_77973_b(), 9, uncrated.func_77952_i());
        RecipeManagers.carpenterManager.addRecipe(5, ItemStack.field_190927_a, product, "#", '#', crateStack);
    }
    
    static {
        cratesRejectedOreDict = new ArrayList<String>();
        ModuleCrates.cratesRejectedItem = (Multimap<Item, ItemStack>)HashMultimap.create();
        crates = new ArrayList<ItemCrated>();
    }
}
