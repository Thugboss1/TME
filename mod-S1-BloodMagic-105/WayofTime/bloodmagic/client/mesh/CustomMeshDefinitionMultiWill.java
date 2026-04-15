// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.mesh;

import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.iface.IMultiWillTool;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;

public class CustomMeshDefinitionMultiWill implements ItemMeshDefinition
{
    private final String name;
    
    public CustomMeshDefinitionMultiWill(final String name) {
        this.name = name;
    }
    
    public ModelResourceLocation func_178113_a(final ItemStack stack) {
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof IMultiWillTool) {
            final EnumDemonWillType type = ((IMultiWillTool)stack.func_77973_b()).getCurrentType(stack);
            return new ModelResourceLocation(new ResourceLocation("bloodmagic", this.name), "type=" + type.func_176610_l().toLowerCase());
        }
        return new ModelResourceLocation(new ResourceLocation("bloodmagic", this.name), "type=default");
    }
}
