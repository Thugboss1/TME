// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.event;

import noppes.npcs.api.IPos;
import noppes.npcs.api.IWorld;

public class WorldEvent extends CustomNPCsEvent
{
    public final IWorld world;
    
    public WorldEvent(final IWorld world) {
        this.world = world;
    }
    
    public static class ScriptCommandEvent extends WorldEvent
    {
        public final String[] arguments;
        public final IPos pos;
        
        public ScriptCommandEvent(final IWorld world, final IPos pos, final String[] arguments) {
            super(world);
            this.arguments = arguments;
            this.pos = pos;
        }
    }
}
