// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ndrei.teslacorelib.TeslaCoreLib;
import net.ndrei.teslacorelib.tileentities.ElectricMachine;
import net.minecraft.item.ItemStack;
import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019" }, d2 = { "Lnet/ndrei/teslacorelib/items/EnergyUpgrade;", "Lnet/ndrei/teslacorelib/items/BaseTieredAddon;", "tier", "", "(I)V", "addonFunction", "", "getAddonFunction", "()Ljava/lang/String;", "getTier", "()I", "workEnergyMultiplier", "", "getWorkEnergyMultiplier", "()F", "canBeAddedTo", "", "machine", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "onAdded", "", "addon", "Lnet/minecraft/item/ItemStack;", "onRemoved", "Companion", "tesla-core-lib" })
public abstract class EnergyUpgrade extends BaseTieredAddon
{
    private final int tier;
    public static final Companion Companion;
    
    @NotNull
    @Override
    protected String getAddonFunction() {
        return "energy";
    }
    
    @Override
    public float getWorkEnergyMultiplier() {
        return 0.75f;
    }
    
    @Override
    public boolean canBeAddedTo(@NotNull final SidedTileEntity machine) {
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        return EnergyUpgrade.Companion.canBeAddedToMachine$tesla_core_lib(machine) && super.canBeAddedTo(machine);
    }
    
    @Override
    public void onAdded(@NotNull final ItemStack addon, @NotNull final SidedTileEntity machine) {
        Intrinsics.checkParameterIsNotNull((Object)addon, "addon");
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        super.onAdded(addon, machine);
        SidedTileEntity sidedTileEntity = machine;
        if (!(machine instanceof ElectricMachine)) {
            sidedTileEntity = null;
        }
        final ElectricMachine electricMachine = (ElectricMachine)sidedTileEntity;
        if (electricMachine != null) {
            electricMachine.updateWorkEnergyCapacity();
        }
    }
    
    @Override
    public void onRemoved(@NotNull final ItemStack addon, @NotNull final SidedTileEntity machine) {
        Intrinsics.checkParameterIsNotNull((Object)addon, "addon");
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        super.onRemoved(addon, machine);
        SidedTileEntity sidedTileEntity = machine;
        if (!(machine instanceof ElectricMachine)) {
            sidedTileEntity = null;
        }
        final ElectricMachine electricMachine = (ElectricMachine)sidedTileEntity;
        if (electricMachine != null) {
            electricMachine.updateWorkEnergyCapacity();
        }
    }
    
    @Override
    protected int getTier() {
        return this.tier;
    }
    
    public EnergyUpgrade(final int tier) {
        super("teslacorelib", TeslaCoreLib.INSTANCE.getCreativeTab(), "energy_tier" + tier);
        this.tier = tier;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/items/EnergyUpgrade$Companion;", "", "()V", "canBeAddedToMachine", "", "machine", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "canBeAddedToMachine$tesla_core_lib", "tesla-core-lib" })
    public static final class Companion
    {
        public final boolean canBeAddedToMachine$tesla_core_lib(@NotNull final SidedTileEntity machine) {
            Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
            return machine instanceof ElectricMachine && ((ElectricMachine)machine).supportsEnergyUpgrades();
        }
        
        private Companion() {
        }
    }
}
