// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.crafttweaker;

import net.minecraft.item.ItemStack;
import java.util.Collection;
import appeng.api.features.IP2PTunnelRegistry;
import appeng.api.AEApi;
import stanhebben.zenscript.annotations.ZenMethod;
import appeng.api.config.TunnelType;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.appliedenergistics2.Attunement")
public class AttunementRegistry
{
    private AttunementRegistry() {
    }
    
    @ZenMethod
    public static void attuneME(final IIngredient itemStack) {
        attune(itemStack, TunnelType.ME);
    }
    
    @ZenMethod
    public static void attuneME(final String modId) {
        attune(modId, TunnelType.ME);
    }
    
    @ZenMethod
    public static void attuneItem(final IIngredient itemStack) {
        attune(itemStack, TunnelType.ITEM);
    }
    
    @ZenMethod
    public static void attuneItem(final String modId) {
        attune(modId, TunnelType.ITEM);
    }
    
    @ZenMethod
    public static void attuneFluid(final IIngredient itemStack) {
        attune(itemStack, TunnelType.FLUID);
    }
    
    @ZenMethod
    public static void attuneFluid(final String modId) {
        attune(modId, TunnelType.FLUID);
    }
    
    @ZenMethod
    public static void attuneRedstone(final IIngredient itemStack) {
        attune(itemStack, TunnelType.REDSTONE);
    }
    
    @ZenMethod
    public static void attuneRedstone(final String modId) {
        attune(modId, TunnelType.REDSTONE);
    }
    
    @ZenMethod
    public static void attuneRF(final IIngredient itemStack) {
        attune(itemStack, TunnelType.FE_POWER);
    }
    
    @ZenMethod
    public static void attuneRF(final String modId) {
        attune(modId, TunnelType.FE_POWER);
    }
    
    @ZenMethod
    public static void attuneIC2(final IIngredient itemStack) {
        attune(itemStack, TunnelType.IC2_POWER);
    }
    
    @ZenMethod
    public static void attuneIC2(final String modId) {
        attune(modId, TunnelType.IC2_POWER);
    }
    
    @ZenMethod
    public static void attuneLight(final IIngredient itemStack) {
        attune(itemStack, TunnelType.LIGHT);
    }
    
    @ZenMethod
    public static void attuneLight(final String modId) {
        attune(modId, TunnelType.LIGHT);
    }
    
    private static void attune(final IIngredient itemStack, final TunnelType type) {
        final IP2PTunnelRegistry registry = AEApi.instance().registries().p2pTunnel();
        CTModule.toStacks(itemStack).ifPresent(c -> c.forEach(i -> registry.addNewAttunement(i, type)));
    }
    
    private static void attune(final String modid, final TunnelType type) {
        AEApi.instance().registries().p2pTunnel().addNewAttunement(modid, type);
    }
}
