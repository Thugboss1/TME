// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import forestry.api.storage.BackpackManager;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import forestry.core.utils.Log;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import forestry.core.utils.ModUtil;
import forestry.modules.BlankForestryModule;

public abstract class CompatPlugin extends BlankForestryModule
{
    protected final String modName;
    protected final String modID;
    
    public CompatPlugin(final String modName, final String modID) {
        this.modName = modName;
        this.modID = modID;
    }
    
    @Override
    public final boolean isAvailable() {
        return ModUtil.isModLoaded(this.modID);
    }
    
    @Override
    public final String getFailMessage() {
        return this.modName + " not found";
    }
    
    @Nullable
    protected ItemStack getItemStack(@Nonnull final String itemName) {
        return this.getItemStack(itemName, 0);
    }
    
    @Nullable
    protected ItemStack getItemStack(@Nonnull final String itemName, final int meta) {
        final Item item = this.getItem(itemName);
        if (item == null) {
            return null;
        }
        return new ItemStack(item, 1, meta);
    }
    
    @Nullable
    protected Block getBlock(@Nonnull final String blockName) {
        final ResourceLocation key = new ResourceLocation(this.modID, blockName);
        if (ForgeRegistries.BLOCKS.containsKey(key)) {
            return (Block)ForgeRegistries.BLOCKS.getValue(key);
        }
        Log.debug("Could not find block {}", key);
        return null;
    }
    
    @Nullable
    protected Item getItem(final String itemName) {
        final ResourceLocation key = new ResourceLocation(this.modID, itemName);
        if (ForgeRegistries.ITEMS.containsKey(key)) {
            return (Item)ForgeRegistries.ITEMS.getValue(key);
        }
        Log.debug("Could not find item {}", key);
        return null;
    }
    
    @Nullable
    protected Fluid getFluid(final String fluidName) {
        final Fluid fluid = FluidRegistry.getFluid(fluidName);
        if (fluid == null) {
            Log.debug("Could not find fluid {}", fluidName);
        }
        return fluid;
    }
    
    protected void addBlocksToBackpack(final String backpackUid, final String... blockNames) {
        for (final String blockName : blockNames) {
            final Block block = this.getBlock(blockName);
            if (block != null) {
                final Item item = Item.func_150898_a(block);
                final ItemStack blockStack = new ItemStack(item, 1, 32767);
                if (!blockStack.func_190926_b()) {
                    BackpackManager.backpackInterface.addItemToForestryBackpack(backpackUid, blockStack);
                }
                else {
                    Log.warning("Could not find an item for block: {}", blockName);
                }
            }
            else {
                Log.warning("Missing block: {}", blockName);
            }
        }
    }
}
