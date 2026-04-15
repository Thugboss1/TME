// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable;

import net.minecraft.block.Block;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.init.Items;
import forestry.worktable.network.PacketRegistryWorktable;
import forestry.core.network.IPacketRegistry;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.worktable.blocks.BlockRegistryWorktable;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "worktable", name = "Worktable", author = "Nedelosk", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.worktable.description")
public class ModuleWorktable extends BlankForestryModule
{
    @Nullable
    private static BlockRegistryWorktable blocks;
    
    public static BlockRegistryWorktable getBlocks() {
        Preconditions.checkNotNull((Object)ModuleWorktable.blocks);
        return ModuleWorktable.blocks;
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleWorktable.blocks = new BlockRegistryWorktable();
    }
    
    @Override
    public IPacketRegistry getPacketRegistry() {
        return new PacketRegistryWorktable();
    }
    
    @Override
    public void doInit() {
        final BlockRegistryWorktable blocks = getBlocks();
        blocks.worktable.init();
    }
    
    @Override
    public void registerRecipes() {
        final BlockRegistryWorktable blocks = getBlocks();
        RecipeUtil.addRecipe("worktable", blocks.worktable, "B", "W", "C", 'B', Items.field_151122_aG, 'W', "craftingTableWood", 'C', "chestWood");
    }
}
