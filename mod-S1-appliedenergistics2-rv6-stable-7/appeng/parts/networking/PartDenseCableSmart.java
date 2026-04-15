// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.networking;

import appeng.api.util.AECableType;
import net.minecraft.item.ItemStack;

public class PartDenseCableSmart extends PartDenseCable
{
    public PartDenseCableSmart(final ItemStack is) {
        super(is);
    }
    
    @Override
    public AECableType getCableConnectionType() {
        return AECableType.DENSE_SMART;
    }
}
