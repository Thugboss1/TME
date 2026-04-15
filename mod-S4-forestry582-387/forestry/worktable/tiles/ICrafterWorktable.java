// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.tiles;

import javax.annotation.Nullable;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;

public interface ICrafterWorktable
{
    ItemStack getResult(final InventoryCrafting p0, final World p1);
    
    boolean canTakeStack(final int p0);
    
    boolean onCraftingStart(final EntityPlayer p0);
    
    void onCraftingComplete(final EntityPlayer p0);
    
    @Nullable
    IRecipe getRecipeUsed();
}
