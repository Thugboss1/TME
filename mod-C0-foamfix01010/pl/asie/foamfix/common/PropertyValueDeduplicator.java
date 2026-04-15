// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.common;

import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Set;
import pl.asie.foamfix.client.IDeduplicatingStorage;
import java.util.Collection;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import gnu.trove.set.hash.TCustomHashSet;
import gnu.trove.strategy.HashingStrategy;
import pl.asie.foamfix.util.DeduplicatingStorageTrove;
import pl.asie.foamfix.util.HashingStrategies;

public class PropertyValueDeduplicator
{
    public int successfuls;
    
    public void deduplicate() {
        final IDeduplicatingStorage storage = new DeduplicatingStorageTrove(HashingStrategies.GENERIC);
        final Set<IProperty> checkedProperties = (Set<IProperty>)new TCustomHashSet((HashingStrategy)HashingStrategies.IDENTITY);
        for (final Block b : ForgeRegistries.BLOCKS) {
            if (b.getRegistryName() == null || !"immersiveengineering".equals(b.getRegistryName().func_110624_b())) {
                for (final IProperty property : b.func_176194_O().func_177623_d()) {
                    try {
                        if (!checkedProperties.add(property)) {
                            continue;
                        }
                        final Collection allowedValues = property.func_177700_c();
                        final Collection newAllowedValues = storage.deduplicate(allowedValues);
                        if (newAllowedValues == allowedValues) {
                            continue;
                        }
                        for (final Field f : property.getClass().getDeclaredFields()) {
                            f.setAccessible(true);
                            final Object o = f.get(property);
                            if (o == allowedValues) {
                                f.set(property, newAllowedValues);
                                ++this.successfuls;
                            }
                        }
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
