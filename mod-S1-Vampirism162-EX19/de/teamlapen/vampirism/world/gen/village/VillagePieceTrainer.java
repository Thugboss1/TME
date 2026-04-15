// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.gen.village;

import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.structure.StructureComponent;
import java.util.List;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import de.teamlapen.vampirism.entity.hunter.EntityHunterTrainer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockFenceGate;
import de.teamlapen.vampirism.blocks.BlockGarlic;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import de.teamlapen.vampirism.world.loot.LootHandler;
import de.teamlapen.vampirism.blocks.BlockMedChair;
import de.teamlapen.vampirism.blocks.BlockHunterTable;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockPlanks;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureVillagePieces;

public class VillagePieceTrainer extends StructureVillagePieces.Village
{
    public VillagePieceTrainer() {
    }
    
    public VillagePieceTrainer(final StructureVillagePieces.Start start, final int type, final StructureBoundingBox boundingBox, final EnumFacing facing) {
        super(start, type);
        this.func_186164_a(facing);
        this.field_74887_e = boundingBox;
    }
    
    public boolean func_74875_a(final World worldIn, final Random randomIn, final StructureBoundingBox structureBoundingBoxIn) {
        if (this.field_143015_k < 0) {
            this.field_143015_k = this.func_74889_b(worldIn, structureBoundingBoxIn);
            if (this.field_143015_k < 0) {
                return true;
            }
            this.field_74887_e.func_78886_a(0, this.field_143015_k - this.field_74887_e.field_78894_e + 7 - 1, 0);
        }
        final IBlockState sprucePlanks = Blocks.field_150344_f.func_176223_P().func_177226_a((IProperty)BlockPlanks.field_176383_a, (Comparable)BlockPlanks.EnumType.SPRUCE);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 1, 1, 1, 7, 4, 4, Blocks.field_150350_a.func_176223_P(), Blocks.field_150350_a.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 2, 1, 6, 8, 4, 10, Blocks.field_150350_a.func_176223_P(), Blocks.field_150350_a.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 2, 0, 5, 8, 0, 10, sprucePlanks, sprucePlanks, false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 1, 0, 1, 7, 0, 4, sprucePlanks, sprucePlanks, false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 0, 0, 0, 0, 3, 5, Blocks.field_150347_e.func_176223_P(), Blocks.field_150347_e.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 8, 0, 0, 8, 3, 10, Blocks.field_150347_e.func_176223_P(), Blocks.field_150347_e.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 1, 0, 0, 7, 2, 0, Blocks.field_150347_e.func_176223_P(), Blocks.field_150347_e.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 1, 0, 5, 2, 1, 5, Blocks.field_150347_e.func_176223_P(), Blocks.field_150347_e.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 2, 0, 6, 2, 3, 10, Blocks.field_150347_e.func_176223_P(), Blocks.field_150347_e.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 3, 0, 10, 7, 3, 10, Blocks.field_150347_e.func_176223_P(), Blocks.field_150347_e.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 1, 2, 0, 7, 3, 0, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 1, 2, 5, 2, 3, 5, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 0, 4, 1, 8, 4, 1, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 0, 4, 4, 3, 4, 4, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 0, 5, 2, 8, 5, 3, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175811_a(worldIn, Blocks.field_150344_f.func_176223_P(), 0, 4, 2, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150344_f.func_176223_P(), 0, 4, 3, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150344_f.func_176223_P(), 8, 4, 2, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150344_f.func_176223_P(), 8, 4, 3, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150344_f.func_176223_P(), 8, 4, 4, structureBoundingBoxIn);
        final IBlockState rotatedStairs = Blocks.field_150476_ad.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.NORTH);
        final IBlockState rotatedStairs2 = Blocks.field_150476_ad.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.SOUTH);
        final IBlockState rotatedStairs3 = Blocks.field_150476_ad.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.WEST);
        final IBlockState rotatedStairs4 = Blocks.field_150476_ad.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.EAST);
        for (int k = -1; k <= 2; ++k) {
            for (int l = 0; l <= 8; ++l) {
                this.func_175811_a(worldIn, rotatedStairs, l, 4 + k, k, structureBoundingBoxIn);
                if ((k > -1 || l <= 1) && (k > 0 || l <= 3) && (k > 1 || l <= 4 || l >= 6)) {
                    this.func_175811_a(worldIn, rotatedStairs2, l, 4 + k, 5 - k, structureBoundingBoxIn);
                }
            }
        }
        this.func_175804_a(worldIn, structureBoundingBoxIn, 3, 4, 5, 3, 4, 10, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 7, 4, 2, 7, 4, 10, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 4, 5, 4, 4, 5, 10, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 6, 5, 4, 6, 5, 10, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 5, 6, 3, 5, 6, 10, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        for (int l2 = 4; l2 >= 1; --l2) {
            this.func_175811_a(worldIn, Blocks.field_150344_f.func_176223_P(), l2, 2 + l2, 7 - l2, structureBoundingBoxIn);
            for (int i1 = 8 - l2; i1 <= 10; ++i1) {
                this.func_175811_a(worldIn, rotatedStairs4, l2, 2 + l2, i1, structureBoundingBoxIn);
            }
        }
        this.func_175811_a(worldIn, Blocks.field_150344_f.func_176223_P(), 6, 6, 3, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150344_f.func_176223_P(), 7, 5, 4, structureBoundingBoxIn);
        this.func_175811_a(worldIn, rotatedStairs3, 6, 6, 4, structureBoundingBoxIn);
        for (int j2 = 6; j2 <= 8; ++j2) {
            for (int j3 = 5; j3 <= 10; ++j3) {
                this.func_175811_a(worldIn, rotatedStairs3, j2, 12 - j2, j3, structureBoundingBoxIn);
            }
        }
        final IBlockState spruceLog = Blocks.field_150364_r.func_176223_P().func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)BlockPlanks.EnumType.SPRUCE);
        this.func_175811_a(worldIn, spruceLog, 0, 2, 1, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 0, 2, 4, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150410_aZ.func_176223_P(), 0, 2, 2, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150410_aZ.func_176223_P(), 0, 2, 3, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 4, 2, 0, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150410_aZ.func_176223_P(), 5, 2, 0, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 6, 2, 0, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 8, 2, 1, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150410_aZ.func_176223_P(), 8, 2, 3, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 8, 2, 4, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150344_f.func_176223_P(), 8, 2, 5, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 8, 2, 6, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150410_aZ.func_176223_P(), 8, 2, 7, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150410_aZ.func_176223_P(), 8, 2, 8, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 8, 2, 9, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 2, 2, 6, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150410_aZ.func_176223_P(), 2, 2, 7, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150410_aZ.func_176223_P(), 2, 2, 8, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 2, 2, 9, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 4, 4, 10, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150410_aZ.func_176223_P(), 5, 4, 10, structureBoundingBoxIn);
        this.func_175811_a(worldIn, spruceLog, 6, 4, 10, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150344_f.func_176223_P(), 5, 5, 10, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150350_a.func_176223_P(), 2, 1, 0, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150350_a.func_176223_P(), 2, 2, 0, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150478_aa.func_176223_P().func_177226_a((IProperty)BlockTorch.field_176596_a, (Comparable)EnumFacing.NORTH), 2, 3, 1, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_180413_ao.func_176223_P().func_177226_a((IProperty)BlockDoor.field_176520_a, (Comparable)EnumFacing.NORTH), 2, 1, 0, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_180413_ao.func_176223_P().func_177226_a((IProperty)BlockDoor.field_176520_a, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)BlockDoor.field_176523_O, (Comparable)BlockDoor.EnumDoorHalf.UPPER), 2, 2, 0, structureBoundingBoxIn);
        this.func_175804_a(worldIn, structureBoundingBoxIn, 1, 0, -1, 3, 2, -1, Blocks.field_150350_a.func_176223_P(), Blocks.field_150350_a.func_176223_P(), false);
        this.func_175811_a(worldIn, ModBlocks.hunter_table.func_176223_P().func_177226_a((IProperty)BlockHunterTable.FACING, (Comparable)EnumFacing.NORTH), 5, 1, 7, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150342_X.func_176223_P(), 7, 1, 9, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150342_X.func_176223_P(), 7, 2, 9, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150342_X.func_176223_P(), 3, 1, 9, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150342_X.func_176223_P(), 3, 2, 9, structureBoundingBoxIn);
        final EnumFacing medChairFacing = EnumFacing.WEST;
        this.func_175811_a(worldIn, ModBlocks.med_chair.func_176223_P().func_177226_a((IProperty)BlockMedChair.PART, (Comparable)BlockMedChair.EnumPart.TOP).func_177226_a((IProperty)BlockMedChair.FACING, (Comparable)medChairFacing), 7, 1, 3, structureBoundingBoxIn);
        this.func_175811_a(worldIn, ModBlocks.med_chair.func_176223_P().func_177226_a((IProperty)BlockMedChair.PART, (Comparable)BlockMedChair.EnumPart.BOTTOM).func_177226_a((IProperty)BlockMedChair.FACING, (Comparable)medChairFacing), 6, 1, 3, structureBoundingBoxIn);
        this.func_186167_a(worldIn, structureBoundingBoxIn, randomIn, 7, 1, 2, LootHandler.STRUCTURE_VILLAGE_TRAINER);
        this.func_175811_a(worldIn, Blocks.field_150478_aa.func_176223_P().func_177226_a((IProperty)BlockTorch.field_176596_a, (Comparable)EnumFacing.SOUTH), 6, 2, 9, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150478_aa.func_176223_P().func_177226_a((IProperty)BlockTorch.field_176596_a, (Comparable)EnumFacing.SOUTH), 4, 2, 9, structureBoundingBoxIn);
        final BlockPos itemFramePos = new BlockPos(this.func_74865_a(1, -1), this.func_74862_a(2), this.func_74873_b(1, -1));
        if (structureBoundingBoxIn.func_175898_b((Vec3i)itemFramePos)) {
            final EntityItemFrame itemFrame = new EntityItemFrame(worldIn, itemFramePos, this.func_186165_e().func_176734_d());
            itemFrame.func_82334_a(new ItemStack((Item)ModItems.vampire_fang));
            worldIn.func_72838_d((Entity)itemFrame);
        }
        final int garlic_age_count = BlockGarlic.field_176488_a.func_177700_c().size();
        this.func_175811_a(worldIn, Blocks.field_150355_j.func_176223_P(), 1, -1, 6, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150458_ak.func_176223_P(), 1, -1, 7, structureBoundingBoxIn);
        this.func_175811_a(worldIn, ModBlocks.garlic.func_176223_P().func_177226_a((IProperty)BlockGarlic.field_176488_a, (Comparable)randomIn.nextInt(garlic_age_count)), 1, 0, 7, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150458_ak.func_176223_P(), 1, -1, 8, structureBoundingBoxIn);
        this.func_175811_a(worldIn, ModBlocks.garlic.func_176223_P().func_177226_a((IProperty)BlockGarlic.field_176488_a, (Comparable)randomIn.nextInt(garlic_age_count)), 1, 0, 8, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_150458_ak.func_176223_P(), 1, -1, 9, structureBoundingBoxIn);
        this.func_175811_a(worldIn, ModBlocks.garlic.func_176223_P().func_177226_a((IProperty)BlockGarlic.field_176488_a, (Comparable)randomIn.nextInt(garlic_age_count)), 1, 0, 9, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_180407_aO.func_176223_P(), 0, 0, 6, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_180407_aO.func_176223_P(), 0, 0, 7, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_180407_aO.func_176223_P(), 0, 0, 8, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_180407_aO.func_176223_P(), 0, 0, 10, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_180407_aO.func_176223_P(), 1, 0, 10, structureBoundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_180390_bo.func_176223_P().func_177226_a((IProperty)BlockFenceGate.field_185512_D, (Comparable)EnumFacing.WEST), 0, 0, 9, structureBoundingBoxIn);
        for (int x = 0; x < 2; ++x) {
            for (int z = 6; z < 11; ++z) {
                this.func_74871_b(worldIn, x, 7, z, structureBoundingBoxIn);
                this.func_175808_b(worldIn, Blocks.field_150347_e.func_176223_P(), x, -2, z, structureBoundingBoxIn);
            }
        }
        if (this.func_175807_a(worldIn, 2, 0, -1, structureBoundingBoxIn).func_185904_a() == Material.field_151579_a && this.func_175807_a(worldIn, 2, -1, -1, structureBoundingBoxIn).func_185904_a() != Material.field_151579_a) {
            this.func_175811_a(worldIn, Blocks.field_150446_ar.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.NORTH), 2, 0, -1, structureBoundingBoxIn);
        }
        for (int k2 = 0; k2 < 5; ++k2) {
            for (int i2 = 0; i2 < 9; ++i2) {
                this.func_74871_b(worldIn, i2, 7, k2, structureBoundingBoxIn);
                this.func_175808_b(worldIn, Blocks.field_150347_e.func_176223_P(), i2, -1, k2, structureBoundingBoxIn);
            }
        }
        for (int l3 = 5; l3 < 11; ++l3) {
            for (int j4 = 2; j4 < 9; ++j4) {
                this.func_74871_b(worldIn, j4, 7, l3, structureBoundingBoxIn);
                this.func_175808_b(worldIn, Blocks.field_150347_e.func_176223_P(), j4, -1, l3, structureBoundingBoxIn);
            }
        }
        this.spawnHunterTrainer(worldIn, structureBoundingBoxIn, 5, 1, 6);
        return true;
    }
    
    private void spawnHunterTrainer(final World worldIn, final StructureBoundingBox structureBoundingBoxIn, final int x, final int y, final int z) {
        final int j = this.func_74865_a(x, z);
        final int k = this.func_74862_a(y);
        final int l = this.func_74873_b(x, z);
        if (!structureBoundingBoxIn.func_175898_b((Vec3i)new BlockPos(j, k, l))) {
            return;
        }
        final AxisAlignedBB box = new AxisAlignedBB((double)structureBoundingBoxIn.field_78897_a, (double)structureBoundingBoxIn.field_78895_b, (double)structureBoundingBoxIn.field_78896_c, (double)structureBoundingBoxIn.field_78893_d, (double)structureBoundingBoxIn.field_78894_e, (double)structureBoundingBoxIn.field_78892_f);
        final EntityHunterTrainer hunterTrainer = new EntityHunterTrainer(worldIn);
        hunterTrainer.setHome(box.func_72314_b(-1.0, 0.0, -1.0));
        hunterTrainer.func_70012_b(j + 0.5, (double)k, l + 0.5, 0.0f, 0.0f);
        worldIn.func_72838_d((Entity)hunterTrainer);
    }
    
    static /* synthetic */ boolean access$000(final StructureBoundingBox x0) {
        return func_74895_a(x0);
    }
    
    public static class CreationHandler implements VillagerRegistry.IVillageCreationHandler
    {
        public StructureVillagePieces.Village buildComponent(final StructureVillagePieces.PieceWeight villagePiece, final StructureVillagePieces.Start startPiece, final List<StructureComponent> pieces, final Random random, final int p1, final int p2, final int p3, final EnumFacing facing, final int p5) {
            final StructureBoundingBox structureboundingbox = StructureBoundingBox.func_175897_a(p1, p2, p3, 0, 0, 0, 9, 7, 12, facing);
            return (VillagePieceTrainer.access$000(structureboundingbox) && StructureComponent.func_74883_a((List)pieces, structureboundingbox) == null) ? new VillagePieceTrainer(startPiece, p5, structureboundingbox, facing) : null;
        }
        
        public Class<?> getComponentClass() {
            return VillagePieceTrainer.class;
        }
        
        public StructureVillagePieces.PieceWeight getVillagePieceWeight(final Random random, final int terrainType) {
            return new StructureVillagePieces.PieceWeight((Class)VillagePieceTrainer.class, 15, MathHelper.func_76136_a(random, 0, 1 + terrainType));
        }
    }
}
