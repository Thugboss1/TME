// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import forestry.core.utils.MigrationHelper;
import forestry.core.proxy.Proxies;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import forestry.core.utils.Log;
import java.util.Locale;
import forestry.modules.InternalModuleHandler;
import forestry.modules.ModuleManager;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraft.item.ItemBlock;

public abstract class BlockRegistry
{
    protected <T extends Block> void registerBlock(final T block, @Nullable final ItemBlock itemBlock, final String name) {
        if (ModuleManager.getInternalHandler().getStage() != InternalModuleHandler.Stage.REGISTER) {
            throw new RuntimeException("Tried to register Block outside of REGISTER");
        }
        if (!name.equals(name.toLowerCase(Locale.ENGLISH))) {
            Log.error("Name must be lowercase", new Object[0]);
        }
        block.func_149663_c("for." + name);
        block.setRegistryName(name);
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)block);
        Proxies.common.registerBlock(block);
        MigrationHelper.addBlockName(name);
        if (itemBlock != null) {
            itemBlock.setRegistryName(name);
            ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
            Proxies.common.registerItem((Item)itemBlock);
            MigrationHelper.addItemName(name);
        }
    }
    
    protected <T extends Block> void registerBlock(final T block, final String name) {
        this.registerBlock(block, null, name);
    }
    
    protected static void registerOreDictWildcard(final String oreDictName, final Block block) {
        OreDictionary.registerOre(oreDictName, new ItemStack(block, 1, 32767));
    }
}
