// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.smeltery;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;

public interface ISmelteryTankHandler
{
    void onTankChanged(final List<FluidStack> p0, final FluidStack p1);
    
    @Nullable
    SmelteryTank getTank();
    
    @SideOnly(Side.CLIENT)
    void updateFluidsFromPacket(final List<FluidStack> p0);
}
