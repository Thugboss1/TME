// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import kotlin.jvm.functions.Function1;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.NonNullList;
import net.minecraft.item.crafting.FurnaceRecipes;
import kotlin.collections.CollectionsKt;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import kotlin.text.StringsKt;
import net.ndrei.teslacorelib.items.powders.ColoredPowderItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.Item;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007" }, d2 = { "Lnet/ndrei/teslacorelib/PowderRegistry;", "Lnet/ndrei/teslacorelib/MaterialItemRegistry;", "()V", "postProcessThing", "", "item", "Lnet/minecraft/item/Item;", "tesla-core-lib" })
public final class PowderRegistry extends MaterialItemRegistry
{
    public static final PowderRegistry INSTANCE;
    
    @Override
    public void postProcessThing(@NotNull final Item item) {
        Intrinsics.checkParameterIsNotNull((Object)item, "item");
        if (item instanceof ColoredPowderItem) {
            final NonNullList ores = OreDictionary.getOres("ingot" + StringsKt.capitalize(((ColoredPowderItem)item).getMaterialName()));
            Intrinsics.checkExpressionValueIsNotNull((Object)ores, "OreDictionary.getOres(\"i\u2026erialName.capitalize()}\")");
            ItemStack stack = (ItemStack)CollectionsKt.firstOrNull((List)ores);
            if (stack == null) {
                final NonNullList ores2 = OreDictionary.getOres("gem" + StringsKt.capitalize(((ColoredPowderItem)item).getMaterialName()));
                Intrinsics.checkExpressionValueIsNotNull((Object)ores2, "OreDictionary.getOres(\"g\u2026erialName.capitalize()}\")");
                stack = (ItemStack)CollectionsKt.firstOrNull((List)ores2);
            }
            if (stack != null) {
                FurnaceRecipes.func_77602_a().func_151396_a(item, stack, 0.0f);
            }
        }
    }
    
    private PowderRegistry() {
        super("registerPowders", (Function1<? super String, String>)PowderRegistry$1.INSTANCE);
    }
    
    static {
        INSTANCE = new PowderRegistry();
    }
}
