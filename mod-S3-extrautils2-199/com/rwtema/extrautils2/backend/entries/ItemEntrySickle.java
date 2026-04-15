// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import com.rwtema.extrautils2.items.ItemSickle;

public class ItemEntrySickle extends ItemEntry<ItemSickle>
{
    public static final Object[] MATERIALS;
    private final int type;
    
    public ItemEntrySickle(final int type) {
        super(ItemSickle.TYPE_NAMES[type]);
        this.type = type;
    }
    
    public ItemSickle initValue() {
        return new ItemSickle(this.type);
    }
    
    @Override
    public void addRecipes() {
        this.addShaped(ItemSickle.TYPE_NAMES[this.type], this.newStack(1), " GG", "  G", "SGG", 'G', ItemEntrySickle.MATERIALS[this.type], 'S', "stickWood");
    }
    
    static {
        MATERIALS = new Object[] { "plankWood", "cobblestone", "ingotIron", "ingotGold", "gemDiamond" };
    }
}
