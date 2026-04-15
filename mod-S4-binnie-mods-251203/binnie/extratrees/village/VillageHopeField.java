// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.village;

import binnie.extratrees.blocks.BlockHops;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import binnie.extratrees.modules.ModuleCore;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockCrops;
import net.minecraft.world.gen.structure.template.TemplateManager;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.world.gen.structure.StructureComponent;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.world.gen.structure.StructureVillagePieces;

public class VillageHopeField extends StructureVillagePieces.Village
{
    private Block cropTypeA;
    private Block cropTypeB;
    private Block cropTypeC;
    private Block cropTypeD;
    
    public VillageHopeField() {
    }
    
    public VillageHopeField(final StructureVillagePieces.Start start, final int type, final Random rand, final StructureBoundingBox boundingBox, final EnumFacing facing) {
        super(start, type);
        this.func_186164_a(facing);
        this.field_74887_e = boundingBox;
        this.cropTypeA = this.getRandomCropType(rand);
        this.cropTypeB = this.getRandomCropType(rand);
        this.cropTypeC = this.getRandomCropType(rand);
        this.cropTypeD = this.getRandomCropType(rand);
    }
    
    @Nullable
    public static VillageHopeField buildComponent(final StructureVillagePieces.Start startPiece, final List<StructureComponent> pieces, final Random random, final int structureMinX, final int structureMinY, final int structureMinZ, final EnumFacing facing, final int componentType) {
        final StructureBoundingBox bbox = StructureBoundingBox.func_175897_a(structureMinX, structureMinY, structureMinZ, 0, 0, 0, 13, 4, 9, facing);
        if (!func_74895_a(bbox) || StructureComponent.func_74883_a((List)pieces, bbox) != null) {
            return null;
        }
        return new VillageHopeField(startPiece, componentType, random, bbox, facing);
    }
    
    protected void func_143012_a(final NBTTagCompound tagCompound) {
        super.func_143012_a(tagCompound);
        tagCompound.func_74768_a("CA", Block.field_149771_c.func_148757_b((Object)this.cropTypeA));
        tagCompound.func_74768_a("CB", Block.field_149771_c.func_148757_b((Object)this.cropTypeB));
        tagCompound.func_74768_a("CC", Block.field_149771_c.func_148757_b((Object)this.cropTypeC));
        tagCompound.func_74768_a("CD", Block.field_149771_c.func_148757_b((Object)this.cropTypeD));
    }
    
    protected void func_143011_b(final NBTTagCompound tagCompound, final TemplateManager manager) {
        super.func_143011_b(tagCompound, manager);
        this.cropTypeA = Block.func_149729_e(tagCompound.func_74762_e("CA"));
        this.cropTypeB = Block.func_149729_e(tagCompound.func_74762_e("CB"));
        this.cropTypeC = Block.func_149729_e(tagCompound.func_74762_e("CC"));
        this.cropTypeD = Block.func_149729_e(tagCompound.func_74762_e("CD"));
        if (!(this.cropTypeA instanceof BlockCrops)) {
            this.cropTypeA = Blocks.field_150464_aj;
        }
        if (!(this.cropTypeB instanceof BlockCrops)) {
            this.cropTypeB = Blocks.field_150459_bM;
        }
        if (!(this.cropTypeC instanceof BlockCrops)) {
            this.cropTypeC = Blocks.field_150469_bN;
        }
        if (!(this.cropTypeD instanceof BlockCrops)) {
            this.cropTypeD = Blocks.field_185773_cZ;
        }
    }
    
    private Block getRandomCropType(final Random rand) {
        switch (rand.nextInt(10)) {
            case 0:
            case 1: {
                return Blocks.field_150459_bM;
            }
            case 2:
            case 3: {
                return Blocks.field_150469_bN;
            }
            case 4: {
                return Blocks.field_185773_cZ;
            }
            case 5:
            case 6: {
                return (Block)ModuleCore.hops;
            }
            default: {
                return Blocks.field_150464_aj;
            }
        }
    }
    
    public boolean func_74875_a(final World worldIn, final Random randomIn, final StructureBoundingBox structureBoundingBoxIn) {
        if (this.field_143015_k < 0) {
            this.field_143015_k = this.func_74889_b(worldIn, structureBoundingBoxIn);
            if (this.field_143015_k < 0) {
                return true;
            }
            this.field_74887_e.func_78886_a(0, this.field_143015_k - this.field_74887_e.field_78894_e + 4 - 1, 0);
        }
        final IBlockState iblockstate = this.func_175847_a(Blocks.field_150364_r.func_176223_P());
        this.func_175804_a(worldIn, structureBoundingBoxIn, 0, 1, 0, 12, 4, 8, Blocks.field_150350_a.func_176223_P(), Blocks.field_150350_a.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 1, 0, 1, 2, 0, 7, Blocks.field_150458_ak.func_176223_P(), Blocks.field_150458_ak.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 4, 0, 1, 5, 0, 7, Blocks.field_150458_ak.func_176223_P(), Blocks.field_150458_ak.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 7, 0, 1, 8, 0, 7, Blocks.field_150458_ak.func_176223_P(), Blocks.field_150458_ak.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 10, 0, 1, 11, 0, 7, Blocks.field_150458_ak.func_176223_P(), Blocks.field_150458_ak.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 0, 0, 0, 0, 0, 8, iblockstate, iblockstate, false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 6, 0, 0, 6, 0, 8, iblockstate, iblockstate, false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 12, 0, 0, 12, 0, 8, iblockstate, iblockstate, false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 1, 0, 0, 11, 0, 0, iblockstate, iblockstate, false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 1, 0, 8, 11, 0, 8, iblockstate, iblockstate, false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 3, 0, 1, 3, 0, 7, Blocks.field_150355_j.func_176223_P(), Blocks.field_150355_j.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 9, 0, 1, 9, 0, 7, Blocks.field_150355_j.func_176223_P(), Blocks.field_150355_j.func_176223_P(), false);
        for (int i = 1; i <= 7; ++i) {
            final int j = ((BlockCrops)this.cropTypeA).func_185526_g();
            final int k = j / 3;
            this.func_175811_a(worldIn, this.cropTypeA.func_176203_a(MathHelper.func_76136_a(randomIn, k, j)), 1, 1, i, structureBoundingBoxIn);
            this.func_175811_a(worldIn, this.cropTypeA.func_176203_a(MathHelper.func_76136_a(randomIn, k, j)), 2, 1, i, structureBoundingBoxIn);
            final int l = ((BlockCrops)this.cropTypeB).func_185526_g();
            final int i2 = l / 3;
            this.func_175811_a(worldIn, this.cropTypeB.func_176203_a(MathHelper.func_76136_a(randomIn, i2, l)), 4, 1, i, structureBoundingBoxIn);
            this.func_175811_a(worldIn, this.cropTypeB.func_176203_a(MathHelper.func_76136_a(randomIn, i2, l)), 5, 1, i, structureBoundingBoxIn);
            final int j2 = ((BlockCrops)this.cropTypeC).func_185526_g();
            final int k2 = j2 / 3;
            this.func_175811_a(worldIn, this.cropTypeC.func_176203_a(MathHelper.func_76136_a(randomIn, k2, j2)), 7, 1, i, structureBoundingBoxIn);
            this.func_175811_a(worldIn, this.cropTypeC.func_176203_a(MathHelper.func_76136_a(randomIn, k2, j2)), 8, 1, i, structureBoundingBoxIn);
            final int l2 = ((BlockCrops)this.cropTypeD).func_185526_g();
            final int i3 = l2 / 3;
            this.func_175811_a(worldIn, this.cropTypeD.func_176203_a(MathHelper.func_76136_a(randomIn, i3, l2)), 10, 1, i, structureBoundingBoxIn);
            this.func_175811_a(worldIn, this.cropTypeD.func_176203_a(MathHelper.func_76136_a(randomIn, i3, l2)), 11, 1, i, structureBoundingBoxIn);
        }
        for (int j3 = 0; j3 < 9; ++j3) {
            for (int k3 = 0; k3 < 13; ++k3) {
                this.func_74871_b(worldIn, k3, 4, j3, structureBoundingBoxIn);
                this.func_175808_b(worldIn, Blocks.field_150346_d.func_176223_P(), k3, -1, j3, structureBoundingBoxIn);
            }
        }
        return true;
    }
    
    protected void func_175811_a(final World worldIn, final IBlockState blockstateIn, final int x, final int y, final int z, final StructureBoundingBox boundingboxIn) {
        super.func_175811_a(worldIn, blockstateIn, x, y, z, boundingboxIn);
        final Block block = blockstateIn.func_177230_c();
        if (block instanceof BlockHops && y < 2) {
            this.func_175811_a(worldIn, block.func_176203_a(8), x, y + 1, z, boundingboxIn);
        }
    }
}
