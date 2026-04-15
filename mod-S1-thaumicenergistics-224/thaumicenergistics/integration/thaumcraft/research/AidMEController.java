// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.thaumcraft.research;

import thaumcraft.api.research.theorycraft.TheorycraftCard;
import appeng.api.AEApi;
import thaumcraft.api.research.theorycraft.ITheorycraftAid;

public class AidMEController implements ITheorycraftAid
{
    public Object getAidObject() {
        return AEApi.instance().definitions().blocks().controller().maybeBlock().get();
    }
    
    public Class<TheorycraftCard>[] getCards() {
        return new Class[] { CardTinkerAE.class };
    }
}
