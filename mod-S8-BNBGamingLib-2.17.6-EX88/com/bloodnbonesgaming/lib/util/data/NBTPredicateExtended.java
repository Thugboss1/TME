// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.data;

import com.bloodnbonesgaming.lib.util.NbtUtilExtended;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.advancements.critereon.NBTPredicate;

public class NBTPredicateExtended extends NBTPredicate
{
    public NBTPredicateExtended(final NBTTagCompound tag) {
        super(tag);
    }
    
    public boolean func_193477_a(@Nullable final NBTBase nbt) {
        if (nbt == null) {
            return this == NBTPredicateExtended.field_193479_a;
        }
        return this.field_193480_b == null || NbtUtilExtended.areNBTEquals((NBTBase)this.field_193480_b, nbt, true);
    }
}
