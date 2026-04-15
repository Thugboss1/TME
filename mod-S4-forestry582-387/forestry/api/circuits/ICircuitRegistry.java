// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.circuits;

import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import java.util.Map;

public interface ICircuitRegistry
{
    Map<String, ICircuit> getRegisteredCircuits();
    
    void registerCircuit(final ICircuit p0);
    
    void registerDeprecatedCircuitReplacement(final String p0, final ICircuit p1);
    
    @Nullable
    ICircuit getCircuit(final String p0);
    
    ICircuitLibrary getCircuitLibrary(final World p0, final String p1);
    
    Map<String, ICircuitLayout> getRegisteredLayouts();
    
    void registerLayout(final ICircuitLayout p0);
    
    @Nullable
    ICircuitLayout getLayout(final String p0);
    
    ICircuitLayout getDefaultLayout();
    
    @Nullable
    ICircuitBoard getCircuitBoard(final ItemStack p0);
    
    boolean isChipset(final ItemStack p0);
}
