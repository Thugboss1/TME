// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections;

import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import java.util.Collection;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.profiler.Profiler;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.storage.ISaveHandler;
import pl.asie.foamfix.coremod.patches.IFoamFixWorldRemovable;
import net.minecraft.world.World;

public class WorldRemovalInject extends World implements IFoamFixWorldRemovable
{
    protected WorldRemovalInject(final ISaveHandler saveHandlerIn, final WorldInfo info, final WorldProvider providerIn, final Profiler profilerIn, final boolean client) {
        super(saveHandlerIn, info, providerIn, profilerIn, client);
    }
    
    protected IChunkProvider func_72970_h() {
        return null;
    }
    
    protected boolean func_175680_a(final int x, final int z, final boolean allowEmpty) {
        return false;
    }
    
    public void foamfix_removeUnloadedEntities() {
        this.field_72984_F.func_76320_a("entities");
        this.field_72984_F.func_76320_a("remove");
        if (!this.field_72997_g.isEmpty()) {
            this.field_72996_f.removeAll(this.field_72997_g);
            for (final Entity entity : this.field_72997_g) {
                final int j = entity.field_70176_ah;
                final int k1 = entity.field_70164_aj;
                if (entity.field_70175_ag && this.func_175680_a(j, k1, true)) {
                    this.func_72964_e(j, k1).func_76622_b(entity);
                }
            }
            for (final Entity entity : this.field_72997_g) {
                this.func_72847_b(entity);
            }
            this.field_72997_g.clear();
        }
        this.field_72984_F.func_76318_c("blockEntities");
        if (!this.field_147483_b.isEmpty()) {
            for (final TileEntity tile : this.field_147483_b) {
                tile.onChunkUnload();
            }
            this.field_175730_i.removeAll(this.field_147483_b);
            this.field_147482_g.removeAll(this.field_147483_b);
            this.field_147483_b.clear();
        }
        this.field_72984_F.func_76319_b();
        this.field_72984_F.func_76319_b();
    }
}
