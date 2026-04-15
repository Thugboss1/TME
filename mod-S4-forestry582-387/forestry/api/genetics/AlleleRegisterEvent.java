// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraftforge.fml.common.eventhandler.Event;

public class AlleleRegisterEvent<A extends IAllele> extends Event
{
    private final Class<? extends A> alleleClass;
    
    public AlleleRegisterEvent(final Class<? extends A> alleleClass) {
        this.alleleClass = alleleClass;
    }
    
    public Class<? extends A> getAlleleClass() {
        return this.alleleClass;
    }
}
