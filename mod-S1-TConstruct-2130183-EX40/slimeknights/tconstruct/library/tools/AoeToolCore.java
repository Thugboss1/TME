// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tools;

import slimeknights.tconstruct.library.utils.ToolHelper;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.tinkering.Category;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;

public abstract class AoeToolCore extends TinkerToolCore implements IAoeTool
{
    public AoeToolCore(final PartMaterialType... requiredComponents) {
        super(requiredComponents);
        this.addCategory(Category.AOE);
    }
    
    @Override
    public ImmutableList<BlockPos> getAOEBlocks(final ItemStack stack, final World world, final EntityPlayer player, final BlockPos origin) {
        return ToolHelper.calcAOEBlocks(stack, world, player, origin, 1, 1, 1);
    }
    
    @Override
    public boolean isAoeHarvestTool() {
        return true;
    }
}
