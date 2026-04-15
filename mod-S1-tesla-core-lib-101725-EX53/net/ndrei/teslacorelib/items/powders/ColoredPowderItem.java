// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items.powders;

import net.ndrei.teslacorelib.TeslaCoreLib;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.creativetab.CreativeTabs;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.ndrei.teslacorelib.compatibility.IItemColorDelegate;
import net.ndrei.teslacorelib.items.RegisteredItem;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u0002B-\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\nB;\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0006H\u0016J\u0006\u0010\u001a\u001a\u00020\u001bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u001c" }, d2 = { "Lnet/ndrei/teslacorelib/items/powders/ColoredPowderItem;", "Lnet/ndrei/teslacorelib/items/RegisteredItem;", "Lnet/ndrei/teslacorelib/compatibility/IItemColorDelegate;", "materialName", "", "color", "", "smeltingExperience", "", "smeltingResult", "(Ljava/lang/String;IFLjava/lang/String;)V", "modId", "creativeTabs", "Lnet/minecraft/creativetab/CreativeTabs;", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;IFLjava/lang/String;)V", "getColor", "()I", "getMaterialName", "()Ljava/lang/String;", "getSmeltingExperience", "()F", "getSmeltingResult", "getColorFromItemStack", "stack", "Lnet/minecraft/item/ItemStack;", "tintIndex", "registerRenderer", "", "tesla-core-lib" })
public abstract class ColoredPowderItem extends RegisteredItem implements IItemColorDelegate
{
    @NotNull
    private final String materialName;
    private final int color;
    private final float smeltingExperience;
    @Nullable
    private final String smeltingResult;
    
    @Override
    public final void registerRenderer() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(new ResourceLocation("teslacorelib", "colored_powder_base"), "inventory"));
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
    
    public final float getSmeltingExperience() {
        return this.smeltingExperience;
    }
    
    @Nullable
    public final String getSmeltingResult() {
        return this.smeltingResult;
    }
    
    public ColoredPowderItem(@NotNull final String modId, @NotNull final CreativeTabs creativeTabs, @NotNull final String materialName, final int color, final float smeltingExperience, @Nullable final String smeltingResult) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)creativeTabs, "creativeTabs");
        Intrinsics.checkParameterIsNotNull((Object)materialName, "materialName");
        super(modId, creativeTabs, "powder_" + materialName);
        this.materialName = materialName;
        this.color = color;
        this.smeltingExperience = smeltingExperience;
        this.smeltingResult = smeltingResult;
    }
    
    public ColoredPowderItem(@NotNull final String materialName, final int color, final float smeltingExperience, @Nullable final String smeltingResult) {
        Intrinsics.checkParameterIsNotNull((Object)materialName, "materialName");
        this("teslacorelib", TeslaCoreLib.INSTANCE.getCreativeTab(), materialName, color, smeltingExperience, smeltingResult);
    }
}
