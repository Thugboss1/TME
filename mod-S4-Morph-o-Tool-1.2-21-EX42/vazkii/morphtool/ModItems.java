// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool;

import net.minecraft.item.Item;

public final class ModItems
{
    public static Item tool;
    
    public static void init() {
        ModItems.tool = (Item)new ItemMorphTool();
    }
}
