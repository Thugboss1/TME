// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import java.util.List;
import java.util.ArrayList;
import java.io.IOException;
import noppes.npcs.controllers.RecipeController;
import java.util.Iterator;
import net.minecraftforge.common.ForgeHooks;
import noppes.npcs.NoppesUtilPlayer;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.HashMap;
import net.minecraft.nbt.NBTBase;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import noppes.npcs.api.handler.data.IRecipe;
import net.minecraft.item.crafting.ShapedRecipes;

public class RecipeCarpentry extends ShapedRecipes implements IRecipe
{
    public int id;
    public String name;
    public Availability availability;
    public boolean isGlobal;
    public boolean ignoreDamage;
    public boolean ignoreNBT;
    public boolean savesRecipe;
    
    public RecipeCarpentry(final int width, final int height, final NonNullList<Ingredient> recipe, final ItemStack result) {
        super("customnpcs", width, height, (NonNullList)recipe, result);
        this.id = -1;
        this.name = "";
        this.availability = new Availability();
        this.isGlobal = false;
        this.ignoreDamage = false;
        this.ignoreNBT = false;
        this.savesRecipe = true;
    }
    
    public RecipeCarpentry(final String name) {
        super("customnpcs", 0, 0, NonNullList.func_191196_a(), ItemStack.field_190927_a);
        this.id = -1;
        this.name = "";
        this.availability = new Availability();
        this.isGlobal = false;
        this.ignoreDamage = false;
        this.ignoreNBT = false;
        this.savesRecipe = true;
        this.name = name;
    }
    
    public static RecipeCarpentry read(final NBTTagCompound compound) {
        final RecipeCarpentry recipe = new RecipeCarpentry(compound.func_74762_e("Width"), compound.func_74762_e("Height"), NBTTags.getIngredientList(compound.func_150295_c("Materials", 10)), new ItemStack(compound.func_74775_l("Item")));
        recipe.name = compound.func_74779_i("Name");
        recipe.id = compound.func_74762_e("ID");
        recipe.availability.readFromNBT(compound.func_74775_l("Availability"));
        recipe.ignoreDamage = compound.func_74767_n("IgnoreDamage");
        recipe.ignoreNBT = compound.func_74767_n("IgnoreNBT");
        recipe.isGlobal = compound.func_74767_n("Global");
        return recipe;
    }
    
    public NBTTagCompound writeNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74768_a("ID", this.id);
        compound.func_74768_a("Width", this.field_77576_b);
        compound.func_74768_a("Height", this.field_77577_c);
        if (this.func_77571_b() != null) {
            compound.func_74782_a("Item", (NBTBase)this.func_77571_b().func_77955_b(new NBTTagCompound()));
        }
        compound.func_74782_a("Materials", (NBTBase)NBTTags.nbtIngredientList((NonNullList<Ingredient>)this.field_77574_d));
        compound.func_74782_a("Availability", (NBTBase)this.availability.writeToNBT(new NBTTagCompound()));
        compound.func_74778_a("Name", this.name);
        compound.func_74757_a("Global", this.isGlobal);
        compound.func_74757_a("IgnoreDamage", this.ignoreDamage);
        compound.func_74757_a("IgnoreNBT", this.ignoreNBT);
        return compound;
    }
    
    public static RecipeCarpentry createRecipe(final RecipeCarpentry recipe, final ItemStack par1ItemStack, final Object... par2ArrayOfObj) {
        String var3 = "";
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        if (par2ArrayOfObj[var4] instanceof String[]) {
            final String[] var8;
            final String[] var7 = var8 = (String[])par2ArrayOfObj[var4++];
            for (int var9 = var7.length, var10 = 0; var10 < var9; ++var10) {
                final String var11 = var8[var10];
                ++var6;
                var5 = var11.length();
                var3 += var11;
            }
        }
        else {
            while (par2ArrayOfObj[var4] instanceof String) {
                final String var12 = (String)par2ArrayOfObj[var4++];
                ++var6;
                var5 = var12.length();
                var3 += var12;
            }
        }
        final HashMap var13 = new HashMap();
        while (var4 < par2ArrayOfObj.length) {
            final Character var14 = (Character)par2ArrayOfObj[var4];
            ItemStack var15 = ItemStack.field_190927_a;
            if (par2ArrayOfObj[var4 + 1] instanceof Item) {
                var15 = new ItemStack((Item)par2ArrayOfObj[var4 + 1]);
            }
            else if (par2ArrayOfObj[var4 + 1] instanceof Block) {
                var15 = new ItemStack((Block)par2ArrayOfObj[var4 + 1], 1, -1);
            }
            else if (par2ArrayOfObj[var4 + 1] instanceof ItemStack) {
                var15 = (ItemStack)par2ArrayOfObj[var4 + 1];
            }
            var13.put(var14, var15);
            var4 += 2;
        }
        final NonNullList<Ingredient> ingredients = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (int var9 = 0; var9 < var5 * var6; ++var9) {
            final char var16 = var3.charAt(var9);
            if (var13.containsKey(var16)) {
                ingredients.add(var9, (Object)Ingredient.func_193369_a(new ItemStack[] { var13.get(var16).func_77946_l() }));
            }
            else {
                ingredients.add(var9, (Object)Ingredient.field_193370_a);
            }
        }
        final RecipeCarpentry newrecipe = new RecipeCarpentry(var5, var6, ingredients, par1ItemStack);
        newrecipe.copy(recipe);
        if (var5 == 4 || var6 == 4) {
            newrecipe.isGlobal = false;
        }
        return newrecipe;
    }
    
    public boolean func_77569_a(final InventoryCrafting inventoryCrafting, final World world) {
        for (int i = 0; i <= 4 - this.field_77576_b; ++i) {
            for (int j = 0; j <= 4 - this.field_77577_c; ++j) {
                if (this.checkMatch(inventoryCrafting, i, j, true)) {
                    return true;
                }
                if (this.checkMatch(inventoryCrafting, i, j, false)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting var1) {
        if (this.func_77571_b().func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        return this.func_77571_b().func_77946_l();
    }
    
    private boolean checkMatch(final InventoryCrafting inventoryCrafting, final int par2, final int par3, final boolean par4) {
        for (int i = 0; i < 4; ++i) {
            for (int j = 0; j < 4; ++j) {
                final int var7 = i - par2;
                final int var8 = j - par3;
                Ingredient ingredient = Ingredient.field_193370_a;
                if (var7 >= 0 && var8 >= 0 && var7 < this.field_77576_b && var8 < this.field_77577_c) {
                    if (par4) {
                        ingredient = (Ingredient)this.field_77574_d.get(this.field_77576_b - var7 - 1 + var8 * this.field_77576_b);
                    }
                    else {
                        ingredient = (Ingredient)this.field_77574_d.get(var7 + var8 * this.field_77576_b);
                    }
                }
                final ItemStack var9 = inventoryCrafting.func_70463_b(i, j);
                if (!var9.func_190926_b() || ingredient.func_193365_a().length == 0) {
                    return false;
                }
                final ItemStack var10 = ingredient.func_193365_a()[0];
                if ((!var9.func_190926_b() || !var10.func_190926_b()) && !NoppesUtilPlayer.compareItems(var10, var9, this.ignoreDamage, this.ignoreNBT)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inventoryCrafting) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191197_a(inventoryCrafting.func_70302_i_(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < list.size(); ++i) {
            final ItemStack itemstack = inventoryCrafting.func_70301_a(i);
            list.set(i, (Object)ForgeHooks.getContainerItem(itemstack));
        }
        return list;
    }
    
    public void copy(final RecipeCarpentry recipe) {
        this.id = recipe.id;
        this.name = recipe.name;
        this.availability = recipe.availability;
        this.isGlobal = recipe.isGlobal;
        this.ignoreDamage = recipe.ignoreDamage;
        this.ignoreNBT = recipe.ignoreNBT;
    }
    
    public ItemStack getCraftingItem(final int i) {
        if (this.field_77574_d == null || i >= this.field_77574_d.size()) {
            return ItemStack.field_190927_a;
        }
        final Ingredient ingredients = (Ingredient)this.field_77574_d.get(i);
        if (ingredients.func_193365_a().length == 0) {
            return ItemStack.field_190927_a;
        }
        return ingredients.func_193365_a()[0];
    }
    
    public boolean isValid() {
        if (this.field_77574_d.size() == 0 || this.func_77571_b().func_190926_b()) {
            return false;
        }
        for (final Ingredient ingredient : this.field_77574_d) {
            if (ingredient.func_193365_a().length > 0) {
                return true;
            }
        }
        return false;
    }
    
    public String getName() {
        return this.name;
    }
    
    public ItemStack getResult() {
        return this.func_77571_b();
    }
    
    public boolean isGlobal() {
        return this.isGlobal;
    }
    
    public void setIsGlobal(final boolean bo) {
        this.isGlobal = bo;
    }
    
    public boolean getIgnoreNBT() {
        return this.ignoreNBT;
    }
    
    public void setIgnoreNBT(final boolean bo) {
        this.ignoreNBT = bo;
    }
    
    public boolean getIgnoreDamage() {
        return this.ignoreDamage;
    }
    
    public void setIgnoreDamage(final boolean bo) {
        this.ignoreDamage = bo;
    }
    
    public void save() {
        try {
            RecipeController.instance.saveRecipe(this);
        }
        catch (final IOException ex) {}
    }
    
    public void delete() {
        RecipeController.instance.delete(this.id);
    }
    
    public int func_192403_f() {
        return this.field_77576_b;
    }
    
    public int func_192404_g() {
        return this.field_77577_c;
    }
    
    public ItemStack[] getRecipe() {
        final List<ItemStack> list = new ArrayList<ItemStack>();
        for (final Ingredient ingredient : this.field_77574_d) {
            if (ingredient.func_193365_a().length > 0) {
                list.add(ingredient.func_193365_a()[0]);
            }
        }
        return list.toArray(new ItemStack[list.size()]);
    }
    
    public void saves(final boolean bo) {
        this.savesRecipe = bo;
    }
    
    public boolean saves() {
        return this.savesRecipe;
    }
    
    public int getId() {
        return this.id;
    }
}
