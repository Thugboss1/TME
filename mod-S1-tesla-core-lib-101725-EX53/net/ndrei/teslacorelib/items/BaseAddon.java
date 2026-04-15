// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u001f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016" }, d2 = { "Lnet/ndrei/teslacorelib/items/BaseAddon;", "Lnet/ndrei/teslacorelib/items/RegisteredItem;", "modId", "", "tab", "Lnet/minecraft/creativetab/CreativeTabs;", "registryName", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;)V", "workEnergyMultiplier", "", "getWorkEnergyMultiplier", "()F", "canBeAddedTo", "", "machine", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "isValid", "onAdded", "", "addon", "Lnet/minecraft/item/ItemStack;", "onRemoved", "tesla-core-lib" })
public abstract class BaseAddon extends RegisteredItem
{
    public boolean canBeAddedTo(@NotNull final SidedTileEntity machine) {
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        return false;
    }
    
    public void onAdded(@NotNull final ItemStack addon, @NotNull final SidedTileEntity machine) {
        Intrinsics.checkParameterIsNotNull((Object)addon, "addon");
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
    }
    
    public void onRemoved(@NotNull final ItemStack addon, @NotNull final SidedTileEntity machine) {
        Intrinsics.checkParameterIsNotNull((Object)addon, "addon");
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
    }
    
    public boolean isValid(@NotNull final SidedTileEntity machine) {
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        return true;
    }
    
    public float getWorkEnergyMultiplier() {
        return 1.0f;
    }
    
    protected BaseAddon(@NotNull final String modId, @NotNull final CreativeTabs tab, @NotNull final String registryName) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)tab, "tab");
        Intrinsics.checkParameterIsNotNull((Object)registryName, "registryName");
        super(modId, tab, registryName);
    }
}
