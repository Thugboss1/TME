// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.core.CreativeTabForestry;
import net.minecraft.block.state.IBlockState;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.BlockStairs;

public class BlockAshStairs extends BlockStairs implements IItemModelRegister
{
    public BlockAshStairs(final IBlockState modelState) {
        super(modelState);
        this.func_149647_a(CreativeTabForestry.tabForestry);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
}
