// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import net.minecraft.inventory.InventoryCrafting;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.recipes.ICraftingInventory;
import javax.annotation.Nullable;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import crafttweaker.api.recipes.IRecipeAction;
import crafttweaker.api.recipes.IRecipeFunction;
import crafttweaker.api.item.IItemStack;
import net.minecraft.item.ItemStack;
import crafttweaker.api.recipes.ICraftingRecipe;
import net.minecraft.item.crafting.IRecipe;

public abstract class MCRecipeBase implements IRecipe, ICraftingRecipe
{
    protected final ItemStack outputStack;
    protected final IItemStack output;
    protected final IRecipeFunction recipeFunction;
    protected final IRecipeAction recipeAction;
    protected final boolean hidden;
    protected NonNullList<Ingredient> ingredientList;
    protected ResourceLocation recipeNameLocation;
    
    MCRecipeBase(final IItemStack output, final NonNullList<Ingredient> ingredientList, final IRecipeFunction recipeFunction, final IRecipeAction recipeAction, final boolean hidden) {
        this.recipeNameLocation = new ResourceLocation("crafttweaker", "unInitializedRecipeName");
        this.output = output;
        this.outputStack = CraftTweakerMC.getItemStack(output);
        this.ingredientList = ingredientList;
        this.recipeFunction = recipeFunction;
        this.recipeAction = recipeAction;
        this.hidden = hidden;
    }
    
    public ItemStack func_77571_b() {
        return this.outputStack.func_77946_l();
    }
    
    public NonNullList<Ingredient> func_192400_c() {
        return this.ingredientList;
    }
    
    public boolean func_192399_d() {
        return this.hidden;
    }
    
    public String func_193358_e() {
        return "";
    }
    
    public IRecipe setRegistryName(final ResourceLocation name) {
        this.recipeNameLocation = name;
        return (IRecipe)this;
    }
    
    @Nullable
    public ResourceLocation getRegistryName() {
        return this.recipeNameLocation;
    }
    
    public Class<IRecipe> getRegistryType() {
        return IRecipe.class;
    }
    
    public IRecipeAction getRecipeAction() {
        return this.recipeAction;
    }
    
    public boolean hasRecipeAction() {
        return this.recipeAction != null;
    }
    
    public boolean hasRecipeFunction() {
        return this.recipeFunction != null;
    }
    
    public boolean isHidden() {
        return this.hidden;
    }
    
    public String getFullResourceName() {
        return String.valueOf(this.getRegistryName());
    }
    
    public String getResourceDomain() {
        return (this.getRegistryName() == null) ? "null" : this.getRegistryName().func_110624_b();
    }
    
    public String getName() {
        return (this.getRegistryName() != null) ? this.getRegistryName().func_110623_a() : "null";
    }
    
    public IItemStack getOutput() {
        return this.output;
    }
    
    public boolean isVisible() {
        return !this.func_192399_d();
    }
    
    public void applyTransformers(final ICraftingInventory inventory, final IPlayer byPlayer) {
        if (inventory.getInternal() instanceof InventoryCrafting) {
            this.applyTransformers((InventoryCrafting)inventory.getInternal(), byPlayer);
        }
    }
    
    public abstract void applyTransformers(final InventoryCrafting p0, final IPlayer p1);
    
    public boolean matches(final ICraftingInventory inventory) {
        return inventory.getInternal() instanceof InventoryCrafting && this.func_77569_a((InventoryCrafting)inventory.getInternal(), (inventory.getPlayer() == null) ? null : CraftTweakerMC.getWorld(inventory.getPlayer().getWorld()));
    }
    
    public IItemStack getCraftingResult(final ICraftingInventory inventory) {
        if (inventory.getInternal() instanceof InventoryCrafting) {
            return CraftTweakerMC.getIItemStack(this.func_77572_b((InventoryCrafting)inventory));
        }
        return null;
    }
    
    public abstract MCRecipeBase update();
}
