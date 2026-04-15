// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.client.mesh;

import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.util.ResourceLocation;
import arcaratus.bloodarsenal.item.baubles.ItemSoulPendant;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenalItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;

public class CustomMeshDefinitionSoulPendant implements ItemMeshDefinition
{
    private final String name;
    
    public CustomMeshDefinitionSoulPendant(final String name) {
        this.name = name;
    }
    
    public ModelResourceLocation func_178113_a(final ItemStack stack) {
        if (!stack.func_190926_b() && stack.func_77973_b() == RegistrarBloodArsenalItems.SOUL_PENDANT) {
            final EnumDemonWillType type = ((ItemSoulPendant)stack.func_77973_b()).getCurrentType(stack);
            return new ModelResourceLocation(new ResourceLocation("bloodarsenal", this.name), "type=" + ItemSoulPendant.names[stack.func_77952_i()] + "_" + type.func_176610_l().toLowerCase());
        }
        return new ModelResourceLocation(new ResourceLocation("bloodarsenal", this.name), "type=petty_default");
    }
}
