// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.parsers;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.NonNullList;
import com.google.gson.JsonObject;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import net.minecraftforge.oredict.OreDictionary;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.minecraft.item.ItemStack;
import java.util.Map;

public abstract class BaseParser implements IContentParser
{
    public static final String INPUT = "input";
    public static final String INPUT2 = "input2";
    public static final String OUTPUT = "output";
    public static final String OUTPUT2 = "output2";
    public static final String OUTPUT3 = "output3";
    public static final String OUTPUT4 = "output4";
    public static final String FLUID = "fluid";
    public static final String ENERGY = "energy";
    public static final String ENERGY_MOD = "energy_mod";
    public static final String CHANCE = "chance";
    public static final String TYPE = "type";
    public static final String COMMENT = "//";
    public static final String CONSTANT = "constant";
    public static final String ENTRY = "entry";
    public static final String ORE = "ore";
    public static final String NAME = "name";
    public static final String REMOVE = "remove";
    public static final String ITEM = "item";
    public static final String DATA = "data";
    public static final String WILDCARD = "wildcard";
    public static final String COUNT = "count";
    public static final String AMOUNT = "amount";
    public static final String NBT = "nbt";
    protected int parseCount;
    protected int errorCount;
    protected static final Map<String, ItemStack> CONSTANTS;
    protected static final Map<String, ItemStack> ORES;
    
    public BaseParser() {
        this.parseCount = 0;
        this.errorCount = 0;
    }
    
    @Override
    public boolean parseContent(final JsonElement content) {
        if (content.isJsonNull()) {
            return false;
        }
        if (content.isJsonArray()) {
            this.parseArray(content.getAsJsonArray());
            return true;
        }
        return false;
    }
    
    @Override
    public void postProcess() {
    }
    
    public abstract void parseArray(final JsonArray p0);
    
    public static boolean hasOre(final String oreName) {
        return BaseParser.ORES.containsKey(oreName);
    }
    
    public static ItemStack getOre(final String oreName) {
        return BaseParser.ORES.get(oreName);
    }
    
    public static ItemStack parseItemStack(final JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return ItemStack.field_190927_a;
        }
        Item item = null;
        String ore = "";
        int data = 0;
        int count = 1;
        if (element.isJsonPrimitive()) {
            item = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(element.getAsString()));
            return (item == null) ? ItemStack.field_190927_a : new ItemStack(item);
        }
        final JsonObject itemObject = element.getAsJsonObject();
        if (itemObject.has("data")) {
            data = itemObject.get("data").getAsInt();
        }
        else if (itemObject.has("wildcard") && itemObject.get("wildcard").getAsBoolean()) {
            data = 32767;
        }
        if (itemObject.has("count")) {
            count = itemObject.get("count").getAsInt();
        }
        if (itemObject.has("constant")) {
            ore = itemObject.get("constant").getAsString();
            if (BaseParser.CONSTANTS.containsKey(ore)) {
                return ItemHelper.cloneStack((ItemStack)BaseParser.CONSTANTS.get(ore), count);
            }
            ore = "";
        }
        if (itemObject.has("ore")) {
            ore = itemObject.get("ore").getAsString();
        }
        if (ItemHelper.oreNameExists(ore)) {
            if (BaseParser.ORES.containsKey(ore)) {
                return ItemHelper.cloneStack((ItemStack)BaseParser.ORES.get(ore), count);
            }
            final NonNullList<ItemStack> ores = (NonNullList<ItemStack>)OreDictionary.getOres(ore, false);
            if (!ores.isEmpty()) {
                return ItemHelper.cloneStack((ItemStack)ores.get(0), count);
            }
        }
        if (itemObject.has("item")) {
            item = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(itemObject.get("item").getAsString()));
        }
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack stack = new ItemStack(item, count, data);
        if (itemObject.has("nbt")) {
            try {
                stack.func_77982_d(JsonToNBT.func_180713_a(itemObject.get("nbt").getAsString()));
            }
            catch (final NBTException t) {
                return ItemStack.field_190927_a;
            }
        }
        return stack;
    }
    
    public static FluidStack parseFluidStack(final JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return null;
        }
        Fluid fluid = null;
        int amount = 1000;
        if (element.isJsonPrimitive()) {
            fluid = FluidRegistry.getFluid(element.getAsString());
            return (fluid == null) ? null : new FluidStack(fluid, amount);
        }
        final JsonObject fluidObject = element.getAsJsonObject();
        if (fluidObject.has("amount")) {
            amount = fluidObject.get("amount").getAsInt();
        }
        if (fluidObject.has("fluid")) {
            fluid = FluidRegistry.getFluid(fluidObject.get("fluid").getAsString());
        }
        if (fluid == null) {
            return null;
        }
        final FluidStack stack = new FluidStack(fluid, amount);
        if (fluidObject.has("nbt")) {
            try {
                stack.tag = JsonToNBT.func_180713_a(fluidObject.get("nbt").getAsString());
            }
            catch (final NBTException t) {
                return null;
            }
        }
        return stack;
    }
    
    public static int getChance(final JsonElement element) {
        final JsonObject chanceObject = element.getAsJsonObject();
        if (chanceObject.has("chance")) {
            return chanceObject.get("chance").getAsInt();
        }
        return 100;
    }
    
    static {
        CONSTANTS = (Map)new Object2ObjectOpenHashMap();
        ORES = (Map)new Object2ObjectOpenHashMap();
    }
}
