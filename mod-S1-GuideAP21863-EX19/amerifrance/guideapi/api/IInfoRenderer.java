// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import amerifrance.guideapi.api.impl.Book;

public interface IInfoRenderer
{
    void drawInformation(final Book p0, final World p1, final BlockPos p2, final IBlockState p3, final RayTraceResult p4, final EntityPlayer p5);
    
    public interface Block
    {
        @Nullable
        IInfoRenderer getInfoRenderer(final Book p0, final World p1, final BlockPos p2, final IBlockState p3, final RayTraceResult p4, final EntityPlayer p5);
        
        @Nonnull
        Book getBook();
    }
}
