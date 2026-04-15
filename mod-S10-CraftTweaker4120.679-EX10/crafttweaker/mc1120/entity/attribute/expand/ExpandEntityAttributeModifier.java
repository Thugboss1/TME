// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity.attribute.expand;

import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethodStatic;
import java.util.UUID;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import crafttweaker.api.entity.attribute.IEntityAttributeModifier;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.entity.AttributeModifier")
@ZenRegister
public class ExpandEntityAttributeModifier
{
    private static AttributeModifier getInternal(final IEntityAttributeModifier expanded) {
        return CraftTweakerMC.getAttributeModifier(expanded);
    }
    
    @ZenMethodStatic
    public static IEntityAttributeModifier createModifier(final String name, final double amount, final int operation, @Optional final String uuid) {
        final AttributeModifier modifier = (uuid == null) ? new AttributeModifier(name, amount, operation) : new AttributeModifier(UUID.fromString(uuid), name, amount, operation);
        return CraftTweakerMC.getIEntityAttributeModifier(modifier);
    }
    
    @ZenGetter("saved")
    @ZenMethod
    public static boolean isSaved(final IEntityAttributeModifier attributeModifier) {
        return getInternal(attributeModifier).func_111165_e();
    }
    
    @ZenSetter("saved")
    @ZenMethod
    public static void setSaved(final IEntityAttributeModifier attributeModifier, final boolean saved) {
        getInternal(attributeModifier).func_111168_a(saved);
    }
}
