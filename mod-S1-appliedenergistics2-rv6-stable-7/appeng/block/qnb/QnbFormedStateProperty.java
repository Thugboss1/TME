// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.qnb;

import net.minecraftforge.common.property.IUnlistedProperty;

public class QnbFormedStateProperty implements IUnlistedProperty<QnbFormedState>
{
    public String getName() {
        return "qnb_formed";
    }
    
    public boolean isValid(final QnbFormedState value) {
        return value != null;
    }
    
    public Class<QnbFormedState> getType() {
        return QnbFormedState.class;
    }
    
    public String valueToString(final QnbFormedState value) {
        return null;
    }
}
