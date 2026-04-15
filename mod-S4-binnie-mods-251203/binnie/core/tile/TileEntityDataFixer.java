// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.tile;

import binnie.core.util.Log;
import binnie.core.util.MigrationUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;

public class TileEntityDataFixer implements IFixableData
{
    public int func_188216_a() {
        return 1;
    }
    
    public NBTTagCompound func_188217_a(final NBTTagCompound compound) {
        final String oldName = compound.func_74779_i("id").replace("minecraft:", "");
        final String remappedName = MigrationUtil.getRemappedTile(oldName);
        if (remappedName != null) {
            Log.debug("Remapped tile entity '{}' to '{}'.", oldName, remappedName);
            compound.func_74778_a("id", remappedName);
        }
        return compound;
    }
}
