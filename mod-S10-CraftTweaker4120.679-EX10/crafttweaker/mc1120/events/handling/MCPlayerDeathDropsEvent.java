// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.damage.IDamageSource;
import net.minecraft.util.math.BlockPos;
import crafttweaker.api.item.IItemStack;
import net.minecraft.entity.item.EntityItem;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityItem;
import java.util.List;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import crafttweaker.api.event.PlayerDeathDropsEvent;

public class MCPlayerDeathDropsEvent implements PlayerDeathDropsEvent
{
    private final PlayerDropsEvent event;
    
    public MCPlayerDeathDropsEvent(final PlayerDropsEvent event) {
        this.event = event;
    }
    
    @Override
    public List<IEntityItem> getItems() {
        return (List)this.event.getDrops().stream().map(CraftTweakerMC::getIEntityItem).collect(Collectors.toList());
    }
    
    @Override
    public void setItems(final List<IEntityItem> items) {
        final List<EntityItem> drops = this.event.getDrops();
        drops.clear();
        items.stream().map((Function<? super Object, ?>)CraftTweakerMC::getEntityItem).filter(Objects::nonNull).forEach(drops::add);
    }
    
    @Override
    public void addItem(final IItemStack item) {
        final BlockPos pos = this.event.getEntityPlayer().func_180425_c();
        this.event.getDrops().add(new EntityItem(this.event.getEntityPlayer().func_130014_f_(), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), CraftTweakerMC.getItemStack(item)));
    }
    
    @Override
    public void addItem(final IEntityItem entityItem) {
        final EntityItem entity = CraftTweakerMC.getEntityItem(entityItem);
        if (entity != null) {
            this.event.getDrops().add(entity);
        }
    }
    
    @Override
    public IDamageSource getDamageSource() {
        return CraftTweakerMC.getIDamageSource(this.event.getSource());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
