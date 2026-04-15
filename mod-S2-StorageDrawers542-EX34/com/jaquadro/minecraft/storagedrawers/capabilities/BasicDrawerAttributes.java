// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.capabilities;

import net.minecraft.nbt.NBTBase;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;
import java.util.EnumSet;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributesModifiable;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;

public class BasicDrawerAttributes implements IDrawerAttributes, IDrawerAttributesModifiable, INBTSerializable<NBTTagCompound>
{
    private EnumSet<LockAttribute> itemLock;
    private boolean isConcealed;
    private boolean isShowingQuantity;
    private boolean isVoid;
    private boolean isUnlimitedStorage;
    private boolean isUnlimitedVending;
    private boolean isConversion;
    
    public BasicDrawerAttributes() {
        this.itemLock = EnumSet.noneOf(LockAttribute.class);
    }
    
    @Override
    public boolean canItemLock(final LockAttribute attr) {
        return true;
    }
    
    @Override
    public boolean isItemLocked(final LockAttribute attr) {
        return this.itemLock.contains(attr);
    }
    
    @Override
    public boolean setItemLocked(final LockAttribute attr, final boolean isLocked) {
        if (this.isItemLocked(attr) != isLocked) {
            if (isLocked) {
                this.itemLock.add(attr);
            }
            else {
                this.itemLock.remove(attr);
            }
            this.onAttributeChanged();
        }
        return true;
    }
    
    @Override
    public boolean isConcealed() {
        return this.isConcealed;
    }
    
    @Override
    public boolean setIsConcealed(final boolean state) {
        if (this.isConcealed != state) {
            this.isConcealed = state;
            this.onAttributeChanged();
        }
        return true;
    }
    
    @Override
    public boolean isVoid() {
        return this.isVoid;
    }
    
    @Override
    public boolean setIsVoid(final boolean state) {
        if (this.isVoid != state) {
            this.isVoid = state;
            this.onAttributeChanged();
        }
        return true;
    }
    
    @Override
    public boolean isShowingQuantity() {
        return this.isShowingQuantity;
    }
    
    @Override
    public boolean setIsShowingQuantity(final boolean state) {
        if (this.isShowingQuantity != state) {
            this.isShowingQuantity = state;
            this.onAttributeChanged();
        }
        return true;
    }
    
    @Override
    public boolean isUnlimitedStorage() {
        return this.isUnlimitedStorage;
    }
    
    @Override
    public boolean setIsUnlimitedStorage(final boolean state) {
        if (this.isUnlimitedStorage != state) {
            this.isUnlimitedStorage = state;
            this.onAttributeChanged();
        }
        return true;
    }
    
    @Override
    public boolean isUnlimitedVending() {
        return this.isUnlimitedVending;
    }
    
    @Override
    public boolean setIsUnlimitedVending(final boolean state) {
        if (this.isUnlimitedVending != state) {
            this.isUnlimitedVending = state;
            this.onAttributeChanged();
        }
        return true;
    }
    
    @Override
    public boolean isDictConvertible() {
        return this.isConversion;
    }
    
    @Override
    public boolean setIsDictConvertible(final boolean state) {
        if (this.isConversion != state) {
            this.isConversion = state;
            this.onAttributeChanged();
        }
        return true;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("itemLock", LockAttribute.getBitfield(this.itemLock));
        tag.func_74757_a("concealed", this.isConcealed);
        tag.func_74757_a("void", this.isVoid);
        tag.func_74757_a("quant", this.isShowingQuantity);
        tag.func_74757_a("unlimited", this.isUnlimitedStorage);
        tag.func_74757_a("vending", this.isUnlimitedVending);
        tag.func_74757_a("conv", this.isConversion);
        return tag;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.itemLock = LockAttribute.getEnumSet(nbt.func_74762_e("itemLock"));
        this.isConcealed = nbt.func_74767_n("concealed");
        this.isVoid = nbt.func_74767_n("void");
        this.isShowingQuantity = nbt.func_74767_n("quant");
        this.isUnlimitedStorage = nbt.func_74767_n("unlimited");
        this.isUnlimitedVending = nbt.func_74767_n("vending");
        this.isConversion = nbt.func_74767_n("conv");
    }
    
    protected void onAttributeChanged() {
    }
}
