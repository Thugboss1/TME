// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.block;

import ic2.core.block.EntityIC2Explosive;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import ic2.core.block.EntityItnt;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDispenser;
import net.minecraft.util.EnumFacing;
import ic2.core.util.StackUtil;
import ic2.core.ref.TeBlock;
import ic2.core.ref.BlockName;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class BehaviorTeBlockDispense extends BehaviorDefaultDispenseItem
{
    protected ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
        if (!StackUtil.checkItemEquality(stack, BlockName.te.getItemStack(TeBlock.itnt))) {
            return stack;
        }
        final World world = source.func_82618_k();
        final BlockPos pos = source.func_180699_d().func_177972_a((EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a));
        assert !world.field_72995_K;
        final EntityIC2Explosive entity = new EntityItnt(world, pos.func_177958_n() + 0.5, pos.func_177956_o(), pos.func_177952_p() + 0.5);
        world.func_175698_g(pos);
        world.func_72838_d((Entity)entity);
        world.func_184148_a((EntityPlayer)null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, SoundEvents.field_187904_gd, SoundCategory.BLOCKS, 1.0f, 1.0f);
        return StackUtil.decSize(stack);
    }
}
