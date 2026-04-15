// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.game;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.definitions.IDefinitions;
import appeng.api.AEApi;
import appeng.items.parts.ItemFacade;
import appeng.api.definitions.IComparableDefinition;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class FacadeRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    private final IComparableDefinition anchor;
    private final ItemFacade facade;
    
    public FacadeRecipe(final ItemFacade facade) {
        this.facade = facade;
        final IDefinitions definitions = AEApi.instance().definitions();
        this.anchor = definitions.parts().cableAnchor();
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World w) {
        return !this.getOutput((IInventory)inv, false).func_190926_b();
    }
    
    @Nullable
    private ItemStack getOutput(final IInventory inv, final boolean createFacade) {
        if (inv.func_70301_a(0).func_190926_b() && inv.func_70301_a(2).func_190926_b() && inv.func_70301_a(6).func_190926_b() && inv.func_70301_a(8).func_190926_b() && this.anchor.isSameAs(inv.func_70301_a(1)) && this.anchor.isSameAs(inv.func_70301_a(3)) && this.anchor.isSameAs(inv.func_70301_a(5)) && this.anchor.isSameAs(inv.func_70301_a(7))) {
            final ItemStack facades = this.facade.createFacadeForItem(inv.func_70301_a(4), !createFacade);
            if (!facades.func_190926_b() && createFacade) {
                facades.func_190920_e(4);
            }
            return facades;
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        return this.getOutput((IInventory)inv, true);
    }
    
    public boolean func_194133_a(final int i, final int i1) {
        return false;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
    }
}
