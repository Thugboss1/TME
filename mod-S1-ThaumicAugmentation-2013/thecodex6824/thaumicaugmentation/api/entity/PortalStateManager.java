// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.entity;

import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IPortalBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.Entity;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

public final class PortalStateManager
{
    private static final Object2IntOpenHashMap<Entity> TRACKED;
    
    private PortalStateManager() {
    }
    
    public static void markEntityInPortal(final Entity entity) {
        final IPortalState state = (IPortalState)entity.getCapability((Capability)CapabilityPortalState.PORTAL_STATE, (EnumFacing)null);
        if (state != null && !PortalStateManager.TRACKED.containsKey((Object)entity)) {
            state.setInPortal(true);
            PortalStateManager.TRACKED.put((Object)entity, 20);
        }
    }
    
    private static boolean findPortalBlock(final Entity entity) {
        final AxisAlignedBB box = entity.func_174813_aQ();
        if (box != null) {
            final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(0, 0, 0);
            for (int x = (int)Math.floor(box.field_72340_a); x < Math.ceil(box.field_72336_d); ++x) {
                for (int z = (int)Math.floor(box.field_72339_c); z < Math.ceil(box.field_72334_f); ++z) {
                    pos.func_181079_c(x, 0, z);
                    for (int y = (int)Math.floor(box.field_72338_b); y < Math.ceil(box.field_72337_e); ++y) {
                        if (entity.func_130014_f_().func_175667_e((BlockPos)pos)) {
                            final IBlockState state = entity.func_130014_f_().func_180495_p((BlockPos)pos);
                            if ((state.func_177228_b().containsKey((Object)IPortalBlock.PORTAL) && (boolean)state.func_177229_b((IProperty)IPortalBlock.PORTAL)) || (!state.func_177228_b().containsKey((Object)IPortalBlock.PORTAL) && state.func_177230_c() instanceof IPortalBlock)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
    
    private static boolean findPortalEntity(final Entity entity) {
        final AxisAlignedBB box = entity.func_174813_aQ();
        if (box != null) {
            for (final Entity other : entity.func_130014_f_().func_72872_a((Class)Entity.class, box)) {
                if (other != entity && other instanceof IPortalEntity) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static void tick() {
        if (!PortalStateManager.TRACKED.isEmpty()) {
            final ArrayList<Entity> toGetRidOf = new ArrayList<Entity>();
            for (final Entity entity : PortalStateManager.TRACKED.keySet()) {
                if (!findPortalBlock(entity) && !findPortalEntity(entity)) {
                    if (PortalStateManager.TRACKED.addTo((Object)entity, -1) != 1) {
                        continue;
                    }
                    final IPortalState state = (IPortalState)entity.getCapability((Capability)CapabilityPortalState.PORTAL_STATE, (EnumFacing)null);
                    if (state != null) {
                        state.setInPortal(false);
                    }
                    toGetRidOf.add(entity);
                }
                else {
                    PortalStateManager.TRACKED.put((Object)entity, 20);
                }
            }
            for (final Entity e : toGetRidOf) {
                PortalStateManager.TRACKED.removeInt((Object)e);
            }
        }
    }
    
    static {
        TRACKED = new Object2IntOpenHashMap();
    }
}
