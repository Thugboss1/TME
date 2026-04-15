// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.tiles;

import forestry.worktable.gui.ContainerWorktable;
import net.minecraft.inventory.Container;
import forestry.worktable.gui.GuiWorktable;
import net.minecraft.client.gui.inventory.GuiContainer;
import java.util.List;
import forestry.core.utils.ItemStackUtil;
import forestry.core.inventory.wrappers.InventoryMapper;
import java.util.Iterator;
import net.minecraftforge.common.ForgeHooks;
import com.google.common.base.Preconditions;
import forestry.worktable.inventory.InventoryCraftingForestry;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.inventory.InventoryBasic;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import forestry.core.inventory.InventoryGhostCrafting;
import forestry.core.inventory.IInventoryAdapter;
import forestry.worktable.inventory.InventoryWorktable;
import javax.annotation.Nullable;
import forestry.worktable.recipes.MemorizedRecipe;
import forestry.core.inventory.InventoryAdapterTile;
import forestry.worktable.recipes.RecipeMemory;
import forestry.core.tiles.TileBase;

public class TileWorktable extends TileBase implements ICrafterWorktable
{
    private RecipeMemory recipeMemory;
    private final InventoryAdapterTile craftingDisplay;
    @Nullable
    private MemorizedRecipe currentRecipe;
    
    public TileWorktable() {
        this.setInternalInventory(new InventoryWorktable(this));
        this.craftingDisplay = new InventoryGhostCrafting(this, 10);
        this.recipeMemory = new RecipeMemory();
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.craftingDisplay.writeToNBT(nbttagcompound);
        this.recipeMemory.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.craftingDisplay.readFromNBT(nbttagcompound);
        this.recipeMemory = new RecipeMemory(nbttagcompound);
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        this.craftingDisplay.writeData(data);
        this.recipeMemory.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.craftingDisplay.readData(data);
        this.recipeMemory.readData(data);
    }
    
    public boolean hasRecipeConflict() {
        return this.currentRecipe != null && this.currentRecipe.hasRecipeConflict();
    }
    
    public void chooseNextConflictRecipe() {
        if (this.currentRecipe != null) {
            this.currentRecipe.incrementRecipe();
        }
    }
    
    public void choosePreviousConflictRecipe() {
        if (this.currentRecipe != null) {
            this.currentRecipe.decrementRecipe();
        }
    }
    
    @Override
    public ItemStack getResult(final InventoryCrafting inventoryCrafting, final World world) {
        if (this.currentRecipe != null) {
            return this.currentRecipe.getCraftingResult(inventoryCrafting, world);
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public boolean canTakeStack(final int craftingSlotIndex) {
        return craftingSlotIndex != 9 || this.canCraftCurrentRecipe();
    }
    
    private boolean canCraftCurrentRecipe() {
        return this.craftRecipe(true);
    }
    
    @Override
    public boolean onCraftingStart(final EntityPlayer player) {
        return this.craftRecipe(false);
    }
    
    private boolean craftRecipe(final boolean simulate) {
        if (this.currentRecipe == null) {
            return false;
        }
        final IRecipe selectedRecipe = this.currentRecipe.getSelectedRecipe();
        if (selectedRecipe == null) {
            return false;
        }
        final NonNullList<ItemStack> inventoryStacks = InventoryUtil.getStacks((IInventory)this);
        final InventoryCraftingForestry crafting = RecipeUtil.getCraftRecipe(this.currentRecipe.getCraftMatrix(), inventoryStacks, this.field_145850_b, selectedRecipe);
        if (crafting == null) {
            return false;
        }
        final NonNullList<ItemStack> recipeItems = InventoryUtil.getStacks((IInventory)crafting);
        IInventory inventory;
        if (simulate) {
            inventory = (IInventory)new InventoryBasic("copy", false, this.func_70302_i_());
            InventoryUtil.deepCopyInventoryContents((IInventory)this, inventory);
        }
        else {
            inventory = (IInventory)this;
        }
        if (!InventoryUtil.deleteExactSet(inventory, recipeItems)) {
            return false;
        }
        if (!simulate) {
            this.currentRecipe.setCraftMatrix(crafting);
            this.setCurrentRecipe(this.currentRecipe);
        }
        return true;
    }
    
    @Override
    public void onCraftingComplete(final EntityPlayer player) {
        Preconditions.checkNotNull((Object)this.currentRecipe);
        final IRecipe selectedRecipe = this.currentRecipe.getSelectedRecipe();
        Preconditions.checkNotNull((Object)selectedRecipe);
        ForgeHooks.setCraftingPlayer(player);
        final InventoryCraftingForestry craftMatrix = this.currentRecipe.getCraftMatrix();
        final NonNullList<ItemStack> remainingItems = (NonNullList<ItemStack>)selectedRecipe.func_179532_b((InventoryCrafting)craftMatrix.copy());
        ForgeHooks.setCraftingPlayer((EntityPlayer)null);
        for (final ItemStack remainingItem : remainingItems) {
            if (remainingItem != null && !remainingItem.func_190926_b() && !InventoryUtil.tryAddStack((IInventory)this, remainingItem, true)) {
                player.func_71019_a(remainingItem, false);
            }
        }
        if (!this.field_145850_b.field_72995_K) {
            this.recipeMemory.memorizeRecipe(this.field_145850_b.func_82737_E(), this.currentRecipe);
        }
    }
    
    @Nullable
    @Override
    public IRecipe getRecipeUsed() {
        if (this.currentRecipe == null) {
            return null;
        }
        return this.currentRecipe.getSelectedRecipe();
    }
    
    public RecipeMemory getMemory() {
        return this.recipeMemory;
    }
    
    public void chooseRecipeMemory(final int recipeIndex) {
        final MemorizedRecipe recipe = this.recipeMemory.getRecipe(recipeIndex);
        this.setCurrentRecipe(recipe);
    }
    
    private void setCraftingDisplay(final IInventory craftMatrix) {
        for (int slot = 0; slot < craftMatrix.func_70302_i_(); ++slot) {
            this.craftingDisplay.func_70299_a(slot, craftMatrix.func_70301_a(slot));
        }
    }
    
    public IInventory getCraftingDisplay() {
        return (IInventory)new InventoryMapper((IInventory)this.craftingDisplay, 0, 9);
    }
    
    public void clearCraftMatrix() {
        for (int slot = 0; slot < this.craftingDisplay.func_70302_i_(); ++slot) {
            this.craftingDisplay.func_70299_a(slot, ItemStack.field_190927_a);
        }
    }
    
    public void setCurrentRecipe(final InventoryCraftingForestry crafting) {
        final List<IRecipe> recipes = RecipeUtil.findMatchingRecipes(crafting, this.field_145850_b);
        final MemorizedRecipe recipe = recipes.isEmpty() ? null : new MemorizedRecipe(crafting, recipes);
        if (this.currentRecipe != null && recipe != null && recipe.hasRecipe(this.currentRecipe.getSelectedRecipe())) {
            final NonNullList<ItemStack> stacks = InventoryUtil.getStacks((IInventory)crafting);
            final NonNullList<ItemStack> currentStacks = InventoryUtil.getStacks((IInventory)this.currentRecipe.getCraftMatrix());
            if (ItemStackUtil.equalSets(stacks, currentStacks)) {
                return;
            }
        }
        this.setCurrentRecipe(recipe);
    }
    
    @Nullable
    public MemorizedRecipe getCurrentRecipe() {
        return this.currentRecipe;
    }
    
    public void setCurrentRecipe(@Nullable final MemorizedRecipe recipe) {
        this.currentRecipe = recipe;
        if (this.currentRecipe != null) {
            this.setCraftingDisplay((IInventory)this.currentRecipe.getCraftMatrix());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiWorktable(player, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerWorktable(player, this);
    }
}
