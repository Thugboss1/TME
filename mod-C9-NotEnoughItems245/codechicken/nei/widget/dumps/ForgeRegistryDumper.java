// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget.dumps;

import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import net.minecraftforge.registries.IForgeRegistry;
import java.util.LinkedList;
import net.minecraftforge.registries.IForgeRegistryEntry;

public abstract class ForgeRegistryDumper<V extends IForgeRegistryEntry<V>> extends DataDumper
{
    public ForgeRegistryDumper(final String name) {
        super(name);
    }
    
    @Override
    public Iterable<String[]> dump(final int mode) {
        final LinkedList<String[]> list = new LinkedList<String[]>();
        final IForgeRegistry<V> registry = this.registry();
        for (final V obj : registry) {
            if (obj.getRegistryName() == null) {
                continue;
            }
            list.add(this.dump(obj, obj.getRegistryName()));
        }
        return list;
    }
    
    public abstract IForgeRegistry<V> registry();
    
    public abstract String[] dump(final V p0, final ResourceLocation p1);
    
    @Override
    public int modeCount() {
        return 1;
    }
}
