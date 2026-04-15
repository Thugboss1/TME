// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items.gears;

import net.ndrei.teslacorelib.TeslaCoreLib;
import net.minecraft.creativetab.CreativeTabs;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import kotlin.Metadata;
import net.ndrei.teslacorelib.compatibility.IItemColorDelegate;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u000f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB%\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006H\u0016J\u0006\u0010\u0015\u001a\u00020\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0017" }, d2 = { "Lnet/ndrei/teslacorelib/items/gears/ColoredGearItem;", "Lnet/ndrei/teslacorelib/items/gears/BaseGearItem;", "Lnet/ndrei/teslacorelib/compatibility/IItemColorDelegate;", "materialName", "", "color", "", "(Ljava/lang/String;I)V", "gearType", "Lnet/ndrei/teslacorelib/items/gears/CoreGearType;", "(Lnet/ndrei/teslacorelib/items/gears/CoreGearType;)V", "modId", "creativeTabs", "Lnet/minecraft/creativetab/CreativeTabs;", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;I)V", "getColor", "()I", "getColorFromItemStack", "stack", "Lnet/minecraft/item/ItemStack;", "tintIndex", "registerRenderer", "", "tesla-core-lib" })
public abstract class ColoredGearItem extends BaseGearItem implements IItemColorDelegate
{
    private final int color;
    
    @Override
    public final void registerRenderer() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(new ResourceLocation("teslacorelib", "colored_gear_base"), "inventory"));
    }
    
    @Override
    public int getColorFromItemStack(@NotNull final ItemStack stack, final int tintIndex) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return this.color;
    }
    
    public final int getColor() {
        return this.color;
    }
    
    public ColoredGearItem(@NotNull final String modId, @NotNull final CreativeTabs creativeTabs, @NotNull final String materialName, final int color) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)creativeTabs, "creativeTabs");
        Intrinsics.checkParameterIsNotNull((Object)materialName, "materialName");
        super(modId, creativeTabs, materialName);
        this.color = color;
    }
    
    public ColoredGearItem(@NotNull final String materialName, final int color) {
        Intrinsics.checkParameterIsNotNull((Object)materialName, "materialName");
        this("teslacorelib", TeslaCoreLib.INSTANCE.getCreativeTab(), materialName, color);
    }
    
    public ColoredGearItem(@NotNull final CoreGearType gearType) {
        Intrinsics.checkParameterIsNotNull((Object)gearType, "gearType");
        this(gearType.getMaterial(), gearType.getColor());
    }
}
