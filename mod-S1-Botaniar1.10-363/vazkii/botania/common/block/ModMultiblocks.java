// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.common.entity.EntityDoppleganger;
import vazkii.botania.common.block.tile.TileTerraPlate;
import vazkii.botania.common.block.tile.TileAlfPortal;
import vazkii.botania.common.block.tile.TileEnchanter;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;

public final class ModMultiblocks
{
    public static MultiblockSet enchanter;
    public static MultiblockSet alfPortal;
    public static MultiblockSet terrasteelPlate;
    public static MultiblockSet gaiaRitual;
    
    public static void init() {
        ModMultiblocks.enchanter = TileEnchanter.makeMultiblockSet();
        ModMultiblocks.alfPortal = TileAlfPortal.makeMultiblockSet();
        ModMultiblocks.terrasteelPlate = TileTerraPlate.makeMultiblockSet();
        ModMultiblocks.gaiaRitual = EntityDoppleganger.makeMultiblockSet();
    }
}
