// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import forestry.core.utils.Log;
import forestry.core.utils.MigrationHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;

public class TileEntityDataFixable implements IFixableData
{
    public int func_188216_a() {
        return 1;
    }
    
    public NBTTagCompound func_188217_a(final NBTTagCompound compound) {
        final String oldName = compound.func_74779_i("id").replace("minecraft:", "");
        if (oldName.startsWith("forestry.")) {
            final String remappedName = MigrationHelper.getRemappedTileName(oldName);
            if (remappedName != null) {
                Log.debug("Replaced old Tile Entity name '{}' with the remapped name '{}'.", oldName, remappedName);
                compound.func_74778_a("id", remappedName);
            }
            else {
                Log.error("Failed to find remapped name for the Tile Entity with the name {}.", oldName);
            }
        }
        return compound;
    }
}
