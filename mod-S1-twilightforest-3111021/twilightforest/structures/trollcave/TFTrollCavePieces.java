// 
// Decompiled by Procyon v0.6.0
// 

package twilightforest.structures.trollcave;

import net.minecraft.world.gen.structure.MapGenStructureIO;
import twilightforest.structures.start.StructureStartTrollCave;

public class TFTrollCavePieces
{
    public static void registerPieces() {
        MapGenStructureIO.func_143034_b((Class)StructureStartTrollCave.class, "TFTC");
        MapGenStructureIO.func_143031_a((Class)ComponentTFTrollCaveMain.class, "TFTCMai");
        MapGenStructureIO.func_143031_a((Class)ComponentTFTrollCaveConnect.class, "TFTCCon");
        MapGenStructureIO.func_143031_a((Class)ComponentTFTrollCaveGarden.class, "TFTCGard");
        MapGenStructureIO.func_143031_a((Class)ComponentTFTrollCloud.class, "TFTCloud");
        MapGenStructureIO.func_143031_a((Class)ComponentTFCloudCastle.class, "TFClCa");
        MapGenStructureIO.func_143031_a((Class)ComponentTFCloudTree.class, "TFClTr");
        MapGenStructureIO.func_143031_a((Class)ComponentTFTrollVault.class, "TFTCVa");
    }
}
