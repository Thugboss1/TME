// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.world;

import net.minecraft.util.math.MathHelper;
import net.minecraft.world.gen.structure.StructureComponent;
import java.util.ArrayList;
import blusunrize.immersiveengineering.common.util.IEVillagerHandler;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenCrate;
import net.minecraft.util.math.Vec3i;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.util.Rotation;
import net.minecraft.block.BlockDoor;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockStairs;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.gen.structure.StructureVillagePieces;

public class VillageEngineersHouse extends StructureVillagePieces.Village
{
    public static ResourceLocation woodenCrateLoot;
    static List<BlockPos> framesHung;
    private int groundLevel;
    
    public VillageEngineersHouse() {
        this.groundLevel = -1;
    }
    
    public VillageEngineersHouse(final StructureVillagePieces.Start villagePiece, final int par2, final Random par3Random, final StructureBoundingBox par4StructureBoundingBox, final EnumFacing facing) {
        super(villagePiece, par2);
        this.groundLevel = -1;
        this.func_186164_a(facing);
        this.field_74887_e = par4StructureBoundingBox;
    }
    
    public boolean func_74875_a(final World world, final Random rand, final StructureBoundingBox box) {
        if (this.groundLevel < 0) {
            this.groundLevel = this.func_74889_b(world, box);
            if (this.groundLevel < 0) {
                return true;
            }
            this.field_74887_e.func_78886_a(0, this.groundLevel - this.field_74887_e.field_78894_e + 10 - 1, 0);
        }
        this.func_175804_a(world, box, 0, 0, 0, 10, 9, 8, Blocks.field_150350_a.func_176223_P(), Blocks.field_150350_a.func_176223_P(), false);
        this.func_175804_a(world, box, 1, 0, 1, 9, 0, 8, Blocks.field_150347_e.func_176223_P(), Blocks.field_150347_e.func_176223_P(), false);
        this.func_175804_a(world, box, 6, 0, 1, 9, 0, 2, Blocks.field_150350_a.func_176223_P(), Blocks.field_150350_a.func_176223_P(), false);
        this.func_175811_a(world, Blocks.field_150446_ar.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.NORTH), 4, 0, 0, box);
        this.func_175804_a(world, box, 1, 1, 3, 1, 4, 3, IEContent.blockTreatedWood.func_176223_P(), IEContent.blockTreatedWood.func_176223_P(), false);
        this.func_175804_a(world, box, 1, 1, 8, 1, 6, 8, IEContent.blockTreatedWood.func_176223_P(), IEContent.blockTreatedWood.func_176223_P(), false);
        this.func_175804_a(world, box, 9, 1, 3, 9, 6, 3, IEContent.blockTreatedWood.func_176223_P(), IEContent.blockTreatedWood.func_176223_P(), false);
        this.func_175804_a(world, box, 9, 1, 8, 9, 6, 8, IEContent.blockTreatedWood.func_176223_P(), IEContent.blockTreatedWood.func_176223_P(), false);
        this.func_175804_a(world, box, 1, 4, 3, 9, 4, 8, IEContent.blockTreatedWood.func_176223_P(), IEContent.blockTreatedWood.func_176223_P(), false);
        this.func_175804_a(world, box, 6, 5, 3, 6, 7, 3, IEContent.blockTreatedWood.func_176223_P(), IEContent.blockTreatedWood.func_176223_P(), false);
        this.func_175804_a(world, box, 1, 5, 5, 1, 6, 5, IEContent.blockTreatedWood.func_176223_P(), IEContent.blockTreatedWood.func_176223_P(), false);
        this.func_175804_a(world, box, 2, 4, 5, 8, 4, 7, Blocks.field_150350_a.func_176223_P(), Blocks.field_150350_a.func_176223_P(), false);
        this.func_175804_a(world, box, 2, 0, 3, 5, 0, 4, Blocks.field_150325_L.func_176203_a(13), Blocks.field_150325_L.func_176203_a(13), false);
        this.func_175804_a(world, box, 2, 0, 4, 8, 0, 7, Blocks.field_150325_L.func_176203_a(13), Blocks.field_150325_L.func_176203_a(13), false);
        this.func_175804_a(world, box, 6, 4, 4, 8, 4, 4, Blocks.field_150325_L.func_176203_a(13), Blocks.field_150325_L.func_176203_a(13), false);
        this.func_175804_a(world, box, 2, 4, 5, 7, 4, 5, Blocks.field_150325_L.func_176203_a(13), Blocks.field_150325_L.func_176203_a(13), false);
        this.func_175804_a(world, box, 2, 4, 6, 6, 4, 6, Blocks.field_150325_L.func_176203_a(13), Blocks.field_150325_L.func_176203_a(13), false);
        this.func_175804_a(world, box, 2, 4, 7, 4, 4, 7, Blocks.field_150325_L.func_176203_a(13), Blocks.field_150325_L.func_176203_a(13), false);
        this.func_175804_a(world, box, 2, 1, 3, 8, 3, 3, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(world, box, 7, 5, 3, 8, 6, 3, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175811_a(world, Blocks.field_150344_f.func_176223_P(), 7, 7, 3, box);
        this.func_175804_a(world, box, 6, 5, 4, 6, 7, 4, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(world, box, 2, 5, 5, 5, 6, 5, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(world, box, 3, 7, 5, 5, 7, 5, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175811_a(world, Blocks.field_150344_f.func_176223_P(), 5, 8, 5, box);
        this.func_175804_a(world, box, 2, 1, 8, 8, 3, 8, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(world, box, 2, 5, 8, 8, 6, 8, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(world, box, 3, 7, 8, 7, 7, 8, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175811_a(world, Blocks.field_150344_f.func_176223_P(), 5, 8, 8, box);
        this.func_175804_a(world, box, 1, 1, 4, 1, 3, 7, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(world, box, 1, 5, 6, 1, 5, 7, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(world, box, 9, 1, 4, 9, 3, 7, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175804_a(world, box, 9, 5, 4, 9, 6, 7, Blocks.field_150344_f.func_176223_P(), Blocks.field_150344_f.func_176223_P(), false);
        this.func_175811_a(world, Blocks.field_150410_aZ.func_176223_P(), 2, 2, 3, box);
        this.func_175811_a(world, Blocks.field_150410_aZ.func_176223_P(), 6, 2, 3, box);
        this.func_175811_a(world, Blocks.field_150410_aZ.func_176223_P(), 8, 2, 3, box);
        this.func_175804_a(world, box, 7, 6, 3, 8, 6, 3, Blocks.field_150410_aZ.func_176223_P(), Blocks.field_150410_aZ.func_176223_P(), false);
        this.func_175804_a(world, box, 3, 2, 8, 5, 2, 8, Blocks.field_150410_aZ.func_176223_P(), Blocks.field_150410_aZ.func_176223_P(), false);
        this.func_175804_a(world, box, 3, 6, 8, 4, 6, 8, Blocks.field_150410_aZ.func_176223_P(), Blocks.field_150410_aZ.func_176223_P(), false);
        this.func_175804_a(world, box, 6, 6, 8, 7, 6, 8, Blocks.field_150410_aZ.func_176223_P(), Blocks.field_150410_aZ.func_176223_P(), false);
        this.func_175804_a(world, box, 1, 2, 5, 1, 2, 6, Blocks.field_150410_aZ.func_176223_P(), Blocks.field_150410_aZ.func_176223_P(), false);
        this.func_175804_a(world, box, 1, 6, 6, 1, 6, 7, Blocks.field_150410_aZ.func_176223_P(), Blocks.field_150410_aZ.func_176223_P(), false);
        this.func_175804_a(world, box, 9, 2, 5, 9, 2, 6, Blocks.field_150410_aZ.func_176223_P(), Blocks.field_150410_aZ.func_176223_P(), false);
        this.func_175804_a(world, box, 9, 6, 5, 9, 6, 6, Blocks.field_150410_aZ.func_176223_P(), Blocks.field_150410_aZ.func_176223_P(), false);
        this.func_175804_a(world, box, 1, 1, 1, 1, 1, 2, IEContent.blockWoodenDecoration.func_176203_a(0), IEContent.blockWoodenDecoration.func_176203_a(0), false);
        this.func_175804_a(world, box, 2, 1, 1, 3, 1, 1, IEContent.blockWoodenDecoration.func_176203_a(0), IEContent.blockWoodenDecoration.func_176203_a(0), false);
        this.func_175804_a(world, box, 5, 1, 1, 5, 1, 2, IEContent.blockWoodenDecoration.func_176203_a(0), IEContent.blockWoodenDecoration.func_176203_a(0), false);
        this.func_175804_a(world, box, 1, 5, 3, 1, 5, 4, IEContent.blockWoodenDecoration.func_176203_a(0), IEContent.blockWoodenDecoration.func_176203_a(0), false);
        this.func_175804_a(world, box, 2, 5, 3, 5, 5, 3, IEContent.blockWoodenDecoration.func_176203_a(0), IEContent.blockWoodenDecoration.func_176203_a(0), false);
        this.func_175804_a(world, box, 7, 1, 6, 7, 5, 6, IEContent.blockWoodenDecoration.func_176203_a(0), IEContent.blockWoodenDecoration.func_176203_a(0), false);
        this.func_189915_a(world, box, rand, 4, 1, 3, EnumFacing.NORTH, Blocks.field_180413_ao);
        if (this.func_186165_e() == EnumFacing.SOUTH || this.func_186165_e() == EnumFacing.WEST) {
            this.placeDoor(world, box, rand, 3, 5, 5, EnumFacing.NORTH, BlockDoor.EnumHingePosition.LEFT);
            this.placeDoor(world, box, rand, 4, 5, 5, EnumFacing.NORTH, BlockDoor.EnumHingePosition.RIGHT);
        }
        else {
            this.placeDoor(world, box, rand, 3, 5, 5, EnumFacing.NORTH, BlockDoor.EnumHingePosition.LEFT);
            this.placeDoor(world, box, rand, 4, 5, 5, EnumFacing.NORTH, BlockDoor.EnumHingePosition.RIGHT);
        }
        this.placeLantern(world, box, 5, 3, 6, 0);
        this.placeLantern(world, box, 5, 7, 6, 0);
        IBlockState stairs = Blocks.field_150476_ad.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.NORTH);
        this.func_175811_a(world, stairs, 8, 1, 6, box);
        stairs = stairs.func_185907_a(Rotation.COUNTERCLOCKWISE_90);
        this.func_175811_a(world, Blocks.field_150344_f.func_176223_P(), 8, 1, 7, box);
        this.func_175811_a(world, stairs, 7, 2, 7, box);
        this.func_175811_a(world, stairs, 6, 3, 7, box);
        this.func_175811_a(world, stairs, 5, 4, 7, box);
        final IBlockState brickSlab = Blocks.field_150333_U.func_176223_P().func_177226_a((IProperty)BlockStoneSlab.field_176556_M, (Comparable)BlockStoneSlab.EnumType.BRICK);
        final IBlockState brickSlabInverted = brickSlab.func_177226_a((IProperty)BlockSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.TOP);
        this.func_175804_a(world, box, 0, 6, 4, 0, 6, 8, brickSlabInverted, brickSlabInverted, false);
        this.func_175804_a(world, box, 1, 7, 4, 1, 7, 8, brickSlab, brickSlab, false);
        this.func_175804_a(world, box, 3, 8, 4, 3, 8, 8, brickSlab, brickSlab, false);
        this.func_175804_a(world, box, 5, 9, 2, 5, 9, 8, brickSlab, brickSlab, false);
        this.func_175804_a(world, box, 7, 8, 2, 7, 8, 8, brickSlab, brickSlab, false);
        this.func_175804_a(world, box, 9, 7, 2, 9, 7, 8, brickSlab, brickSlab, false);
        this.func_175804_a(world, box, 10, 6, 2, 10, 6, 8, brickSlabInverted, brickSlabInverted, false);
        IBlockState brickStairs = Blocks.field_150389_bf.func_176223_P().func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.EAST);
        this.func_175804_a(world, box, 2, 7, 4, 2, 7, 8, brickStairs, brickStairs, false);
        this.func_175804_a(world, box, 4, 8, 4, 4, 8, 8, brickStairs, brickStairs, false);
        brickStairs = brickStairs.func_185907_a(Rotation.CLOCKWISE_180);
        this.func_175804_a(world, box, 6, 8, 2, 6, 8, 8, brickStairs, brickStairs, false);
        this.func_175804_a(world, box, 8, 7, 2, 8, 7, 8, brickStairs, brickStairs, false);
        this.func_175804_a(world, box, 2, 7, 5, 2, 8, 5, Blocks.field_150336_V.func_176223_P(), Blocks.field_150336_V.func_176223_P(), false);
        this.func_175804_a(world, box, 7, 8, 4, 7, 9, 4, Blocks.field_150336_V.func_176223_P(), Blocks.field_150336_V.func_176223_P(), false);
        try {
            this.placeCrate(world, box, rand, 6, 0, 1);
            this.placeCrate(world, box, rand, 8, 0, 2);
            this.placeCrate(world, box, rand, 5, 1, 7);
            this.placeItemframe(rand, world, 4, 3, 2, this.func_186165_e().func_176734_d(), new ItemStack((Item)IEContent.itemTool, 1, 0));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        for (int zz = 0; zz <= 9; ++zz) {
            for (int xx = 0; xx <= 10; ++xx) {
                this.func_74871_b(world, xx, 10, zz, box);
                this.func_175808_b(world, Blocks.field_150347_e.func_176223_P(), xx, -1, zz, box);
            }
        }
        if (Config.IEConfig.enableVillagers) {
            this.func_74893_a(world, box, 4, 1, 2, 1);
        }
        return true;
    }
    
    protected boolean placeCrate(final World world, final StructureBoundingBox box, final Random rand, final int x, final int y, final int z) {
        final int i1 = this.func_74865_a(x, z);
        final int j1 = this.func_74862_a(y);
        final int k1 = this.func_74873_b(x, z);
        final BlockPos pos = new BlockPos(i1, j1, k1);
        if (box.func_175898_b((Vec3i)pos) && world.func_180495_p(pos) != IEContent.blockWoodenDevice0.func_176203_a(0)) {
            world.func_180501_a(pos, IEContent.blockWoodenDevice0.func_176203_a(0), 2);
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileEntityWoodenCrate) {
                ((TileEntityWoodenCrate)tile).lootTable = VillageEngineersHouse.woodenCrateLoot;
            }
            return true;
        }
        return false;
    }
    
    protected void placeDoor(final World worldIn, final StructureBoundingBox boundingBoxIn, final Random rand, final int x, final int y, final int z, final EnumFacing facing, final BlockDoor.EnumHingePosition hinge) {
        this.func_175811_a(worldIn, Blocks.field_180413_ao.func_176223_P().func_177226_a((IProperty)BlockDoor.field_176520_a, (Comparable)facing).func_177226_a((IProperty)BlockDoor.field_176521_M, (Comparable)hinge), x, y, z, boundingBoxIn);
        this.func_175811_a(worldIn, Blocks.field_180413_ao.func_176223_P().func_177226_a((IProperty)BlockDoor.field_176520_a, (Comparable)facing).func_177226_a((IProperty)BlockDoor.field_176523_O, (Comparable)BlockDoor.EnumDoorHalf.UPPER).func_177226_a((IProperty)BlockDoor.field_176521_M, (Comparable)hinge), x, y + 1, z, boundingBoxIn);
    }
    
    protected boolean placeLantern(final World world, final StructureBoundingBox box, final int x, final int y, final int z, final int facing) {
        final int i1 = this.func_74865_a(x, z);
        final int j1 = this.func_74862_a(y);
        final int k1 = this.func_74873_b(x, z);
        final BlockPos pos = new BlockPos(i1, j1, k1);
        return box.func_175898_b((Vec3i)pos);
    }
    
    public void placeItemframe(final Random random, final World world, final int x, final int y, final int z, final EnumFacing side, final ItemStack stack) {
        final int i1 = this.func_74865_a(x, z);
        final int j1 = this.func_74862_a(y);
        final int k1 = this.func_74873_b(x, z);
        final EntityItemFrame e = new EntityItemFrame(world, new BlockPos(i1, j1, k1), side);
        e.func_82334_a(stack);
        if (e.func_70518_d() && world.func_72872_a((Class)EntityHanging.class, new AxisAlignedBB(i1 - 0.125, (double)j1, k1 - 0.125, i1 + 1.125, (double)(j1 + 1), k1 + 1.125)).isEmpty() && !world.field_72995_K) {
            world.func_72838_d((Entity)e);
        }
    }
    
    protected VillagerRegistry.VillagerProfession chooseForgeProfession(final int count, final VillagerRegistry.VillagerProfession prof) {
        return IEVillagerHandler.PROF_ENGINEER;
    }
    
    static /* synthetic */ boolean access$000(final StructureBoundingBox x0) {
        return func_74895_a(x0);
    }
    
    static {
        VillageEngineersHouse.woodenCrateLoot = new ResourceLocation("immersiveengineering", "chests/engineers_house");
        VillageEngineersHouse.framesHung = new ArrayList<BlockPos>();
    }
    
    public static class VillageManager implements VillagerRegistry.IVillageCreationHandler
    {
        public StructureVillagePieces.Village buildComponent(final StructureVillagePieces.PieceWeight villagePiece, final StructureVillagePieces.Start startPiece, final List<StructureComponent> pieces, final Random random, final int p1, final int p2, final int p3, final EnumFacing facing, final int p5) {
            final StructureBoundingBox box = StructureBoundingBox.func_175897_a(p1, p2, p3, 0, 0, 0, 11, 10, 9, facing);
            return (!VillageEngineersHouse.access$000(box) || StructureComponent.func_74883_a((List)pieces, box) != null) ? null : new VillageEngineersHouse(startPiece, p5, random, box, facing);
        }
        
        public StructureVillagePieces.PieceWeight getVillagePieceWeight(final Random random, final int i) {
            return new StructureVillagePieces.PieceWeight((Class)VillageEngineersHouse.class, 15, MathHelper.func_76136_a(random, 0 + i, 1 + i));
        }
        
        public Class<?> getComponentClass() {
            return VillageEngineersHouse.class;
        }
    }
}
