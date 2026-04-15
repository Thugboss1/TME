// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix;

import com.google.common.cache.CacheBuilder;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.jar.Manifest;
import java.util.Map;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.launchwrapper.LaunchClassLoader;
import net.minecraft.util.ResourceLocation;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.tileentity.TileEntity;
import pl.asie.foamfix.common.TileEntityFasterHopper;
import pl.asie.foamfix.shared.FoamFixShared;

public class ProxyCommon
{
    public void preInit() {
        if (FoamFixShared.config.geFasterHopper) {
            TileEntity.func_190560_a("hopper", (Class)TileEntityFasterHopper.class);
            FoamFix.TILE_OVERRIDES.put((Class<? extends TileEntity>)TileEntityHopper.class, new ResourceLocation("hopper"));
        }
        if (this.getClass().getClassLoader() instanceof LaunchClassLoader && FoamFixShared.config.lwRemovePackageManifestMap) {
            FoamFix.logger.info("Removing LaunchWrapper package manifest map...");
            try {
                final LaunchClassLoader loader = (LaunchClassLoader)this.getClass().getClassLoader();
                final Field pmField = ReflectionHelper.findField((Class)LaunchClassLoader.class, new String[] { "packageManifests" });
                pmField.set(loader, new Map<Package, Manifest>() {
                    @Override
                    public int size() {
                        return 0;
                    }
                    
                    @Override
                    public boolean isEmpty() {
                        return true;
                    }
                    
                    @Override
                    public boolean containsKey(final Object o) {
                        return false;
                    }
                    
                    @Override
                    public boolean containsValue(final Object o) {
                        return false;
                    }
                    
                    @Override
                    public Manifest get(final Object o) {
                        return null;
                    }
                    
                    @Override
                    public Manifest put(final Package o, final Manifest o2) {
                        return o2;
                    }
                    
                    @Override
                    public Manifest remove(final Object o) {
                        return null;
                    }
                    
                    @Override
                    public void putAll(final Map map) {
                    }
                    
                    @Override
                    public void clear() {
                    }
                    
                    @Override
                    public Set keySet() {
                        return Collections.emptySet();
                    }
                    
                    @Override
                    public Collection values() {
                        return Collections.emptySet();
                    }
                    
                    @Override
                    public Set<Entry<Package, Manifest>> entrySet() {
                        return Collections.emptySet();
                    }
                });
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public void init() {
        if (this.getClass().getClassLoader() instanceof LaunchClassLoader && FoamFixShared.config.lwWeakenResourceCache) {
            FoamFix.logger.info("Weakening LaunchWrapper resource cache...");
            try {
                final LaunchClassLoader loader = (LaunchClassLoader)this.getClass().getClassLoader();
                final Field resourceCacheField = ReflectionHelper.findField((Class)LaunchClassLoader.class, new String[] { "resourceCache" });
                final Map oldResourceCache = (Map)resourceCacheField.get(loader);
                final Map newResourceCache = CacheBuilder.newBuilder().weakValues().build().asMap();
                newResourceCache.putAll(oldResourceCache);
                resourceCacheField.set(loader, newResourceCache);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public void postInit() {
        FoamFix.updateRamSaved();
    }
    
    public void refreshResources() {
    }
    
    public void updateFasterAnimationFlag() {
    }
}
