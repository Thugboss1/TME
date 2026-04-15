// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import net.minecraftforge.registries.IForgeRegistry;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.items.RegisteredItem;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.minecraft.item.Item;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B0\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f" }, d2 = { "Lnet/ndrei/teslacorelib/MaterialItemRegistry;", "Lnet/ndrei/teslacorelib/MaterialRegistry;", "Lnet/minecraft/item/Item;", "configFlag", "", "oreDictify", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "material", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "addMaterial", "", "item", "Lnet/ndrei/teslacorelib/items/RegisteredItem;", "tesla-core-lib" })
public abstract class MaterialItemRegistry extends MaterialRegistry<Item>
{
    public final void addMaterial(@NotNull final String material, @NotNull final RegisteredItem item) {
        Intrinsics.checkParameterIsNotNull((Object)material, "material");
        Intrinsics.checkParameterIsNotNull((Object)item, "item");
        this.addMaterial(material, (kotlin.jvm.functions.Function1<? super net.minecraftforge.registries.IForgeRegistry<Item>, ? extends Item>)new MaterialItemRegistry$addMaterial.MaterialItemRegistry$addMaterial$1(item));
    }
    
    public MaterialItemRegistry(@NotNull final String configFlag, @NotNull final Function1<? super String, String> oreDictify) {
        Intrinsics.checkParameterIsNotNull((Object)configFlag, "configFlag");
        Intrinsics.checkParameterIsNotNull((Object)oreDictify, "oreDictify");
        super(configFlag, oreDictify);
    }
}
