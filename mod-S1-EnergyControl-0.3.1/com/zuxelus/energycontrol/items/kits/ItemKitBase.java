// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items.kits;

import com.zuxelus.energycontrol.api.IItemKit;

public abstract class ItemKitBase implements IItemKit
{
    protected String name;
    protected int damage;
    
    public ItemKitBase(final int damage, final String name) {
        this.damage = damage;
        this.name = name;
    }
    
    public final int getDamage() {
        return this.damage;
    }
    
    public final String getName() {
        return this.name;
    }
    
    public final String getUnlocalizedName() {
        return "item." + this.name;
    }
}
