// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.decor;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import net.minecraft.init.Blocks;
import binnie.extratrees.wood.planks.IPlankType;
import binnie.extratrees.wood.WoodManager;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class MultiFenceRecipeEmbedded extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    private ItemStack cached;
    
    public MultiFenceRecipeEmbedded() {
        this.cached = ItemStack.field_190927_a;
        this.setRegistryName(new ResourceLocation("extratrees", "multi_fence_embedded"));
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        for (int row = 0; row < 3; ++row) {
            final ItemStack a = inv.func_70301_a(row * 3);
            final ItemStack b = inv.func_70301_a(row * 3 + 1);
            final ItemStack c = inv.func_70301_a(row * 3 + 2);
            if (!a.func_190926_b() && !b.func_190926_b() && !c.func_190926_b()) {
                final FenceType type = WoodManager.getFenceType(a);
                final FenceType typeSecond = WoodManager.getFenceType(c);
                if (type != null && type.equals(typeSecond) && !type.isEmbossed()) {
                    final FenceDescription fenceDescription = WoodManager.getFenceDescription(a);
                    if (fenceDescription != null) {
                        final IPlankType descPlankType = fenceDescription.getPlankType();
                        final IPlankType plankType = WoodManager.getPlankType(b);
                        if (descPlankType == plankType) {
                            this.cached = WoodManager.getFence(descPlankType, fenceDescription.getSecondaryPlankType(), new FenceType(type.getSize(), type.isSolid(), true), 2);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        return this.func_77571_b();
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 3 && height >= 3;
    }
    
    public ItemStack func_77571_b() {
        return this.cached.func_190926_b() ? new ItemStack(Blocks.field_180407_aO) : this.cached;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
    }
}
