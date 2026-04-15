// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.cover;

import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import net.minecraft.init.Blocks;
import cofh.thermaldynamics.init.TDItems;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import java.util.function.ToIntFunction;
import java.util.Comparator;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.NonNullList;
import java.util.LinkedHashMap;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonObject;
import java.util.Iterator;
import com.google.gson.JsonArray;
import com.google.gson.JsonParseException;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.FileReader;
import com.google.gson.JsonParser;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import java.io.File;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import java.util.Map;
import org.apache.logging.log4j.Logger;

public class CoverHelper
{
    private static final Logger logger;
    private static final boolean DEBUG_BLACKLIST = false;
    private static Map<String, ItemStack> lookupMap;
    private static Map<ResourceLocation, IntSet> coverBlacklist;
    
    public static void loadCoverBlacklist(final File configFolder) {
        final File file = new File(configFolder, "cover_blacklist.json");
        if (!file.exists()) {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            try {
                file.createNewFile();
                FileUtils.copyInputStreamToFile(CoverHelper.class.getResourceAsStream("/assets/thermaldynamics/cover_blacklist_default.json"), file);
            }
            catch (final IOException e) {
                e.printStackTrace();
                return;
            }
        }
        try {
            final JsonParser parser = new JsonParser();
            final JsonReader reader = new JsonReader((Reader)new FileReader(file));
            reader.setLenient(true);
            final JsonElement element = parser.parse(reader);
            if (!element.isJsonArray()) {
                throw new JsonSyntaxException("Root element must be a JsonArray!");
            }
            final JsonArray array = element.getAsJsonArray();
            for (final JsonElement e2 : array) {
                if (!e2.isJsonObject()) {
                    throw new JsonSyntaxException("Expected JsonObject, was " + JsonUtils.func_151222_d(e2));
                }
                final JsonObject entry = e2.getAsJsonObject();
                final ResourceLocation loc = new ResourceLocation(JsonUtils.func_151200_h(entry, "block"));
                if (!entry.has("meta")) {
                    throw new JsonSyntaxException("Missing required element 'meta'.");
                }
                if (!JsonUtils.func_151201_f(entry, "meta")) {
                    throw new JsonSyntaxException("Expected boolean or integer, was " + JsonUtils.func_151222_d(entry.get("meta")));
                }
                final JsonPrimitive p = entry.getAsJsonPrimitive("meta");
                if ((!p.isBoolean() || p.getAsBoolean()) && !p.isNumber()) {
                    throw new JsonSyntaxException("Expected false or integer, was " + p.getAsString());
                }
                int meta;
                if (p.isBoolean()) {
                    meta = -1;
                }
                else {
                    meta = p.getAsInt();
                }
                CoverHelper.coverBlacklist.computeIfAbsent(loc, l -> new IntArraySet()).add(meta);
            }
        }
        catch (final JsonParseException | IOException e3) {
            throw new RuntimeException("Unable to read cover blacklist json!", e3);
        }
    }
    
    public static Map<String, ItemStack> getStateLookup() {
        if (CoverHelper.lookupMap == null) {
            CoverHelper.lookupMap = new LinkedHashMap<String, ItemStack>();
            final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            ItemBlock item = null;
            StreamSupport.stream((Spliterator<Object>)ForgeRegistries.ITEMS.spliterator(), false).filter(item -> item instanceof ItemBlock).sorted(Comparator.comparingInt(Item.field_150901_e::func_148757_b)).forEachOrdered(item -> item.func_150895_a(CreativeTabs.field_78027_g, stacks));
            for (final ItemStack stack : stacks) {
                if (stack.func_77973_b() instanceof ItemBlock) {
                    item = (ItemBlock)stack.func_77973_b();
                    final Block block = item.func_179223_d();
                    final int blockMeta = item.func_77647_b(stack.func_77952_i());
                    if (!isValid(block, blockMeta)) {
                        continue;
                    }
                    CoverHelper.lookupMap.put(block.getRegistryName() + " >> " + blockMeta, stack);
                }
            }
        }
        return CoverHelper.lookupMap;
    }
    
    public static ItemStack lookupItemForm(final IBlockState state) {
        final String lookup = state.func_177230_c().getRegistryName() + " >> " + state.func_177230_c().func_176201_c(state);
        return getStateLookup().getOrDefault(lookup, ItemStack.field_190927_a);
    }
    
    public static boolean isValid(final ItemStack stack) {
        try {
            return stack.func_77973_b() instanceof ItemBlock && isValid(((ItemBlock)stack.func_77973_b()).func_179223_d(), stack.func_77973_b().func_77647_b(stack.func_77952_i()));
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean isValid(final Block block, final int meta) {
        try {
            if (block == null) {
                return false;
            }
            if (CoverHelper.coverBlacklist.containsKey(block.getRegistryName())) {
                final IntSet l = CoverHelper.coverBlacklist.get(block.getRegistryName());
                if (l.contains(-1) || l.contains(meta)) {
                    return false;
                }
            }
            final IBlockState state = block.func_176203_a(meta);
            return !block.hasTileEntity(state) && !block.func_149716_u();
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static ItemStack getCoverStack(final ItemStack stack) {
        if (stack.func_77973_b() instanceof ItemBlock) {
            return getCoverStack(((ItemBlock)stack.func_77973_b()).func_179223_d(), stack.func_77973_b().func_77647_b(stack.func_77952_i()));
        }
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack getCoverStack(final IBlockState state) {
        return getCoverStack(state.func_177230_c(), state.func_177230_c().func_176201_c(state));
    }
    
    public static ItemStack getCoverStack(final Block block, final int meta) {
        final ResourceLocation blockString = ForgeRegistries.BLOCKS.getKey((IForgeRegistryEntry)block);
        if (blockString == null) {
            return ItemStack.field_190927_a;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("Block", blockString.toString());
        tag.func_74774_a("Meta", (byte)meta);
        final ItemStack itemStack = new ItemStack((Item)TDItems.itemCover);
        itemStack.func_77982_d(tag);
        return itemStack;
    }
    
    public static ItemStack getCoverItemStack(final ItemStack stack, final boolean removeInvalidData) {
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null || !nbt.func_150297_b("Meta", 1) || !nbt.func_150297_b("Block", 8)) {
            return ItemStack.field_190927_a;
        }
        final int meta = nbt.func_74771_c("Meta");
        final Block block = Block.func_149684_b(nbt.func_74779_i("Block"));
        if (block == Blocks.field_150350_a || meta < 0 || meta >= 16 || !isValid(block, meta)) {
            if (removeInvalidData) {
                nbt.func_82580_o("Meta");
                nbt.func_82580_o("Block");
                if (nbt.func_82582_d()) {
                    stack.func_77982_d((NBTTagCompound)null);
                }
            }
            return ItemStack.field_190927_a;
        }
        return new ItemStack(block, 1, meta);
    }
    
    static {
        logger = LogManager.getLogger("ThermalDynamics");
        CoverHelper.coverBlacklist = new HashMap<ResourceLocation, IntSet>();
    }
}
