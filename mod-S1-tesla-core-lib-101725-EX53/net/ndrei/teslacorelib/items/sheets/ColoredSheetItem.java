// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items.sheets;

import net.ndrei.teslacorelib.TeslaCoreLib;
import net.minecraft.creativetab.CreativeTabs;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.ndrei.teslacorelib.compatibility.IItemColorDelegate;
import net.ndrei.teslacorelib.items.RegisteredItem;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B%\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J\u0006\u0010\u0014\u001a\u00020\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016" }, d2 = { "Lnet/ndrei/teslacorelib/items/sheets/ColoredSheetItem;", "Lnet/ndrei/teslacorelib/items/RegisteredItem;", "Lnet/ndrei/teslacorelib/compatibility/IItemColorDelegate;", "materialName", "", "color", "", "(Ljava/lang/String;I)V", "modId", "creativeTabs", "Lnet/minecraft/creativetab/CreativeTabs;", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;I)V", "getColor", "()I", "getMaterialName", "()Ljava/lang/String;", "getColorFromItemStack", "stack", "Lnet/minecraft/item/ItemStack;", "tintIndex", "registerRenderer", "", "tesla-core-lib" })
public abstract class ColoredSheetItem extends RegisteredItem implements IItemColorDelegate
{
    @NotNull
    private final String materialName;
    private final int color;
    
    @Override
    public final void registerRenderer() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(new ResourceLocation("teslacorelib", "colored_sheet_base"), "inventory"));
    }
    
    @Override
    public int getColorFromItemStack(@NotNull final ItemStack stack, final int tintIndex) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return this.color;
    }
    
    @NotNull
    public final String getMaterialName() {
        return this.materialName;
    }
    
    public final int getColor() {
        return this.color;
    }
    
    public ColoredSheetItem(@NotNull final String modId, @NotNull final CreativeTabs creativeTabs, @NotNull final String materialName, final int color) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)creativeTabs, "creativeTabs");
        Intrinsics.checkParameterIsNotNull((Object)materialName, "materialName");
        super(modId, creativeTabs, "sheet_" + materialName);
        this.materialName = materialName;
        this.color = color;
    }
    
    public ColoredSheetItem(@NotNull final String materialName, final int color) {
        Intrinsics.checkParameterIsNotNull((Object)materialName, "materialName");
        this("teslacorelib", TeslaCoreLib.INSTANCE.getCreativeTab(), materialName, color);
    }
}
