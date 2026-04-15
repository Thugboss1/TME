// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import com.buuz135.industrial.proxy.BlockRegistry;
import java.util.function.Predicate;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.passive.EntityAnimal;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class AnimalGrowthIncreaserTile extends WorkingAreaElectricMachine
{
    private ItemStackHandler items;
    
    public AnimalGrowthIncreaserTile() {
        super(AnimalGrowthIncreaserTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.items = new ItemStackHandler(18) {
            protected void onContentsChanged(final int slot) {
                AnimalGrowthIncreaserTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler((IItemHandler)this.items, EnumDyeColor.GREEN, "Food items", 54, 25, 6, 3));
        this.addInventoryToStorage(this.items, "items");
    }
    
    @Override
    public float work() {
        final AtomicBoolean hasWorked = new AtomicBoolean(false);
        this.field_145850_b.func_72872_a((Class)EntityAnimal.class, this.getWorkingArea()).stream().filter(EntityAgeable::func_70631_g_).filter(entityAnimal -> !BlockRegistry.animalGrowthIncreaserBlock.entityBlacklist.contains(EntityList.func_191301_a((Entity)entityAnimal).toString())).forEach(entityAnimal -> {
            int i = 0;
            while (i < this.items.getSlots()) {
                if (entityAnimal.func_70877_b(this.items.getStackInSlot(i))) {
                    entityAnimal.func_175501_a(30, true);
                    this.items.getStackInSlot(i).func_190918_g(1);
                    hasWorked.set(true);
                    break;
                }
                else {
                    ++i;
                }
            }
            return;
        });
        return hasWorked.get() ? 1.0f : 0.0f;
    }
}
