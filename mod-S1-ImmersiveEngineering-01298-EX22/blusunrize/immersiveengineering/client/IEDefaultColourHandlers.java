// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client;

import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.renderer.color.IItemColor;

public class IEDefaultColourHandlers implements IItemColor, IBlockColor
{
    public static IEDefaultColourHandlers INSTANCE;
    
    public int func_186720_a(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        if (state.func_177230_c() instanceof IEBlockInterfaces.IColouredBlock) {
            return ((IEBlockInterfaces.IColouredBlock)state.func_177230_c()).getRenderColour(state, worldIn, pos, tintIndex);
        }
        return 16777215;
    }
    
    public int func_186726_a(final ItemStack stack, final int tintIndex) {
        if (stack.func_77973_b() instanceof IEItemInterfaces.IColouredItem) {
            return ((IEItemInterfaces.IColouredItem)stack.func_77973_b()).getColourForIEItem(stack, tintIndex);
        }
        return 16777215;
    }
    
    static {
        IEDefaultColourHandlers.INSTANCE = new IEDefaultColourHandlers();
    }
}
