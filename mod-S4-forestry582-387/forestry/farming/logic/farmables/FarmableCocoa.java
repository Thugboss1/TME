// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import net.minecraft.init.Items;
import forestry.core.utils.BlockUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCocoa;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class FarmableCocoa extends FarmableAgingCrop
{
    public static final Item COCOA_SEED;
    public static final int COCOA_META = 3;
    
    public FarmableCocoa() {
        super(new ItemStack(FarmableCocoa.COCOA_SEED, 1, 3), Blocks.field_150375_by, new ItemStack(FarmableCocoa.COCOA_SEED, 1, 3), (IProperty<Integer>)BlockCocoa.field_176501_a, 2, null);
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        return BlockUtil.tryPlantCocoaPod(world, pos);
    }
    
    static {
        COCOA_SEED = Items.field_151100_aR;
    }
}
