// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import forestry.api.circuits.ICircuit;
import net.minecraft.item.ItemStack;
import forestry.api.circuits.ICircuitLayout;

public class CircuitRecipe
{
    private final ICircuitLayout layout;
    private final ItemStack resource;
    private final ICircuit circuit;
    
    public CircuitRecipe(final ICircuitLayout layout, final ItemStack resource, final ICircuit circuit) {
        this.resource = resource;
        this.layout = layout;
        this.circuit = circuit;
    }
    
    public boolean matches(final ICircuitLayout layout, final ItemStack itemstack) {
        return this.layout.getUID().equals(layout.getUID()) && itemstack.func_77969_a(this.resource);
    }
    
    public ICircuit getCircuit() {
        return this.circuit;
    }
    
    public ItemStack getResource() {
        return this.resource;
    }
}
