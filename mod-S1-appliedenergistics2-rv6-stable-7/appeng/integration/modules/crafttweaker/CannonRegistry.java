// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.crafttweaker;

import net.minecraft.item.ItemStack;
import java.util.Collection;
import stanhebben.zenscript.annotations.ZenMethod;
import appeng.api.features.IMatterCannonAmmoRegistry;
import appeng.api.AEApi;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.appliedenergistics2.Cannon")
public class CannonRegistry
{
    private CannonRegistry() {
    }
    
    @ZenMethod
    public static void registerAmmo(final IIngredient itemStack, final double weight) {
        final IMatterCannonAmmoRegistry registry = AEApi.instance().registries().matterCannon();
        CTModule.toStacks(itemStack).ifPresent(c -> c.forEach(i -> registry.registerAmmo(i, weight)));
    }
}
