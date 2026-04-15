// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.capability.projectile;

import net.minecraft.nbt.NBTBase;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import java.util.Optional;
import net.minecraft.util.DamageSource;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public class CapabilityTinkerProjectile implements Capability.IStorage<ITinkerProjectile>
{
    @CapabilityInject(ITinkerProjectile.class)
    public static Capability<ITinkerProjectile> PROJECTILE_CAPABILITY;
    private static final CapabilityTinkerProjectile INSTANCE;
    
    private CapabilityTinkerProjectile() {
    }
    
    public static Optional<ITinkerProjectile> getTinkerProjectile(final DamageSource source) {
        if (source.func_76352_a()) {
            return getTinkerProjectile(source.func_76364_f());
        }
        return Optional.empty();
    }
    
    public static Optional<ITinkerProjectile> getTinkerProjectile(final Entity entity) {
        ITinkerProjectile capability = null;
        if (entity != null && entity.hasCapability((Capability)CapabilityTinkerProjectile.PROJECTILE_CAPABILITY, (EnumFacing)null)) {
            capability = (ITinkerProjectile)entity.getCapability((Capability)CapabilityTinkerProjectile.PROJECTILE_CAPABILITY, (EnumFacing)null);
        }
        return Optional.ofNullable(capability);
    }
    
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)ITinkerProjectile.class, (Capability.IStorage)CapabilityTinkerProjectile.INSTANCE, (Callable)TinkerProjectileHandler::new);
    }
    
    public NBTBase writeNBT(final Capability<ITinkerProjectile> capability, final ITinkerProjectile instance, final EnumFacing side) {
        return null;
    }
    
    public void readNBT(final Capability<ITinkerProjectile> capability, final ITinkerProjectile instance, final EnumFacing side, final NBTBase nbt) {
    }
    
    static {
        CapabilityTinkerProjectile.PROJECTILE_CAPABILITY = null;
        INSTANCE = new CapabilityTinkerProjectile();
    }
}
