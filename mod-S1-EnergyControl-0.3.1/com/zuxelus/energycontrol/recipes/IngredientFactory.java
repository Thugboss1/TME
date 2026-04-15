// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.recipes;

import javax.annotation.Nullable;
import java.util.Iterator;
import com.google.gson.JsonElement;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.JsonToNBT;
import net.minecraftforge.common.crafting.CraftingHelper;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import net.minecraft.util.JsonUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.common.crafting.IIngredientFactory;

public class IngredientFactory implements IIngredientFactory
{
    public Ingredient parse(final JsonContext context, final JsonObject json) {
        return new IngredientNBT(getItemStack(json, context));
    }
    
    private static ItemStack getItemStack(final JsonObject json, final JsonContext context) {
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
                    nbt = JsonToNBT.func_180713_a(CraftingHelper.GSON.toJson(element));
                }
                else {
                    nbt = JsonToNBT.func_180713_a(JsonUtils.func_151206_a(element, "nbt"));
                }
                final NBTTagCompound nbt2 = nbt.func_74737_b();
                for (final String name : nbt2.func_150296_c()) {
                    final NBTBase tag = nbt2.func_74781_a(name);
                    if (tag.func_74732_a() == 8) {
                        String text = nbt.func_74779_i(name);
                        if (text.length() <= 1 || !text.endsWith("b")) {
                            continue;
                        }
                        text = text.substring(0, text.length() - 1);
                        boolean isByte = true;
                        for (final char ch : text.toCharArray()) {
                            isByte = (isByte && Character.isDigit(ch));
                        }
                        if (!isByte) {
                            continue;
                        }
                        nbt.func_82580_o(name);
                        nbt.func_74774_a(name, Byte.parseByte(text));
                    }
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
                return new ItemStack(tmp);
            }
            catch (final NBTException e) {
                throw new JsonSyntaxException("Invalid NBT Entry: " + e);
            }
        }
        return new ItemStack(item, JsonUtils.func_151208_a(json, "count", 1), JsonUtils.func_151208_a(json, "data", 0));
    }
    
    private static class IngredientNBT extends Ingredient
    {
        private final ItemStack stack;
        
        public IngredientNBT(final ItemStack stack) {
            super(new ItemStack[] { stack });
            this.stack = stack;
        }
        
        public boolean apply(@Nullable final ItemStack input) {
            return input != null && this.stack.func_77973_b() == input.func_77973_b() && this.stack.func_77952_i() == input.func_77952_i() && ItemStack.areItemStackShareTagsEqual(this.stack, input);
        }
        
        public boolean isSimple() {
            return false;
        }
    }
}
