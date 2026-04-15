// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Locale;
import forestry.core.render.ColourProperties;

public enum EnumCircuitBoardType
{
    BASIC(1), 
    ENHANCED(2), 
    REFINED(3), 
    INTRICATE(4);
    
    private final int sockets;
    
    private EnumCircuitBoardType(final int sockets) {
        this.sockets = sockets;
    }
    
    public int getSockets() {
        return this.sockets;
    }
    
    @SideOnly(Side.CLIENT)
    public int getPrimaryColor() {
        return ColourProperties.INSTANCE.get("item.circuit." + this.name().toLowerCase(Locale.ENGLISH) + ".primary");
    }
    
    @SideOnly(Side.CLIENT)
    public int getSecondaryColor() {
        return ColourProperties.INSTANCE.get("item.circuit." + this.name().toLowerCase(Locale.ENGLISH) + ".secondary");
    }
}
