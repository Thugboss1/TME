// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.init;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import tk.zeitheron.botanicadds.blocks.BlockDecorativeMetal;
import tk.zeitheron.botanicadds.blocks.BlockGaiaPlate;
import tk.zeitheron.botanicadds.blocks.BlockDreamingPool;
import tk.zeitheron.botanicadds.blocks.BlockElvenAltar;
import tk.zeitheron.botanicadds.blocks.BlockElvenwoodLog;
import tk.zeitheron.botanicadds.blocks.BlockDummy;
import tk.zeitheron.botanicadds.blocks.BlockTerraCatalyst;
import tk.zeitheron.botanicadds.blocks.BlockManaTesseract;

public class BlocksBA
{
    public static final BlockManaTesseract MANA_TESSERACT;
    public static final BlockTerraCatalyst TERRA_CATALYST;
    public static final BlockDummy DREAMROCK;
    public static final BlockDummy MANA_LAPIS_BLOCK;
    public static final BlockDummy ELVEN_LAPIS_BLOCK;
    public static final BlockElvenwoodLog ELVENWOOD_LOG;
    public static final BlockElvenAltar ELVEN_ALTAR;
    public static final BlockDreamingPool DREAMING_POOL;
    public static final BlockGaiaPlate GAIA_PLATE;
    public static final BlockDecorativeMetal GAIASTEEL_BLOCK;
    
    static {
        MANA_TESSERACT = new BlockManaTesseract();
        TERRA_CATALYST = new BlockTerraCatalyst();
        DREAMROCK = new BlockDummy("dreamrock").setLexiconEntry(() -> LexiconData.elvenResources);
        MANA_LAPIS_BLOCK = new BlockDummy("mana_lapis_block").setLexiconEntry(() -> LexiconData.pool);
        ELVEN_LAPIS_BLOCK = new BlockDummy("elven_lapis_block").setLexiconEntry(() -> LexiconData.elvenResources);
        ELVENWOOD_LOG = new BlockElvenwoodLog();
        ELVEN_ALTAR = new BlockElvenAltar();
        DREAMING_POOL = new BlockDreamingPool();
        GAIA_PLATE = new BlockGaiaPlate();
        GAIASTEEL_BLOCK = new BlockDecorativeMetal("gaiasteel_block", new String[] { "blockGaiasteel" });
    }
}
