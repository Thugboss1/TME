// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.opener;

import com.creativemd.creativecore.common.gui.container.SubContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.container.SubGui;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface IGuiCreator
{
    @SideOnly(Side.CLIENT)
    SubGui getGui(final EntityPlayer p0, final ItemStack p1, final World p2, final BlockPos p3, final IBlockState p4);
    
    SubContainer getContainer(final EntityPlayer p0, final ItemStack p1, final World p2, final BlockPos p3, final IBlockState p4);
}
