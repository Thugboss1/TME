// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import java.util.Iterator;
import java.io.OutputStream;
import java.io.FileOutputStream;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import noppes.npcs.controllers.data.RecipesDefault;
import java.io.File;
import noppes.npcs.CustomNpcs;
import noppes.npcs.EventHooks;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistry;
import noppes.npcs.controllers.data.RecipeCarpentry;
import java.util.HashMap;
import noppes.npcs.api.handler.IRecipeHandler;

public class RecipeController implements IRecipeHandler
{
    public HashMap<Integer, RecipeCarpentry> globalRecipes;
    public HashMap<Integer, RecipeCarpentry> anvilRecipes;
    public static RecipeController instance;
    public static final int version = 1;
    public int nextId;
    public static HashMap<Integer, RecipeCarpentry> syncRecipes;
    public static IForgeRegistry<IRecipe> Registry;
    
    public RecipeController() {
        this.globalRecipes = new HashMap<Integer, RecipeCarpentry>();
        this.anvilRecipes = new HashMap<Integer, RecipeCarpentry>();
        this.nextId = 1;
        RecipeController.instance = this;
    }
    
    public void load() {
        this.loadCategories();
        this.reloadGlobalRecipes();
        EventHooks.onGlobalRecipesLoaded(this);
    }
    
    public void reloadGlobalRecipes() {
    }
    
    private void loadCategories() {
        final File saveDir = CustomNpcs.getWorldSaveDirectory();
        try {
            final File file = new File(saveDir, "recipes.dat");
            if (file.exists()) {
                this.loadCategories(file);
            }
            else {
                this.globalRecipes.clear();
                this.anvilRecipes.clear();
                this.loadDefaultRecipes(-1);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
            try {
                final File file2 = new File(saveDir, "recipes.dat_old");
                if (file2.exists()) {
                    this.loadCategories(file2);
                }
            }
            catch (final Exception ee) {
                e.printStackTrace();
            }
        }
    }
    
    private void loadDefaultRecipes(final int i) {
        if (i == 1) {
            return;
        }
        RecipesDefault.loadDefaultRecipes(i);
        this.saveCategories();
    }
    
    private void loadCategories(final File file) throws Exception {
        final NBTTagCompound nbttagcompound1 = CompressedStreamTools.func_74796_a((InputStream)new FileInputStream(file));
        this.nextId = nbttagcompound1.func_74762_e("LastId");
        final NBTTagList list = nbttagcompound1.func_150295_c("Data", 10);
        final HashMap<Integer, RecipeCarpentry> globalRecipes = new HashMap<Integer, RecipeCarpentry>();
        final HashMap<Integer, RecipeCarpentry> anvilRecipes = new HashMap<Integer, RecipeCarpentry>();
        if (list != null) {
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final RecipeCarpentry recipe = RecipeCarpentry.read(list.func_150305_b(i));
                if (recipe.isGlobal) {
                    globalRecipes.put(recipe.id, recipe);
                }
                else {
                    anvilRecipes.put(recipe.id, recipe);
                }
                if (recipe.id > this.nextId) {
                    this.nextId = recipe.id;
                }
            }
        }
        this.anvilRecipes = anvilRecipes;
        this.globalRecipes = globalRecipes;
        this.loadDefaultRecipes(nbttagcompound1.func_74762_e("Version"));
    }
    
    private void saveCategories() {
        try {
            final File saveDir = CustomNpcs.getWorldSaveDirectory();
            final NBTTagList list = new NBTTagList();
            for (final RecipeCarpentry recipe : this.globalRecipes.values()) {
                if (recipe.savesRecipe) {
                    list.func_74742_a((NBTBase)recipe.writeNBT());
                }
            }
            for (final RecipeCarpentry recipe : this.anvilRecipes.values()) {
                if (recipe.savesRecipe) {
                    list.func_74742_a((NBTBase)recipe.writeNBT());
                }
            }
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74782_a("Data", (NBTBase)list);
            nbttagcompound.func_74768_a("LastId", this.nextId);
            nbttagcompound.func_74768_a("Version", 1);
            final File file = new File(saveDir, "recipes.dat_new");
            final File file2 = new File(saveDir, "recipes.dat_old");
            final File file3 = new File(saveDir, "recipes.dat");
            CompressedStreamTools.func_74799_a(nbttagcompound, (OutputStream)new FileOutputStream(file));
            if (file2.exists()) {
                file2.delete();
            }
            file3.renameTo(file2);
            if (file3.exists()) {
                file3.delete();
            }
            file.renameTo(file3);
            if (file.exists()) {
                file.delete();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public RecipeCarpentry findMatchingRecipe(final InventoryCrafting inventoryCrafting) {
        for (final RecipeCarpentry recipe : this.anvilRecipes.values()) {
            if (recipe.isValid() && recipe.func_77569_a(inventoryCrafting, null)) {
                return recipe;
            }
        }
        return null;
    }
    
    public RecipeCarpentry getRecipe(final int id) {
        if (this.globalRecipes.containsKey(id)) {
            return this.globalRecipes.get(id);
        }
        if (this.anvilRecipes.containsKey(id)) {
            return this.anvilRecipes.get(id);
        }
        return null;
    }
    
    public RecipeCarpentry saveRecipe(final RecipeCarpentry recipe) throws IOException {
        final RecipeCarpentry current = this.getRecipe(recipe.id);
        if (current != null && !current.name.equals(recipe.name)) {
            while (this.containsRecipeName(recipe.name)) {
                recipe.name += "_";
            }
        }
        if (recipe.id == -1) {
            recipe.id = this.getUniqueId();
            while (this.containsRecipeName(recipe.name)) {
                recipe.name += "_";
            }
        }
        if (recipe.isGlobal) {
            this.anvilRecipes.remove(recipe.id);
            this.globalRecipes.put(recipe.id, recipe);
            Server.sendToAll(CustomNpcs.Server, EnumPacketClient.SYNC_UPDATE, 6, recipe.writeNBT());
        }
        else {
            this.globalRecipes.remove(recipe.id);
            this.anvilRecipes.put(recipe.id, recipe);
            Server.sendToAll(CustomNpcs.Server, EnumPacketClient.SYNC_UPDATE, 7, recipe.writeNBT());
        }
        this.saveCategories();
        this.reloadGlobalRecipes();
        return recipe;
    }
    
    private int getUniqueId() {
        return ++this.nextId;
    }
    
    private boolean containsRecipeName(String name) {
        name = name.toLowerCase();
        for (final RecipeCarpentry recipe : this.globalRecipes.values()) {
            if (recipe.name.toLowerCase().equals(name)) {
                return true;
            }
        }
        for (final RecipeCarpentry recipe : this.anvilRecipes.values()) {
            if (recipe.name.toLowerCase().equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public RecipeCarpentry delete(final int id) {
        final RecipeCarpentry recipe = this.getRecipe(id);
        if (recipe == null) {
            return null;
        }
        this.globalRecipes.remove(recipe.id);
        this.anvilRecipes.remove(recipe.id);
        if (recipe.isGlobal) {
            Server.sendToAll(CustomNpcs.Server, EnumPacketClient.SYNC_REMOVE, 6, id);
        }
        else {
            Server.sendToAll(CustomNpcs.Server, EnumPacketClient.SYNC_REMOVE, 7, id);
        }
        this.saveCategories();
        this.reloadGlobalRecipes();
        recipe.id = -1;
        return recipe;
    }
    
    @Override
    public List<noppes.npcs.api.handler.data.IRecipe> getGlobalList() {
        return new ArrayList<noppes.npcs.api.handler.data.IRecipe>(this.globalRecipes.values());
    }
    
    @Override
    public List<noppes.npcs.api.handler.data.IRecipe> getCarpentryList() {
        return new ArrayList<noppes.npcs.api.handler.data.IRecipe>(this.anvilRecipes.values());
    }
    
    @Override
    public noppes.npcs.api.handler.data.IRecipe addRecipe(final String name, final boolean global, final ItemStack result, final Object... objects) {
        RecipeCarpentry recipe = new RecipeCarpentry(name);
        recipe.isGlobal = global;
        recipe = RecipeCarpentry.createRecipe(recipe, result, objects);
        try {
            return this.saveRecipe(recipe);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return recipe;
        }
    }
    
    @Override
    public noppes.npcs.api.handler.data.IRecipe addRecipe(final String name, final boolean global, final ItemStack result, final int width, final int height, final ItemStack... objects) {
        final NonNullList<Ingredient> list = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (final ItemStack item : objects) {
            if (!item.func_190926_b()) {
                list.add((Object)Ingredient.func_193369_a(new ItemStack[] { item }));
            }
        }
        final RecipeCarpentry recipe = new RecipeCarpentry(width, height, list, result);
        recipe.isGlobal = global;
        recipe.name = name;
        try {
            return this.saveRecipe(recipe);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return recipe;
        }
    }
    
    static {
        RecipeController.syncRecipes = new HashMap<Integer, RecipeCarpentry>();
    }
}
