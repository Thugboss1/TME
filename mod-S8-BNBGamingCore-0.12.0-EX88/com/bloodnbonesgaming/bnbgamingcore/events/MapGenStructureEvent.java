// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.events;

import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.Event;

public class MapGenStructureEvent extends Event
{
    private final World world;
    private final MapGenStructure structure;
    
    protected MapGenStructureEvent(final World world, final MapGenStructure structure) {
        this.world = world;
        this.structure = structure;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public MapGenStructure getStructure() {
        return this.structure;
    }
    
    public boolean isCancelable() {
        return true;
    }
    
    public static class GenerateStructure extends MapGenStructureEvent
    {
        public GenerateStructure(final World world, final MapGenStructure structure) {
            super(world, structure);
        }
    }
    
    public static class IsInsideStructure extends MapGenStructureEvent
    {
        public IsInsideStructure(final World world, final MapGenStructure structure) {
            super(world, structure);
        }
    }
    
    public static class IsPositionInStructure extends MapGenStructureEvent
    {
        public IsPositionInStructure(final World world, final MapGenStructure structure) {
            super(world, structure);
        }
    }
    
    public static class GetClosestStrongholdPos extends MapGenStructureEvent
    {
        public GetClosestStrongholdPos(final World world, final MapGenStructure structure) {
            super(world, structure);
        }
    }
}
