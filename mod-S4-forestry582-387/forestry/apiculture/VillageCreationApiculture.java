// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureComponent;
import java.util.List;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import java.util.Random;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import forestry.apiculture.worldgen.VillageApiaristHouse;
import net.minecraftforge.fml.common.registry.VillagerRegistry;

public class VillageCreationApiculture implements VillagerRegistry.IVillageCreationHandler
{
    public static void registerVillageComponents() {
        MapGenStructureIO.func_143031_a((Class)VillageApiaristHouse.class, "Forestry:BeeHouse");
    }
    
    public StructureVillagePieces.PieceWeight getVillagePieceWeight(final Random random, final int size) {
        return new StructureVillagePieces.PieceWeight((Class)VillageApiaristHouse.class, 15, MathHelper.func_76136_a(random, size, 1 + size));
    }
    
    public Class<?> getComponentClass() {
        return VillageApiaristHouse.class;
    }
    
    @Nullable
    public StructureVillagePieces.Village buildComponent(final StructureVillagePieces.PieceWeight villagePiece, final StructureVillagePieces.Start startPiece, final List<StructureComponent> pieces, final Random random, final int p1, final int p2, final int p3, final EnumFacing facing, final int p5) {
        return (StructureVillagePieces.Village)VillageApiaristHouse.buildComponent(startPiece, pieces, random, p1, p2, p3, facing, p5);
    }
}
