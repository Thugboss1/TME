// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api.blocks;

import net.minecraft.item.ItemStack;
import java.util.List;
import net.bdew.gendustry.api.ApiaryModifiers;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.apiculture.IBeeHousing;

public interface IIndustrialApiary extends IBeeHousing, IBeeModifier, IBeeListener
{
    ApiaryModifiers getModifiers();
    
    List<ItemStack> getUpgrades();
}
