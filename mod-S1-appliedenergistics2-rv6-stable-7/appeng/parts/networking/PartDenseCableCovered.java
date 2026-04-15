// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.networking;

import appeng.api.util.AECableType;
import net.minecraft.item.ItemStack;

public class PartDenseCableCovered extends PartDenseCable
{
    public PartDenseCableCovered(final ItemStack is) {
        super(is);
    }
    
    @Override
    public AECableType getCableConnectionType() {
        return AECableType.DENSE_COVERED;
    }
}
