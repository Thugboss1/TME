// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.api;

import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aspects.Aspect;

public class EssentiaStack
{
    private String aspect;
    private int amount;
    
    public EssentiaStack(final Aspect aspect, final int amount) {
        this((aspect != null) ? aspect.getTag() : "", amount);
    }
    
    public EssentiaStack(final String aspect, final int amount) {
        if (aspect == null || aspect.isEmpty()) {
            throw new IllegalArgumentException("Aspect cannot be null");
        }
        this.aspect = aspect;
        this.amount = amount;
    }
    
    private EssentiaStack(final EssentiaStack old) {
        this.aspect = old.getAspectTag();
        this.amount = old.getAmount();
    }
    
    private EssentiaStack() {
    }
    
    public String getAspectTag() {
        return this.aspect;
    }
    
    public Aspect getAspect() {
        return Aspect.getAspect(this.getAspectTag());
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public NBTTagCompound write(final NBTTagCompound tag) {
        tag.func_74778_a("Aspect", this.getAspectTag());
        tag.func_74768_a("Amount", this.getAmount());
        return tag;
    }
    
    public void read(final NBTTagCompound tag) {
        this.aspect = tag.func_74779_i("Aspect");
        this.amount = tag.func_74762_e("Amount");
    }
    
    public EssentiaStack copy() {
        return new EssentiaStack(this);
    }
    
    public static EssentiaStack readFromNBT(final NBTTagCompound tag) {
        if (tag != null && !tag.func_82582_d()) {
            final EssentiaStack stack = new EssentiaStack();
            stack.read(tag);
            return (stack.getAspect() != null && stack.getAmount() > 0) ? stack : null;
        }
        return null;
    }
}
