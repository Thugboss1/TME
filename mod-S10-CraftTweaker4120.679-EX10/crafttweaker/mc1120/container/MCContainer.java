// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.container;

import java.util.Objects;
import java.util.function.Function;
import java.util.Iterator;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import net.minecraft.inventory.Container;
import crafttweaker.api.container.IContainer;

public class MCContainer implements IContainer
{
    private final Container container;
    
    public MCContainer(final Container container) {
        this.container = container;
    }
    
    @Override
    public int getContainerSize() {
        return this.container.field_75151_b.size();
    }
    
    @Override
    public IItemStack getStack(final int i) {
        return CraftTweakerMC.getIItemStack((ItemStack)this.container.field_75153_a.get(i));
    }
    
    @Override
    public void setStack(final int i, final IItemStack stack) {
        this.container.func_75141_a(i, CraftTweakerMC.getItemStack(stack));
    }
    
    @Override
    public Container getInternal() {
        return this.container;
    }
    
    @Override
    public Iterator<IItemStack> iterator() {
        return this.container.field_75153_a.stream().map(CraftTweakerMC::getIItemStack).iterator();
    }
    
    @Override
    public String asString() {
        return this.container.toString();
    }
    
    @Override
    public String toString() {
        return "MCContainer: " + this.asString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCContainer that = (MCContainer)o;
        return Objects.equals(this.container, that.container);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.container);
    }
}
