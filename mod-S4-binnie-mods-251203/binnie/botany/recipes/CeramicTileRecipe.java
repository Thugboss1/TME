// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.recipes;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import java.util.List;
import binnie.botany.ceramic.brick.CeramicBrickType;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import binnie.botany.modules.ModuleCeramic;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class CeramicTileRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    private ItemStack cached;
    
    public CeramicTileRecipe() {
        this.cached = ItemStack.field_190927_a;
        this.setRegistryName(new ResourceLocation("botany", "ceramic_tile"));
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        this.cached = this.func_77572_b(inv);
        return !this.cached.func_190926_b();
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        final Item ceramicBlock = Item.func_150898_a((Block)ModuleCeramic.ceramic);
        final Item ceramicTile = Item.func_150898_a((Block)ModuleCeramic.ceramicTile);
        final Item ceramicBrick = Item.func_150898_a((Block)ModuleCeramic.ceramicBrick);
        final Item mortar = ModuleCeramic.misc;
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        int ix = -1;
        int iy = -1;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b()) {
                final int x = i / 3;
                final int y = i % 3;
                if (ix == -1) {
                    ix = x;
                    iy = y;
                }
                if (x - ix >= 2 || y - iy >= 2 || y < iy || x < ix) {
                    return ItemStack.field_190927_a;
                }
                if (stack.func_77973_b() != ceramicBlock && stack.func_77973_b() != ceramicTile && stack.func_77973_b() != ceramicBrick && stack.func_77973_b() != mortar) {
                    return ItemStack.field_190927_a;
                }
                stacks.add(stack);
            }
        }
        for (final CeramicBrickType type : CeramicBrickType.VALUES) {
            final ItemStack result = type.getRecipe(stacks);
            if (!result.func_190926_b()) {
                return result;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2 && height >= 2;
    }
    
    public ItemStack func_77571_b() {
        return this.cached;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
    }
}
