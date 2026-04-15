// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items.gears;

import net.ndrei.teslacorelib.TeslaCoreLib;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.ndrei.teslacorelib.MaterialInfo;
import kotlin.text.StringsKt;
import net.ndrei.teslacorelib.GearRegistry;
import org.jetbrains.annotations.Nullable;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.ndrei.teslacorelib.items.RegisteredItem;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0006\u0010\u000f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010" }, d2 = { "Lnet/ndrei/teslacorelib/items/gears/BaseGearItem;", "Lnet/ndrei/teslacorelib/items/RegisteredItem;", "materialName", "", "(Ljava/lang/String;)V", "modId", "creativeTab", "Lnet/minecraft/creativetab/CreativeTabs;", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;)V", "getMaterialName", "()Ljava/lang/String;", "getItemStackLimit", "", "stack", "Lnet/minecraft/item/ItemStack;", "oreDictName", "tesla-core-lib" })
public abstract class BaseGearItem extends RegisteredItem
{
    @NotNull
    private final String materialName;
    
    public int getItemStackLimit(@Nullable final ItemStack stack) {
        return 16;
    }
    
    @NotNull
    public final String oreDictName() {
        final MaterialInfo<Item> material = GearRegistry.INSTANCE.getMaterial(this.materialName);
        String s;
        if (material == null || (s = material.getOreDictName()) == null) {
            s = "gear" + StringsKt.capitalize(this.materialName);
        }
        return s;
    }
    
    @NotNull
    public final String getMaterialName() {
        return this.materialName;
    }
    
    public BaseGearItem(@NotNull final String modId, @NotNull final CreativeTabs creativeTab, @NotNull final String materialName) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)creativeTab, "creativeTab");
        Intrinsics.checkParameterIsNotNull((Object)materialName, "materialName");
        final StringBuilder append = new StringBuilder().append("gear_");
        final String lowerCase = materialName.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull((Object)lowerCase, "(this as java.lang.String).toLowerCase()");
        super(modId, creativeTab, append.append(lowerCase).toString());
        this.materialName = materialName;
    }
    
    public BaseGearItem(@NotNull final String materialName) {
        Intrinsics.checkParameterIsNotNull((Object)materialName, "materialName");
        this("teslacorelib", TeslaCoreLib.INSTANCE.getCreativeTab(), materialName);
    }
}
