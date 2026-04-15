// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.events;

import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import net.minecraftforge.fml.common.eventhandler.Event;

public class StructureVillageGetAverageGroundLevelEvent extends Event
{
    public final StructureVillagePieces.Village piece;
    public final World world;
    public final StructureBoundingBox boundingBox;
    public int averageGroundLevel;
    
    public StructureVillageGetAverageGroundLevelEvent(final StructureVillagePieces.Village piece, final World world, final StructureBoundingBox boundingBox) {
        this.averageGroundLevel = -1;
        this.piece = piece;
        this.world = world;
        this.boundingBox = boundingBox;
    }
}
