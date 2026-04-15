// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.mesh;

import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.iface.IActivatable;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;

public class CustomMeshDefinitionActivatable implements ItemMeshDefinition
{
    private final String name;
    
    public CustomMeshDefinitionActivatable(final String name) {
        this.name = name;
    }
    
    public ModelResourceLocation func_178113_a(final ItemStack stack) {
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof IActivatable && ((IActivatable)stack.func_77973_b()).getActivated(stack)) {
            return new ModelResourceLocation(new ResourceLocation("bloodmagic", this.name), "active=true");
        }
        return new ModelResourceLocation(new ResourceLocation("bloodmagic", this.name), "active=false");
    }
}
