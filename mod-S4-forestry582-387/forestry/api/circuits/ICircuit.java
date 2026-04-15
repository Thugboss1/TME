// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.circuits;

import java.util.List;
import net.minecraft.util.text.translation.I18n;

public interface ICircuit
{
    String getUID();
    
    String getUnlocalizedName();
    
    default String getLocalizedName() {
        return I18n.func_74838_a(this.getUnlocalizedName());
    }
    
    boolean isCircuitable(final Object p0);
    
    void onInsertion(final int p0, final Object p1);
    
    void onLoad(final int p0, final Object p1);
    
    void onRemoval(final int p0, final Object p1);
    
    void onTick(final int p0, final Object p1);
    
    void addTooltip(final List<String> p0);
}
