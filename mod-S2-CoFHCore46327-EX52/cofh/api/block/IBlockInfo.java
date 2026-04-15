// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.block;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.text.ITextComponent;
import java.util.List;

public interface IBlockInfo
{
    void getBlockInfo(final List<ITextComponent> p0, final IBlockAccess p1, final BlockPos p2, final EnumFacing p3, final EntityPlayer p4, final boolean p5);
}
