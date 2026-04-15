// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityLivingBase;
import java.util.function.Consumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import net.minecraft.entity.item.EntityItem;
import crafttweaker.api.entity.IEntityItem;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.damage.IDamageSource;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import crafttweaker.api.event.EntityLivingDeathDropsEvent;

public class MCEntityLivingDeathDropsEvent implements EntityLivingDeathDropsEvent
{
    private final LivingDropsEvent event;
    
    public MCEntityLivingDeathDropsEvent(final LivingDropsEvent event) {
        this.event = event;
    }
    
    @Override
    public IDamageSource getDamageSource() {
        return CraftTweakerMC.getIDamageSource(this.event.getSource());
    }
    
    @Override
    public void addItem(final IItemStack item) {
        final IEntity entity = this.getEntity();
        this.addItem(item.createEntityItem(entity.getWorld(), entity.getPosition()));
    }
    
    @Override
    public void addItem(final IEntityItem entityItem) {
        final EntityItem item = CraftTweakerMC.getEntityItem(entityItem);
        if (item != null) {
            this.event.getDrops().add(item);
        }
    }
    
    @Override
    public int getLootingLevel() {
        return this.event.getLootingLevel();
    }
    
    @Override
    public boolean getIsRecentlyHit() {
        return this.event.isRecentlyHit();
    }
    
    @Override
    public List<IEntityItem> getDrops() {
        return (List)this.event.getDrops().stream().map(CraftTweakerMC::getIEntityItem).collect(Collectors.toList());
    }
    
    @Override
    public void setDrops(final List<IEntityItem> drops) {
        this.event.getDrops().clear();
        drops.forEach(this::addItem);
    }
    
    @Override
    public IEntityLivingBase getEntityLivingBase() {
        return CraftTweakerMC.getIEntityLivingBase(this.event.getEntityLiving());
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
}
