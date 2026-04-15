// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks;

import org.jetbrains.annotations.NotNull;
import net.minecraft.block.Block;
import net.minecraftforge.registries.IForgeRegistry;
import kotlin.Metadata;
import net.ndrei.teslacorelib.items.ISelfRegisteringItem;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/ISelfRegisteringBlock;", "Lnet/ndrei/teslacorelib/items/ISelfRegisteringItem;", "registerBlock", "", "registry", "Lnet/minecraftforge/registries/IForgeRegistry;", "Lnet/minecraft/block/Block;", "tesla-core-lib" })
public interface ISelfRegisteringBlock extends ISelfRegisteringItem
{
    void registerBlock(@NotNull final IForgeRegistry<Block> p0);
}
