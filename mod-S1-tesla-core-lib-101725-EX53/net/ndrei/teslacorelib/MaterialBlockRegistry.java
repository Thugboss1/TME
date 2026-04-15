// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import net.minecraftforge.registries.IForgeRegistry;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.blocks.OrientedBlock;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.minecraft.block.Block;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B0\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012!\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\u0010\nJ\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e¨\u0006\u000f" }, d2 = { "Lnet/ndrei/teslacorelib/MaterialBlockRegistry;", "Lnet/ndrei/teslacorelib/MaterialRegistry;", "Lnet/minecraft/block/Block;", "configFlag", "", "oreDictify", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "material", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "addMaterial", "", "block", "Lnet/ndrei/teslacorelib/blocks/OrientedBlock;", "tesla-core-lib" })
public abstract class MaterialBlockRegistry extends MaterialRegistry<Block>
{
    public final void addMaterial(@NotNull final String material, @NotNull final OrientedBlock<?> block) {
        Intrinsics.checkParameterIsNotNull((Object)material, "material");
        Intrinsics.checkParameterIsNotNull((Object)block, "block");
        this.addMaterial(material, (kotlin.jvm.functions.Function1<? super net.minecraftforge.registries.IForgeRegistry<Block>, ? extends Block>)new MaterialBlockRegistry$addMaterial.MaterialBlockRegistry$addMaterial$1((OrientedBlock)block));
    }
    
    public MaterialBlockRegistry(@NotNull final String configFlag, @NotNull final Function1<? super String, String> oreDictify) {
        Intrinsics.checkParameterIsNotNull((Object)configFlag, "configFlag");
        Intrinsics.checkParameterIsNotNull((Object)oreDictify, "oreDictify");
        super(configFlag, oreDictify);
    }
}
