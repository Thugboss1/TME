// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import net.minecraft.util.EnumFacing;
import java.util.Map;

public class CapabilityWrapperManager<IMPL, WRAPPER>
{
    private Map<EnumFacing, WRAPPER> wrappers;
    private Class<IMPL> typeClass;
    private Class<WRAPPER> wrapperClass;
    
    public CapabilityWrapperManager(final Class<IMPL> type, final Class<WRAPPER> wrapper) {
        this.wrappers = (Map<EnumFacing, WRAPPER>)new Reference2ObjectArrayMap(EnumFacing.field_82609_l.length + 1);
        this.typeClass = type;
        this.wrapperClass = wrapper;
    }
    
    public WRAPPER getWrapper(final IMPL impl, final EnumFacing facing) {
        try {
            if (this.wrappers.get(facing) == null) {
                final WRAPPER wrapper = this.wrapperClass.getConstructor(this.typeClass, EnumFacing.class).newInstance(impl, facing);
                this.wrappers.put(facing, wrapper);
            }
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
        return this.wrappers.get(facing);
    }
}
