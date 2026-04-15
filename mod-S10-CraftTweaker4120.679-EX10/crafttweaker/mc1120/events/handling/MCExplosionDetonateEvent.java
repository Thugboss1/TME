// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.entity.IEntity;
import java.util.List;
import net.minecraftforge.event.world.ExplosionEvent;
import crafttweaker.api.event.ExplosionDetonateEvent;

public class MCExplosionDetonateEvent extends MCExplosionEvent implements ExplosionDetonateEvent
{
    private ExplosionEvent.Detonate event;
    private List<IEntity> entities;
    private List<IBlockPos> blocks;
    
    public MCExplosionDetonateEvent(final ExplosionEvent.Detonate event) {
        super((ExplosionEvent)event);
        this.entities = null;
        this.blocks = null;
        this.event = event;
    }
    
    @Override
    public List<IEntity> getAffectedEntities() {
        if (this.entities == null) {
            this.entities = (List)this.event.getAffectedEntities().stream().map(CraftTweakerMC::getIEntity).collect(Collectors.toList());
        }
        return this.entities;
    }
    
    @Override
    public List<IBlockPos> getAffectedPositions() {
        if (this.blocks == null) {
            this.blocks = (List)this.event.getAffectedBlocks().stream().map(CraftTweakerMC::getIBlockPos).collect(Collectors.toList());
        }
        return this.blocks;
    }
}
