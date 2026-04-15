// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.iface;

import javax.annotation.Nonnull;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public interface IDocumentedBlock
{
    @Nonnull
    List<ITextComponent> getDocumentation(final EntityPlayer p0, final World p1, final BlockPos p2, final IBlockState p3);
}
