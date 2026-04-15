// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.api;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import binnie.design.api.IDesignMaterial;

public interface ICarpentryInterface
{
    boolean registerCarpentryWood(final int p0, final IDesignMaterial p1);
    
    int getCarpentryWoodIndex(final IDesignMaterial p0);
    
    IDesignMaterial getWoodMaterial(final int p0);
    
    @Nullable
    IDesignMaterial getWoodMaterial(final ItemStack p0);
}
