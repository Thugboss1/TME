// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.crafting;

import com.google.gson.GsonBuilder;
import javax.annotation.Nonnull;
import com.google.gson.JsonElement;
import net.minecraft.nbt.NBTException;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.JsonToNBT;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import com.google.gson.Gson;
import net.minecraftforge.common.crafting.IIngredientFactory;

public class IngredientFactoryVanillaNBT implements IIngredientFactory
{
    private static Gson GSON;
    
    @Nonnull
    public Ingredient parse(final JsonContext context, final JsonObject json) {
        final String itemName = context.appendModId(JsonUtils.func_151200_h(json, "item"));
        final Item item = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(itemName));
        if (item == null) {
            throw new JsonSyntaxException("Unknown item '" + itemName + "'");
        }
        if (item.func_77614_k() && !json.has("data")) {
            throw new JsonParseException("Missing data for item '" + itemName + "'");
        }
        if (json.has("nbt")) {
            try {
                final JsonElement element = json.get("nbt");
                NBTTagCompound nbt;
                if (element.isJsonObject()) {
                    nbt = JsonToNBT.func_180713_a(IngredientFactoryVanillaNBT.GSON.toJson(element));
                }
                else {
                    nbt = JsonToNBT.func_180713_a(element.getAsString());
                }
                final NBTTagCompound tmp = new NBTTagCompound();
                if (nbt.func_74764_b("ForgeCaps")) {
                    tmp.func_74782_a("ForgeCaps", nbt.func_74781_a("ForgeCaps"));
                    nbt.func_82580_o("ForgeCaps");
                }
                tmp.func_74782_a("tag", (NBTBase)nbt);
                tmp.func_74778_a("id", itemName);
                tmp.func_74768_a("Count", JsonUtils.func_151208_a(json, "count", 1));
                tmp.func_74768_a("Damage", JsonUtils.func_151208_a(json, "data", 0));
                return (Ingredient)new IngredientNBTEx(new ItemStack(tmp));
            }
            catch (final NBTException e) {
                throw new JsonSyntaxException("Invalid NBT Entry: " + e.toString());
            }
        }
        return (Ingredient)new IngredientNBTEx(new ItemStack(item, JsonUtils.func_151208_a(json, "count", 1), JsonUtils.func_151208_a(json, "data", 0)));
    }
    
    static {
        IngredientFactoryVanillaNBT.GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    }
}
