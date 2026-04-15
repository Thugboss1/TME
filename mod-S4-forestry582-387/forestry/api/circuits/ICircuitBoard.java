// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.circuits;

import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.INbtWritable;

public interface ICircuitBoard extends INbtWritable
{
    @SideOnly(Side.CLIENT)
    int getPrimaryColor();
    
    @SideOnly(Side.CLIENT)
    int getSecondaryColor();
    
    @SideOnly(Side.CLIENT)
    void addTooltip(final List<String> p0);
    
    void onInsertion(final Object p0);
    
    void onLoad(final Object p0);
    
    void onRemoval(final Object p0);
    
    void onTick(final Object p0);
    
    ICircuit[] getCircuits();
    
    ICircuitSocketType getSocketType();
}
