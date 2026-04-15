// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import com.buuz135.industrial.item.addon.AdultFilterAddonItem;
import net.minecraft.entity.EntityAgeable;
import com.buuz135.industrial.utils.WorkUtils;
import com.buuz135.industrial.tile.api.IAcceptsAdultFilter;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class AnimalIndependenceSelectorTile extends WorkingAreaElectricMachine implements IAcceptsAdultFilter
{
    public AnimalIndependenceSelectorTile() {
        super(AnimalIndependenceSelectorTile.class.getName().hashCode());
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final AxisAlignedBB area = this.getWorkingArea();
        final List<EntityAgeable> animals = this.field_145850_b.func_72872_a((Class)EntityAgeable.class, area);
        if (animals.size() == 0) {
            return 0.0f;
        }
        EntityAgeable animal;
        boolean hasAddon;
        for (animal = animals.get(0), hasAddon = this.hasAddon((Class)AdultFilterAddonItem.class); animal.func_70631_g_() == hasAddon && animals.indexOf(animal) + 1 < animals.size(); animal = animals.get(animals.indexOf(animal) + 1)) {}
        if (animal.func_70631_g_() == hasAddon) {
            return 0.0f;
        }
        final BlockPos pos = this.func_174877_v().func_177967_a(this.getFacing(), 1);
        animal.func_70634_a(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5);
        return 1.0f;
    }
    
    @Override
    public boolean hasAddon() {
        return this.hasAddon((Class)AdultFilterAddonItem.class);
    }
}
