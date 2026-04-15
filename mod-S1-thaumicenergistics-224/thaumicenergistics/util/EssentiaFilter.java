// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.util;

import net.minecraft.nbt.NBTBase;
import javax.annotation.Nonnull;
import java.util.Arrays;
import java.util.Iterator;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class EssentiaFilter implements INBTSerializable<NBTTagCompound>, Iterable<Aspect>
{
    private Aspect[] aspects;
    
    public EssentiaFilter(final int slots) {
        this.aspects = new Aspect[slots];
    }
    
    public void setAspect(final Aspect aspect, final int slot) {
        this.aspects[slot] = aspect;
        this.onContentsChanged();
    }
    
    public Aspect getAspect(final int slot) {
        if (slot < 0 || slot > this.aspects.length) {
            return null;
        }
        return this.aspects[slot];
    }
    
    public boolean isInFilter(final Aspect aspect) {
        return this.isInFilter(aspect.getTag());
    }
    
    public boolean isInFilter(final String aspect) {
        for (final Aspect af : this.aspects) {
            if (af != null && af.getTag().equalsIgnoreCase(aspect)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean hasAspects() {
        for (final Aspect a : this.aspects) {
            if (a != null) {
                return true;
            }
        }
        return false;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("count", this.aspects.length);
        for (int i = 0; i < this.aspects.length; ++i) {
            if (this.aspects[i] != null) {
                tag.func_74778_a("aspect#" + i, this.aspects[i].getTag());
            }
        }
        return tag;
    }
    
    public void deserializeNBT(final NBTTagCompound tag) {
        if (tag.func_74764_b("count")) {
            this.aspects = new Aspect[tag.func_74762_e("count")];
        }
        for (int i = 0; i < this.aspects.length; ++i) {
            if (tag.func_74764_b("aspect#" + i)) {
                this.aspects[i] = Aspect.getAspect(tag.func_74779_i("aspect#" + i));
            }
        }
        this.onContentsChanged();
    }
    
    protected void onContentsChanged() {
    }
    
    @Nonnull
    public Iterator<Aspect> iterator() {
        return Arrays.asList(this.aspects).iterator();
    }
}
