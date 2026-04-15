// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.items;

import com.focamacho.vampiresneedumbrellas.handlers.ModObjects;
import com.focamacho.vampiresneedumbrellas.VampiresNeedUmbrellas;
import net.minecraft.item.Item;

public class ItemRod extends Item
{
    public ItemRod(final String name) {
        this.setRegistryName(name);
        this.func_77655_b(name);
        this.func_77637_a(VampiresNeedUmbrellas.vampiresNeedUmbrellasTab);
        ModObjects.itemsList.add(this);
    }
}
