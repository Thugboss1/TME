// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.helper;

import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;

public class ProcessingComponent<T>
{
    private final MachineComponent<T> component;
    private final T providedComponent;
    private final ComponentSelectorTag tag;
    
    public ProcessingComponent(final MachineComponent<T> component, final T providedComponent, final ComponentSelectorTag tag) {
        this.component = component;
        this.providedComponent = providedComponent;
        this.tag = tag;
    }
    
    public MachineComponent<T> getComponent() {
        return this.component;
    }
    
    public T getProvidedComponent() {
        return this.providedComponent;
    }
    
    @Nullable
    public ComponentSelectorTag getTag() {
        return this.tag;
    }
}
