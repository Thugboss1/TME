// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items;

import net.minecraft.creativetab.CreativeTabs;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IntIterator;
import java.util.Collection;
import kotlin.ranges.IntRange;
import java.util.Map;
import java.util.HashMap;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.ResourceLocation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0000H\u0004J\u001e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0010J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\b\u001a\u00020\u00038TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018" }, d2 = { "Lnet/ndrei/teslacorelib/items/BaseTieredAddon;", "Lnet/ndrei/teslacorelib/items/BaseAddon;", "modId", "", "tab", "Lnet/minecraft/creativetab/CreativeTabs;", "registryName", "(Ljava/lang/String;Lnet/minecraft/creativetab/CreativeTabs;Ljava/lang/String;)V", "addonFunction", "getAddonFunction", "()Ljava/lang/String;", "tier", "", "getTier", "()I", "canBeAddedTo", "", "machine", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "hasSameFunction", "other", "isTierValid", "ignoreSameTier", "isValid", "tesla-core-lib" })
public class BaseTieredAddon extends BaseAddon
{
    protected final boolean hasSameFunction(@Nullable final BaseTieredAddon other) {
        return other != null && (this.getClass().isAssignableFrom(other.getClass()) || Intrinsics.areEqual((Object)this.getAddonFunction(), (Object)other.getAddonFunction()));
    }
    
    @NotNull
    protected String getAddonFunction() {
        final ResourceLocation registryName = this.getRegistryName();
        if (registryName == null) {
            Intrinsics.throwNpe();
        }
        final String string = registryName.toString();
        Intrinsics.checkExpressionValueIsNotNull((Object)string, "this.registryName!!.toString()");
        return string;
    }
    
    protected int getTier() {
        return 1;
    }
    
    public final boolean isTierValid(@NotNull final SidedTileEntity machine, final int tier, final boolean ignoreSameTier) {
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        if (tier == 1 && ignoreSameTier) {
            return true;
        }
        final HashMap tiers = new HashMap();
        final List addons = machine.getAddons();
        for (final BaseAddon addon : addons) {
            if (!(addon instanceof BaseTieredAddon)) {
                continue;
            }
            final BaseAddon tiered = addon;
            if (!this.hasSameFunction((BaseTieredAddon)tiered)) {
                continue;
            }
            if (((BaseTieredAddon)tiered).getTier() == tier && !ignoreSameTier) {
                return false;
            }
            tiers.put(((BaseTieredAddon)tiered).getTier(), tiered);
        }
        if (tier != 1 || tiers.size() != 0) {
            final Iterable $receiver$iv = (Iterable)new IntRange(1, tier - 1);
            boolean b = false;
            Label_0248: {
                if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                    b = false;
                }
                else {
                    final Iterator iterator2 = $receiver$iv.iterator();
                    while (iterator2.hasNext()) {
                        final int it;
                        final int element$iv = it = ((IntIterator)iterator2).nextInt();
                        if (tiers.containsKey(it)) {
                            b = true;
                            break Label_0248;
                        }
                    }
                    b = false;
                }
            }
            if (!b) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean canBeAddedTo(@NotNull final SidedTileEntity machine) {
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        return this.isTierValid(machine, this.getTier(), false);
    }
    
    @Override
    public boolean isValid(@NotNull final SidedTileEntity machine) {
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        return super.isValid(machine) && this.isTierValid(machine, this.getTier(), true);
    }
    
    public BaseTieredAddon(@NotNull final String modId, @NotNull final CreativeTabs tab, @NotNull final String registryName) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)tab, "tab");
        Intrinsics.checkParameterIsNotNull((Object)registryName, "registryName");
        super(modId, tab, registryName);
    }
}
