// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import crafttweaker.util.IntegerRange;
import java.util.Map;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.world.IWorld;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.CraftTweakerAPI;
import java.util.ArrayList;
import crafttweaker.api.entity.IEntityDropFunction;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.entity.IEntityDrop;
import java.util.List;
import net.minecraftforge.fml.common.registry.EntityEntry;
import crafttweaker.api.entity.IEntityDefinition;

public class MCEntityDefinition implements IEntityDefinition
{
    private final EntityEntry entityEntry;
    private final String entityName;
    private final List<IEntityDrop> drops;
    private final List<IItemStack> dropsToRemove;
    private List<IEntityDropFunction> dropFunctions;
    private boolean clearDrops;
    
    public MCEntityDefinition(final EntityEntry entityEntry) {
        this.drops = new ArrayList<IEntityDrop>();
        this.dropsToRemove = new ArrayList<IItemStack>();
        this.dropFunctions = new ArrayList<IEntityDropFunction>();
        this.clearDrops = false;
        this.entityEntry = entityEntry;
        this.entityName = entityEntry.getName();
    }
    
    @Override
    public String getId() {
        return (this.entityEntry.getRegistryName() != null) ? this.entityEntry.getRegistryName().toString() : "no_registry_name";
    }
    
    @Override
    public String getName() {
        return this.entityName;
    }
    
    @Override
    public void addDrop(final IItemStack stack, final int min, final int max, final float chance) {
        if (min < 0 || max < 0 || chance < 0.0f || chance > 1.0f) {
            CraftTweakerAPI.logError(String.format("Invalid value provided: <entity:%s>.addDrop(%s, %d, %d, %s).", this.entityName, stack, min, max, chance));
            return;
        }
        this.drops.add(new EntityDrop(stack, min, max, chance));
    }
    
    @Override
    public void addDrop(final WeightedItemStack stack, final int min, final int max) {
        this.addDrop(stack.getStack(), min, max, stack.getChance());
    }
    
    @Override
    public void addPlayerOnlyDrop(final IItemStack stack, final int min, final int max, final float chance) {
        if (min < 0 || max < 0 || chance < 0.0f || chance > 1.0f) {
            CraftTweakerAPI.logError(String.format("Invalid value provided: <entity:%s>.addPlayerOnlyDrop(%s, %d, %d, %s).", this.entityName, stack, min, max, chance));
            return;
        }
        this.drops.add(new EntityDrop(stack, min, max, chance, true));
    }
    
    @Override
    public void addPlayerOnlyDrop(final WeightedItemStack stack, final int min, final int max) {
        this.addPlayerOnlyDrop(stack.getStack(), min, max, stack.getChance());
    }
    
    @Override
    public void removeDrop(final IItemStack stack) {
        this.dropsToRemove.add(stack);
    }
    
    @Override
    public void clearDrops() {
        this.clearDrops = true;
    }
    
    @Override
    public List<IEntityDrop> getDrops() {
        return this.drops;
    }
    
    @Override
    public IEntity createEntity(final IWorld world) {
        return CraftTweakerMC.getIEntity(this.entityEntry.newInstance(CraftTweakerMC.getWorld(world)));
    }
    
    @Override
    public IEntity spawnEntity(final IWorld world, final IBlockPos pos) {
        final IEntity out = this.createEntity(world);
        out.setPosition(pos);
        world.spawnEntity(out);
        return out;
    }
    
    @Override
    public Map<IItemStack, IntegerRange> getDropsToAdd() {
        return this.drops.stream().filter(drop -> !drop.isPlayerOnly()).collect(Collectors.toMap((Function<? super Object, ? extends IItemStack>)IEntityDrop::getItemStack, (Function<? super Object, ? extends IntegerRange>)IEntityDrop::getRange));
    }
    
    @Override
    public Map<IItemStack, IntegerRange> getDropsToAddPlayerOnly() {
        return this.drops.stream().filter(IEntityDrop::isPlayerOnly).collect(Collectors.toMap((Function<? super Object, ? extends IItemStack>)IEntityDrop::getItemStack, (Function<? super Object, ? extends IntegerRange>)IEntityDrop::getRange));
    }
    
    @Override
    public List<IItemStack> getDropsToRemove() {
        return this.dropsToRemove;
    }
    
    @Override
    public boolean shouldClearDrops() {
        return this.clearDrops;
    }
    
    @Override
    public Object getInternal() {
        return this.entityEntry;
    }
    
    @Override
    public String toString() {
        return "<entity:" + this.entityName + ">";
    }
    
    @Override
    public void addDropFunction(final IEntityDropFunction function) {
        this.dropFunctions.add(function);
    }
    
    @Override
    public List<IEntityDropFunction> getDropFunctions() {
        return this.dropFunctions;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCEntityDefinition that = (MCEntityDefinition)o;
        return Objects.equals(this.entityEntry, that.entityEntry);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.entityEntry);
    }
}
