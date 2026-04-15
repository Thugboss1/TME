// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import java.util.function.Consumer;
import java.util.function.Predicate;
import com.brandon3055.brandonscore.utils.DataUtils;
import java.util.Objects;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import com.brandon3055.draconicevolution.blocks.tileentity.TileStabilizedSpawner;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.items.ItemCore;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.crafting.IRecipe;

public class RecipeEIOStabilization implements IRecipe
{
    public Item cachedCore;
    private Item brokenSpawner;
    private ResourceLocation name;
    
    public RecipeEIOStabilization(final Item brokenSpawner) {
        this.cachedCore = null;
        this.brokenSpawner = brokenSpawner;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        boolean foundSpawner = false;
        boolean foundCore = false;
        Item foundCoreItem = null;
        for (int i = 0; i < inv.func_174923_h(); ++i) {
            for (int j = 0; j < inv.func_174922_i(); ++j) {
                final ItemStack itemstack = inv.func_70463_b(j, i);
                if (!itemstack.func_190926_b()) {
                    boolean flag = false;
                    if (itemstack.func_77973_b() instanceof ItemCore && !foundCore) {
                        flag = (foundCore = true);
                        foundCoreItem = itemstack.func_77973_b();
                    }
                    else if (itemstack.func_77973_b() == this.brokenSpawner && !foundSpawner) {
                        flag = (foundSpawner = true);
                    }
                    if (!flag) {
                        return false;
                    }
                }
            }
        }
        final boolean valid = foundSpawner && foundCore;
        if (valid) {
            this.cachedCore = foundCoreItem;
        }
        return valid;
    }
    
    @Nullable
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack spawner = ItemStack.field_190927_a;
        ItemStack core = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_174923_h(); ++i) {
            for (int j = 0; j < inv.func_174922_i(); ++j) {
                final ItemStack itemstack = inv.func_70463_b(j, i);
                if (!itemstack.func_190926_b()) {
                    LogHelper.dev((Object)(itemstack + " " + itemstack.func_77978_p()));
                    boolean flag = false;
                    if (itemstack.func_77973_b() instanceof ItemCore && core.func_190926_b()) {
                        core = itemstack;
                        flag = true;
                    }
                    else if (itemstack.func_77973_b() == this.brokenSpawner && spawner.func_190926_b()) {
                        spawner = itemstack;
                        flag = true;
                    }
                    if (!flag) {
                        return ItemStack.field_190927_a;
                    }
                }
            }
        }
        if (spawner.func_190926_b() || core.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack output = new ItemStack((Block)DEFeatures.stabilizedSpawner);
        final String name = (spawner.func_77942_o() && spawner.func_77978_p().func_74764_b("entityId")) ? spawner.func_77978_p().func_74779_i("entityId") : null;
        final TileStabilizedSpawner.SpawnerTier tier = (core.func_77973_b() == DEFeatures.draconicCore) ? TileStabilizedSpawner.SpawnerTier.BASIC : ((core.func_77973_b() == DEFeatures.wyvernCore) ? TileStabilizedSpawner.SpawnerTier.WYVERN : ((core.func_77973_b() == DEFeatures.awakenedCore) ? TileStabilizedSpawner.SpawnerTier.DRACONIC : TileStabilizedSpawner.SpawnerTier.CHAOTIC));
        DEFeatures.stabilizedSpawner.setStackData(output, name, tier);
        this.cachedCore = core.func_77973_b();
        return output;
    }
    
    @Nullable
    public ItemStack func_77571_b() {
        return new ItemStack((Block)DEFeatures.stabilizedSpawner);
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final ItemStack[] aitemstack = new ItemStack[inv.func_70302_i_()];
        for (int i = 0; i < aitemstack.length; ++i) {
            final ItemStack itemstack = inv.func_70301_a(i);
            aitemstack[i] = ForgeHooks.getContainerItem(itemstack);
        }
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        DataUtils.forEachMatch((Object[])aitemstack, (Predicate)Objects::nonNull, (Consumer)list::add);
        return list;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2 || height >= 2;
    }
    
    public IRecipe setRegistryName(final ResourceLocation name) {
        this.name = name;
        return (IRecipe)this;
    }
    
    @Nullable
    public ResourceLocation getRegistryName() {
        return this.name;
    }
    
    public Class<IRecipe> getRegistryType() {
        return IRecipe.class;
    }
}
