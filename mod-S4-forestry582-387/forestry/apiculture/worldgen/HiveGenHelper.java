// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.worldgen;

import net.minecraft.block.Block;
import forestry.api.apiculture.hives.IHiveGen;
import forestry.api.apiculture.hives.IHiveGenHelper;

public class HiveGenHelper implements IHiveGenHelper
{
    private static final IHiveGen treeGen;
    
    @Override
    public IHiveGen ground(final Block... validGroundBlocks) {
        return new HiveGenGround(validGroundBlocks);
    }
    
    @Override
    public IHiveGen tree() {
        return HiveGenHelper.treeGen;
    }
    
    static {
        treeGen = new HiveGenTree();
    }
}
