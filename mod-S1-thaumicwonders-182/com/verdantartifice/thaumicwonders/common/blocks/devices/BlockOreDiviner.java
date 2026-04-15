// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import com.verdantartifice.thaumicwonders.common.network.packets.PacketOreDivinerSearch;
import net.minecraft.entity.player.EntityPlayerMP;
import com.verdantartifice.thaumicwonders.common.misc.OreHelper;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.verdantartifice.thaumicwonders.common.network.packets.PacketOreDivinerStop;
import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileOreDiviner;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockDeviceTW;

public class BlockOreDiviner extends BlockDeviceTW<TileOreDiviner>
{
    public BlockOreDiviner() {
        super(Material.field_151592_s, TileOreDiviner.class, "ore_diviner");
        this.func_149672_a(SoundType.field_185853_f);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5625, 1.0);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = playerIn.func_184586_b(hand);
        if (!worldIn.field_72995_K && worldIn.func_175625_s(pos) instanceof TileOreDiviner) {
            final TileOreDiviner tile = (TileOreDiviner)worldIn.func_175625_s(pos);
            if (stack == null || stack.func_190926_b()) {
                tile.setSearchStack(ItemStack.field_190927_a);
                PacketHandler.INSTANCE.sendToAll((IMessage)new PacketOreDivinerStop(pos));
            }
            else if (OreHelper.isOreBlock(stack) && playerIn instanceof EntityPlayerMP) {
                tile.setSearchStack(stack);
                PacketHandler.INSTANCE.sendToAll((IMessage)new PacketOreDivinerStop(pos));
                PacketHandler.INSTANCE.sendTo((IMessage)new PacketOreDivinerSearch(pos, stack), (EntityPlayerMP)playerIn);
            }
        }
        return true;
    }
}
