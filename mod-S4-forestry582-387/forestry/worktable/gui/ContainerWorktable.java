// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.gui;

import forestry.worktable.network.packets.PacketWorktableRecipeRequest;
import forestry.worktable.recipes.MemorizedRecipe;
import forestry.worktable.recipes.RecipeMemory;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketGuiSelectRequest;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import forestry.core.utils.ItemStackUtil;
import forestry.worktable.network.packets.PacketWorktableMemoryUpdate;
import forestry.core.network.IForestryPacketClient;
import forestry.worktable.network.packets.PacketWorktableRecipeUpdate;
import net.minecraft.inventory.IInventory;
import forestry.worktable.tiles.ICrafterWorktable;
import forestry.core.gui.slots.SlotCrafter;
import forestry.core.gui.slots.SlotCraftMatrix;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import forestry.worktable.inventory.InventoryCraftingForestry;
import forestry.core.gui.IGuiSelectable;
import forestry.core.gui.IContainerCrafting;
import forestry.worktable.tiles.TileWorktable;
import forestry.core.gui.ContainerTile;

public class ContainerWorktable extends ContainerTile<TileWorktable> implements IContainerCrafting, IGuiSelectable
{
    private final InventoryCraftingForestry craftMatrix;
    private long lastMemoryUpdate;
    private boolean craftMatrixChanged;
    
    public ContainerWorktable(final EntityPlayer player, final TileWorktable tile) {
        super(tile, player.field_71071_by, 8, 136);
        this.craftMatrix = new InventoryCraftingForestry(this);
        this.craftMatrixChanged = false;
        final IInventory craftingDisplay = tile.getCraftingDisplay();
        final IInventory internalInventory = (IInventory)tile.getInternalInventory();
        for (int i = 0; i < 2; ++i) {
            for (int k = 0; k < 9; ++k) {
                this.func_75146_a(new Slot(internalInventory, 0 + k + i * 9, 8 + k * 18, 90 + i * 18));
            }
        }
        for (int l = 0; l < 3; ++l) {
            for (int k2 = 0; k2 < 3; ++k2) {
                this.func_75146_a(new SlotCraftMatrix(this, craftingDisplay, k2 + l * 3, 11 + k2 * 18, 20 + l * 18));
            }
        }
        this.func_75146_a(new SlotCrafter(player, this.craftMatrix, craftingDisplay, tile, 9, 77, 38));
        for (int i = 0; i < this.craftMatrix.func_70302_i_(); ++i) {
            this.onCraftMatrixChanged(tile.getCraftingDisplay(), i);
        }
    }
    
    @Override
    public void func_75142_b() {
        if (this.craftMatrixChanged) {
            this.craftMatrixChanged = false;
            ((TileWorktable)this.tile).setCurrentRecipe(this.craftMatrix);
            this.sendPacketToListeners(new PacketWorktableRecipeUpdate((TileWorktable)this.tile));
        }
        super.func_75142_b();
        if (this.lastMemoryUpdate != ((TileWorktable)this.tile).getMemory().getLastUpdate()) {
            this.lastMemoryUpdate = ((TileWorktable)this.tile).getMemory().getLastUpdate();
            this.sendPacketToListeners(new PacketWorktableMemoryUpdate((TileWorktable)this.tile));
        }
    }
    
    public void updateCraftMatrix() {
        final IInventory crafting = ((TileWorktable)this.tile).getCraftingDisplay();
        for (int i = 0; i < crafting.func_70302_i_(); ++i) {
            this.onCraftMatrixChanged(crafting, i);
        }
    }
    
    @Override
    public void onCraftMatrixChanged(final IInventory iinventory, final int slot) {
        if (slot >= this.craftMatrix.func_70302_i_()) {
            return;
        }
        final ItemStack stack = iinventory.func_70301_a(slot);
        final ItemStack currentStack = this.craftMatrix.func_70301_a(slot);
        if (!ItemStackUtil.isIdenticalItem(stack, currentStack)) {
            this.craftMatrix.func_70299_a(slot, stack);
        }
    }
    
    public void func_75130_a(final IInventory iinventory) {
        this.craftMatrixChanged = true;
    }
    
    @SideOnly(Side.CLIENT)
    public static void clearRecipe() {
        sendRecipeClick(-1, 0);
    }
    
    @SideOnly(Side.CLIENT)
    public static void sendRecipeClick(final int mouseButton, final int recipeIndex) {
        NetworkUtil.sendToServer(new PacketGuiSelectRequest(mouseButton, recipeIndex));
    }
    
    @Override
    public void handleSelectionRequest(final EntityPlayerMP player, final int primary, final int secondary) {
        switch (primary) {
            case -1: {
                ((TileWorktable)this.tile).clearCraftMatrix();
                this.updateCraftMatrix();
                this.sendPacketToListeners(new PacketWorktableRecipeUpdate((TileWorktable)this.tile));
                break;
            }
            case 0: {
                ((TileWorktable)this.tile).chooseRecipeMemory(secondary);
                this.updateCraftMatrix();
                this.sendPacketToListeners(new PacketWorktableRecipeUpdate((TileWorktable)this.tile));
                break;
            }
            case 1: {
                final long time = player.field_70170_p.func_82737_E();
                final RecipeMemory memory = ((TileWorktable)this.tile).getMemory();
                memory.toggleLock(time, secondary);
                break;
            }
            case 100: {
                ((TileWorktable)this.tile).choosePreviousConflictRecipe();
                this.sendPacketToListeners(new PacketWorktableRecipeUpdate((TileWorktable)this.tile));
                break;
            }
            case 101: {
                ((TileWorktable)this.tile).chooseNextConflictRecipe();
                this.sendPacketToListeners(new PacketWorktableRecipeUpdate((TileWorktable)this.tile));
                break;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void sendWorktableRecipeRequest(final MemorizedRecipe recipe) {
        NetworkUtil.sendToServer(new PacketWorktableRecipeRequest((TileWorktable)this.tile, recipe));
    }
}
