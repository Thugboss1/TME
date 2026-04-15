// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.item.ItemStack;

public interface ISortableTool
{
    ToolType getSortingType(final ItemStack p0);
    
    int getSortingPriority(final ItemStack p0);
    
    public enum ToolType
    {
        PICK, 
        AXE, 
        SHOVEL;
    }
}
