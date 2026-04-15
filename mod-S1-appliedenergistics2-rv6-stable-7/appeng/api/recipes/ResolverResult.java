// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.recipes;

import net.minecraft.nbt.NBTTagCompound;

public class ResolverResult
{
    public final String itemName;
    public final int damageValue;
    public final NBTTagCompound compound;
    
    public ResolverResult(final String name, final int damage) {
        this.itemName = name;
        this.damageValue = damage;
        this.compound = null;
    }
    
    public ResolverResult(final String name, final int damage, final NBTTagCompound data) {
        this.itemName = name;
        this.damageValue = damage;
        this.compound = data;
    }
}
