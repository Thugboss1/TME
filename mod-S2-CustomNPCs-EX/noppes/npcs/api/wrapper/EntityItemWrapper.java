// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.item.ItemStack;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.entity.Entity;
import noppes.npcs.api.entity.IEntityItem;
import net.minecraft.entity.item.EntityItem;

public class EntityItemWrapper<T extends EntityItem> extends EntityWrapper<T> implements IEntityItem
{
    public EntityItemWrapper(final T entity) {
        super((Entity)entity);
    }
    
    @Override
    public String getOwner() {
        return this.entity.func_145798_i();
    }
    
    @Override
    public void setOwner(final String name) {
        this.entity.func_145797_a(name);
    }
    
    @Override
    public int getPickupDelay() {
        return this.entity.field_145804_b;
    }
    
    @Override
    public void setPickupDelay(final int delay) {
        this.entity.func_174867_a(delay);
    }
    
    @Override
    public int getType() {
        return 6;
    }
    
    @Override
    public long getAge() {
        return this.entity.field_70292_b;
    }
    
    @Override
    public void setAge(long age) {
        age = Math.max(Math.min(age, 2147483647L), -2147483648L);
        this.entity.field_70292_b = (int)age;
    }
    
    @Override
    public int getLifeSpawn() {
        return this.entity.lifespan;
    }
    
    @Override
    public void setLifeSpawn(final int age) {
        this.entity.lifespan = age;
    }
    
    @Override
    public IItemStack getItem() {
        return NpcAPI.Instance().getIItemStack(this.entity.func_92059_d());
    }
    
    @Override
    public void setItem(final IItemStack item) {
        final ItemStack stack = (item == null) ? ItemStack.field_190927_a : item.getMCItemStack();
        this.entity.func_92058_a(stack);
    }
}
