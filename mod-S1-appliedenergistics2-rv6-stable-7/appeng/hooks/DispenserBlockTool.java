// 
// Decompiled by Procyon v0.6.0
// 

package appeng.hooks;

import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.util.EnumHand;
import appeng.util.Platform;
import net.minecraft.world.WorldServer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public final class DispenserBlockTool extends BehaviorDefaultDispenseItem
{
    protected ItemStack func_82487_b(final IBlockSource dispenser, final ItemStack dispensedItem) {
        final Item i = dispensedItem.func_77973_b();
        if (i instanceof IBlockTool) {
            final EnumFacing enumfacing = (EnumFacing)dispenser.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
            final IBlockTool tm = (IBlockTool)i;
            final World w = dispenser.func_82618_k();
            if (w instanceof WorldServer) {
                tm.onItemUse(dispensedItem, Platform.getPlayer((WorldServer)w), w, dispenser.func_180699_d().func_177972_a(enumfacing), EnumHand.MAIN_HAND, enumfacing, 0.5f, 0.5f, 0.5f);
            }
        }
        return dispensedItem;
    }
}
