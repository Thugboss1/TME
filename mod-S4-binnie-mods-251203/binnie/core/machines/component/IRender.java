// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.component;

import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IRender
{
    public interface Render
    {
        @SideOnly(Side.CLIENT)
        void renderInWorld(final double p0, final double p1, final double p2);
    }
    
    public interface RandomDisplayTick
    {
        @SideOnly(Side.CLIENT)
        void onRandomDisplayTick(final World p0, final BlockPos p1, final Random p2);
    }
    
    public interface DisplayTick
    {
        @SideOnly(Side.CLIENT)
        void onDisplayTick(final World p0, final BlockPos p1, final Random p2);
    }
}
