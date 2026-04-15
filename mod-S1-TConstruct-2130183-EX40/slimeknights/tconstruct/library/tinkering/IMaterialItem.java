// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tinkering;

import slimeknights.tconstruct.library.materials.Material;
import net.minecraft.item.ItemStack;

public interface IMaterialItem
{
    String getMaterialID(final ItemStack p0);
    
    Material getMaterial(final ItemStack p0);
    
    ItemStack getItemstackWithMaterial(final Material p0);
}
