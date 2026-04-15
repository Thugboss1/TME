// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.gen.village;

import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.structure.StructureComponent;
import java.util.List;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import net.minecraft.block.properties.IProperty;
import de.teamlapen.vampirism.blocks.BlockChurchAltar;
import de.teamlapen.vampirism.core.ModBlocks;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import java.util.Random;
import net.minecraft.world.gen.structure.StructureVillagePieces;

public class VillagePieceModChurch extends StructureVillagePieces.Church
{
    public VillagePieceModChurch() {
    }
    
    public VillagePieceModChurch(final StructureVillagePieces.Start start, final int p_i45564_2_, final Random rand, final StructureBoundingBox p_i45564_4_, final EnumFacing facing) {
        super(start, p_i45564_2_, rand, p_i45564_4_, facing);
    }
    
    public boolean func_74875_a(@Nonnull final World worldIn, @Nonnull final Random random, @Nonnull final StructureBoundingBox structureBoundingBoxIn) {
        super.func_74875_a(worldIn, random, structureBoundingBoxIn);
        this.func_175811_a(worldIn, ModBlocks.church_altar.func_176223_P().func_177226_a((IProperty)BlockChurchAltar.FACING, (Comparable)EnumFacing.SOUTH), 2, 2, 7, structureBoundingBoxIn);
        return true;
    }
    
    static /* synthetic */ boolean access$000(final StructureBoundingBox x0) {
        return func_74895_a(x0);
    }
    
    public static class CreationHandler implements VillagerRegistry.IVillageCreationHandler
    {
        public StructureVillagePieces.Village buildComponent(final StructureVillagePieces.PieceWeight villagePiece, final StructureVillagePieces.Start startPiece, final List<StructureComponent> pieces, final Random random, final int p1, final int p2, final int p3, final EnumFacing facing, final int p5) {
            final StructureBoundingBox structureboundingbox = StructureBoundingBox.func_175897_a(p1, p2, p3, 0, 0, 0, 5, 12, 9, facing);
            return (StructureVillagePieces.Village)((VillagePieceModChurch.access$000(structureboundingbox) && StructureComponent.func_74883_a((List)pieces, structureboundingbox) == null) ? new VillagePieceModChurch(startPiece, p5, random, structureboundingbox, facing) : null);
        }
        
        public Class<?> getComponentClass() {
            return VillagePieceModChurch.class;
        }
        
        public StructureVillagePieces.PieceWeight getVillagePieceWeight(final Random random, final int terrainType) {
            return new StructureVillagePieces.PieceWeight((Class)VillagePieceModChurch.class, 20, MathHelper.func_76136_a(random, 0, 1 + terrainType));
        }
    }
}
