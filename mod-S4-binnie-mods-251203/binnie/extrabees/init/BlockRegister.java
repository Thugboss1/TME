// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.init;

import net.minecraft.block.Block;
import forestry.api.apiculture.IAlleleBeeSpecies;
import binnie.extrabees.utils.config.ConfigurationMain;
import forestry.apiculture.genetics.IBeeDefinition;
import binnie.extrabees.utils.HiveDrop;
import binnie.extrabees.genetics.ExtraBeeDefinition;
import forestry.api.apiculture.IHiveDrop;
import binnie.extrabees.blocks.type.EnumHiveType;
import binnie.extrabees.utils.Utils;
import forestry.apiculture.genetics.BeeDefinition;
import binnie.extrabees.blocks.BlockExtraBeeHives;
import binnie.extrabees.ExtraBees;
import binnie.extrabees.modules.ModuleCore;
import binnie.extrabees.blocks.BlockEctoplasm;

public final class BlockRegister
{
    public static void preInitBlocks() {
        ModuleCore.ectoplasm = (Block)new BlockEctoplasm();
        ExtraBees.proxy.registerBlock(ModuleCore.ectoplasm);
        ModuleCore.hive = new BlockExtraBeeHives();
        ExtraBees.proxy.registerBlock(ModuleCore.hive);
    }
    
    public static void doInitBlocks() {
        final IAlleleBeeSpecies valiantSpecies = Utils.getSpecies(BeeDefinition.VALIANT);
        EnumHiveType.WATER.addDrops((IHiveDrop)new HiveDrop((IBeeDefinition)ExtraBeeDefinition.WATER, 0.8).setIgnobleShare(0.5), (IHiveDrop)new HiveDrop(valiantSpecies, 0.03).setIgnobleShare(0.5));
        EnumHiveType.ROCK.addDrops((IHiveDrop)new HiveDrop((IBeeDefinition)ExtraBeeDefinition.ROCK, 0.8).setIgnobleShare(0.5), (IHiveDrop)new HiveDrop(valiantSpecies, 0.03).setIgnobleShare(0.5));
        EnumHiveType.NETHER.addDrops((IHiveDrop)new HiveDrop((IBeeDefinition)ExtraBeeDefinition.BASALT, 0.8).setIgnobleShare(0.5), (IHiveDrop)new HiveDrop(valiantSpecies, 0.03).setIgnobleShare(0.5));
        EnumHiveType.MARBLE.addDrops((IHiveDrop)new HiveDrop((IBeeDefinition)ExtraBeeDefinition.MARBLE, 0.8).setIgnobleShare(0.5), (IHiveDrop)new HiveDrop(valiantSpecies, 0.03).setIgnobleShare(0.5));
        if (!ConfigurationMain.isCanQuarryMineHives()) {}
    }
}
