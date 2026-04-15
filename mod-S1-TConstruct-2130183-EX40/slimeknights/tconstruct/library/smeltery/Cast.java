// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.smeltery;

import slimeknights.tconstruct.library.materials.Material;
import net.minecraft.item.Item;
import java.util.Collection;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.tools.Pattern;

public class Cast extends Pattern implements ICast
{
    public Cast() {
        this.func_77637_a((CreativeTabs)TinkerRegistry.tabSmeltery);
    }
    
    @Override
    protected Collection<Item> getSubItemToolparts() {
        return TinkerRegistry.getCastItems();
    }
    
    @Override
    protected boolean isValidSubitemMaterial(final Material material) {
        return material.isCastable();
    }
}
