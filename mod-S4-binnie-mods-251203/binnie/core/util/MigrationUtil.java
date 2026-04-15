// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import java.util.HashMap;
import net.minecraftforge.common.util.ModFixs;
import net.minecraftforge.common.util.CompoundDataFixer;
import net.minecraft.util.datafix.IFixableData;
import net.minecraft.util.datafix.IFixType;
import net.minecraft.util.datafix.FixTypes;
import net.minecraftforge.fml.common.FMLCommonHandler;
import binnie.core.tile.TileEntityDataFixer;
import javax.annotation.Nullable;
import java.util.Map;

public class MigrationUtil
{
    private static Map<String, String> remappedTiles;
    
    @Nullable
    public static String getRemappedTile(final String oldName) {
        if (MigrationUtil.remappedTiles.containsKey(oldName)) {
            return MigrationUtil.remappedTiles.get(oldName);
        }
        return null;
    }
    
    public static boolean addRemappedTile(final String oldName, final String newName) {
        if (MigrationUtil.remappedTiles.containsKey(oldName)) {
            return false;
        }
        MigrationUtil.remappedTiles.put(oldName, newName);
        return true;
    }
    
    public static void RegisterFixable() {
        final TileEntityDataFixer tileEntityDataFixer = new TileEntityDataFixer();
        final CompoundDataFixer compoundDataFixer = FMLCommonHandler.instance().getDataFixer();
        final ModFixs modFixs = compoundDataFixer.init("binniecore", tileEntityDataFixer.func_188216_a());
        modFixs.registerFix((IFixType)FixTypes.BLOCK_ENTITY, (IFixableData)tileEntityDataFixer);
    }
    
    static {
        MigrationUtil.remappedTiles = new HashMap<String, String>();
        addRemappedTile("botany.tile.flower", "botany:tile.flower");
        addRemappedTile("botany.tile.ceramic", "botany:tile.ceramic");
        addRemappedTile("botany.tile.ceramicBrick", "botany:tile.ceramicBrick");
        addRemappedTile("binnie.tile.metadata", "binniecore:tile.metadata");
        addRemappedTile("binnie.tile.machine", "binniecore:tile.machine");
        addRemappedTile("extrabees.tile.alveary", "extrabees:tile.alveary");
        addRemappedTile("binnie.tile.nursery", "extratrees:tile.nursery");
    }
}
