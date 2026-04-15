// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.capabilities;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import java.util.List;
import net.minecraft.entity.Entity;
import li.cil.scannable.api.scanning.ScanResult;
import java.util.function.Consumer;
import net.minecraft.util.math.Vec3d;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityInject;
import li.cil.scannable.api.scanning.ScanResultProvider;
import net.minecraftforge.common.capabilities.Capability;

public final class CapabilityScanResultProvider
{
    @CapabilityInject(ScanResultProvider.class)
    public static Capability<ScanResultProvider> SCAN_RESULT_PROVIDER_CAPABILITY;
    
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)ScanResultProvider.class, (Capability.IStorage)StorageScanResultProvider.INSTANCE, () -> NullScanResultProvider.INSTANCE);
    }
    
    private CapabilityScanResultProvider() {
    }
    
    private enum NullScanResultProvider implements ScanResultProvider
    {
        INSTANCE;
        
        @Override
        public int getEnergyCost(final EntityPlayer player, final ItemStack module) {
            return 0;
        }
        
        @Override
        public void initialize(final EntityPlayer player, final Collection<ItemStack> modules, final Vec3d center, final float radius, final int scanTicks) {
        }
        
        @Override
        public void computeScanResults(final Consumer<ScanResult> callback) {
        }
        
        @Override
        public boolean isValid(final ScanResult result) {
            return false;
        }
        
        @Override
        public void render(final Entity entity, final List<ScanResult> results, final float partialTicks) {
        }
        
        @Override
        public void reset() {
        }
    }
    
    private enum StorageScanResultProvider implements Capability.IStorage<ScanResultProvider>
    {
        INSTANCE;
        
        @Nullable
        public NBTBase writeNBT(final Capability<ScanResultProvider> capability, final ScanResultProvider instance, final EnumFacing side) {
            return null;
        }
        
        public void readNBT(final Capability<ScanResultProvider> capability, final ScanResultProvider instance, final EnumFacing side, final NBTBase nbt) {
        }
    }
}
