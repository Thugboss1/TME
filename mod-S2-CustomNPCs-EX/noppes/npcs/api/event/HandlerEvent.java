// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import noppes.npcs.api.handler.IFactionHandler;
import noppes.npcs.api.handler.IRecipeHandler;

public class HandlerEvent
{
    public static class RecipesLoadedEvent extends CustomNPCsEvent
    {
        public final IRecipeHandler handler;
        
        public RecipesLoadedEvent(final IRecipeHandler handler) {
            this.handler = handler;
        }
    }
    
    public static class FactionsLoadedEvent extends CustomNPCsEvent
    {
        public final IFactionHandler handler;
        
        public FactionsLoadedEvent(final IFactionHandler handler) {
            this.handler = handler;
        }
    }
}
