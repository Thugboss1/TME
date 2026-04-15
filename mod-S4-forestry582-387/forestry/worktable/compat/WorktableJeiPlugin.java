// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.compat;

import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import forestry.worktable.blocks.BlockRegistryWorktable;
import forestry.core.utils.JeiUtil;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.google.common.base.Preconditions;
import forestry.worktable.ModuleWorktable;
import forestry.modules.ModuleHelper;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mezz.jei.api.IModPlugin;

@SideOnly(Side.CLIENT)
@JEIPlugin
public class WorktableJeiPlugin implements IModPlugin
{
    public void register(final IModRegistry registry) {
        if (!ModuleHelper.isEnabled("worktable")) {
            return;
        }
        final BlockRegistryWorktable blocks = ModuleWorktable.getBlocks();
        Preconditions.checkNotNull((Object)blocks);
        registry.addRecipeCatalyst((Object)new ItemStack((Block)blocks.worktable), new String[] { "minecraft.crafting" });
        final IRecipeTransferRegistry transferRegistry = registry.getRecipeTransferRegistry();
        transferRegistry.addRecipeTransferHandler((IRecipeTransferHandler)new WorktableRecipeTransferHandler(), "minecraft.crafting");
        JeiUtil.addDescription(registry, blocks.worktable);
    }
}
