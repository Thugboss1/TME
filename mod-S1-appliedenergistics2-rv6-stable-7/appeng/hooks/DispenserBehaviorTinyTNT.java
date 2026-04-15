// 
// Decompiled by Procyon v0.6.0
// 

package appeng.hooks;

import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import appeng.entity.EntityTinyTNTPrimed;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public final class DispenserBehaviorTinyTNT extends BehaviorDefaultDispenseItem
{
    protected ItemStack func_82487_b(final IBlockSource dispenser, final ItemStack dispensedItem) {
        final EnumFacing enumfacing = (EnumFacing)dispenser.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
        final World world = dispenser.func_82618_k();
        final int i = dispenser.func_180699_d().func_177958_n() + enumfacing.func_82601_c();
        final int j = dispenser.func_180699_d().func_177956_o() + enumfacing.func_96559_d();
        final int k = dispenser.func_180699_d().func_177952_p() + enumfacing.func_82599_e();
        final EntityTinyTNTPrimed primedTinyTNTEntity = new EntityTinyTNTPrimed(world, i + 0.5f, j + 0.5f, k + 0.5f, null);
        world.func_72838_d((Entity)primedTinyTNTEntity);
        dispensedItem.func_190920_e(dispensedItem.func_190916_E() - 1);
        return dispensedItem;
    }
}
