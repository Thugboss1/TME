// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.block;

import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.tile.TileDemonCrystal;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Locale;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockDemonCrystal extends ItemBlock
{
    public ItemBlockDemonCrystal(final Block block) {
        super(block);
        this.func_77627_a(true);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + EnumDemonWillType.values()[stack.func_77952_i()].toString().toLowerCase(Locale.ENGLISH);
    }
    
    public int func_77647_b(final int meta) {
        return meta;
    }
    
    public boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        if (super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState)) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileDemonCrystal) {
                ((TileDemonCrystal)tile).setPlacement(side);
            }
            return true;
        }
        return false;
    }
}
