// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util;

import net.minecraft.dispenser.IPosition;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import cofh.thermalexpansion.entity.projectile.EntityMorb;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockDispenser;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;

public class BehaviorMorbDispense extends BehaviorDefaultDispenseItem
{
    protected ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
        final World world = source.func_82618_k();
        final IPosition pos = BlockDispenser.func_149939_a(source);
        final EnumFacing facing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
        final EntityMorb morb = new EntityMorb(world, pos.func_82615_a(), pos.func_82617_b(), pos.func_82616_c(), (byte)ItemHelper.getItemDamage(stack), stack.func_77942_o() ? stack.func_77978_p() : new NBTTagCompound());
        morb.func_70186_c((double)facing.func_82601_c(), (double)(facing.func_96559_d() + 0.1f), (double)facing.func_82599_e(), this.getProjectileVelocity(), this.getProjectileInaccuracy());
        world.func_72838_d((Entity)morb);
        stack.func_190918_g(1);
        return stack;
    }
    
    protected void func_82485_a(final IBlockSource source) {
        source.func_82618_k().func_175718_b(1002, source.func_180699_d(), 0);
    }
    
    protected float getProjectileInaccuracy() {
        return 6.0f;
    }
    
    protected float getProjectileVelocity() {
        return 1.1f;
    }
}
