// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.block;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockNoImpetusNodeNBT extends ItemBlock
{
    public ItemBlockNoImpetusNodeNBT(final Block block) {
        super(block);
    }
    
    protected void setTileEntityNBTCustom(final World world, @Nullable final EntityPlayer player, final BlockPos pos, final ItemStack stack) {
        if (!world.field_72995_K) {
            final NBTTagCompound tag = stack.func_179543_a("BlockEntityTag");
            if (tag != null) {
                final TileEntity tile = world.func_175625_s(pos);
                if (tile != null && (!tile.func_183000_F() || (player != null && player.func_189808_dh()))) {
                    final NBTTagCompound nbttagcompound1 = tile.func_189515_b(new NBTTagCompound());
                    final NBTTagCompound nbttagcompound2 = nbttagcompound1.func_74737_b();
                    tag.func_82580_o("node");
                    nbttagcompound1.func_179237_a(tag);
                    nbttagcompound1.func_74768_a("x", pos.func_177958_n());
                    nbttagcompound1.func_74768_a("y", pos.func_177956_o());
                    nbttagcompound1.func_74768_a("z", pos.func_177952_p());
                    if (!nbttagcompound1.equals((Object)nbttagcompound2)) {
                        tile.func_145839_a(nbttagcompound1);
                        tile.func_70296_d();
                    }
                }
            }
        }
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (!world.func_180501_a(pos, newState, 11)) {
            return false;
        }
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == this.field_150939_a) {
            this.setTileEntityNBTCustom(world, player, pos, stack);
            this.field_150939_a.func_180633_a(world, pos, state, (EntityLivingBase)player, stack);
            if (player instanceof EntityPlayerMP) {
                CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, pos, stack);
            }
        }
        return true;
    }
}
