// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import crafttweaker.api.entity.IEntityItem;

public class MCEntityItem extends MCEntity implements IEntityItem
{
    private final EntityItem item;
    
    public MCEntityItem(final EntityItem entityItem) {
        super((Entity)entityItem);
        this.item = entityItem;
    }
    
    @Override
    public IItemStack getItem() {
        return CraftTweakerMC.getIItemStack(this.item.func_92059_d());
    }
}
