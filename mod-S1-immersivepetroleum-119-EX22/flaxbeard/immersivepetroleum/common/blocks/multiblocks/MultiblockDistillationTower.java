// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import blusunrize.immersiveengineering.common.blocks.BlockIEScaffoldSlab;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice1;
import flaxbeard.immersivepetroleum.common.blocks.metal.BlockTypes_IPMetalMultiblock;
import flaxbeard.immersivepetroleum.common.IPContent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import net.minecraft.tileentity.TileEntity;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityDistillationTower;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import flaxbeard.immersivepetroleum.ImmersivePetroleum;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockDistillationTower implements MultiblockHandler.IMultiblock
{
    public static MultiblockDistillationTower instance;
    static ItemStack[][][] structure;
    public Object te;
    static final IngredientStack[] materials;
    
    public MultiblockDistillationTower() {
        this.te = null;
    }
    
    public ItemStack[][][] getStructureManual() {
        return MultiblockDistillationTower.structure;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        if (stack.func_77973_b() == Item.func_150898_a((Block)IEContent.blockMetalDecorationSlabs1)) {
            ImmersivePetroleum.proxy.drawUpperHalfSlab(stack);
            return true;
        }
        if (iterator == 25) {
            ImmersiveEngineering.proxy.drawSpecificFluidPipe("100100");
            return true;
        }
        if (iterator == 8) {
            ImmersiveEngineering.proxy.drawSpecificFluidPipe("010001");
            return true;
        }
        if (iterator == 134) {
            ImmersiveEngineering.proxy.drawSpecificFluidPipe("100010");
            return true;
        }
        if (iterator == 21 || iterator == 29 || iterator == 114 || iterator == 124 || iterator == 129 || (iterator < 100 && iterator > 29 && (iterator - 29) % 34 == 0) || (iterator < 110 && iterator > 29 && (iterator - 29 - 6) % 34 == 0) || (iterator < 100 && iterator > 29 && (iterator - 29 + 6) % 34 == 0) || (iterator < 100 && iterator > 29 && (iterator - 29 - 17) % 34 == 0)) {
            GlStateManager.func_179094_E();
            ImmersiveEngineering.proxy.drawSpecificFluidPipe("110000");
            GlStateManager.func_179121_F();
            return true;
        }
        return false;
    }
    
    public IBlockState getBlockstateFromStack(final int index, final ItemStack stack) {
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemBlock) {
            return ((ItemBlock)stack.func_77973_b()).func_179223_d().func_176203_a(stack.func_77952_i());
        }
        return null;
    }
    
    public float getManualScale() {
        return 9.0f;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void renderFormedStructure() {
        if (this.te == null) {
            this.te = new TileEntityDistillationTower.TileEntityDistillationTowerParent();
        }
        ImmersivePetroleum.proxy.renderTile((TileEntity)this.te);
    }
    
    public String getUniqueName() {
        return "IP:DistillationTower";
    }
    
    public boolean isBlockTrigger(final IBlockState state) {
        return state.func_177230_c() == IEContent.blockMetalDecoration0 && state.func_177230_c().func_176201_c(state) == BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta();
    }
    
    public boolean createStructure(final World world, final BlockPos pos, EnumFacing side, final EntityPlayer player) {
        if (side == EnumFacing.UP || side == EnumFacing.DOWN) {
            side = EnumFacing.func_176733_a((double)player.field_70177_z);
        }
        boolean mirror = false;
        boolean b = this.structureCheck(world, pos, side, mirror);
        if (!b) {
            mirror = true;
            b = this.structureCheck(world, pos, side, mirror);
        }
        if (!b) {
            return false;
        }
        for (int h = -1; h <= 14; ++h) {
            for (int l = -3; l <= 0; ++l) {
                for (int w = 0; w <= 3; ++w) {
                    final int ww = mirror ? (-w) : w;
                    final BlockPos pos2 = pos.func_177967_a(side, l).func_177967_a(side.func_176746_e(), ww).func_177982_a(0, h, 0);
                    if (h >= 0 && (h + 1) % 4 != 0 && (w == 0 || w == 3 || l == -3 || l == 0) && (w != 3 || l != -2 || h >= 11) && (h > 0 || ((l != -3 || w != 0) && (l != -3 || w != 1) && (l != 0 || w != 0))) && (h != 1 || l != -3 || w != 1)) {
                        if (l != -1) {
                            continue;
                        }
                        if (w != 0) {
                            continue;
                        }
                    }
                    if (l == 0 && w == 0 && h == 0) {
                        world.func_175656_a(pos2, IPContent.blockMetalMultiblock.func_176203_a(BlockTypes_IPMetalMultiblock.DISTILLATION_TOWER_PARENT.getMeta()));
                    }
                    else {
                        world.func_175656_a(pos2, IPContent.blockMetalMultiblock.func_176203_a(BlockTypes_IPMetalMultiblock.DISTILLATION_TOWER.getMeta()));
                    }
                    final TileEntity curr = world.func_175625_s(pos2);
                    if (curr instanceof TileEntityDistillationTower) {
                        final TileEntityDistillationTower tile = (TileEntityDistillationTower)curr;
                        tile.facing = side;
                        tile.formed = true;
                        tile.field_174879_c = (h + 1) * 16 + (l + 3) * 4 + w;
                        tile.offset = new int[] { (side == EnumFacing.WEST) ? (-l) : ((side == EnumFacing.EAST) ? l : ((side == EnumFacing.NORTH) ? ww : (-ww))), h, (side == EnumFacing.NORTH) ? (-l) : ((side == EnumFacing.SOUTH) ? l : ((side == EnumFacing.EAST) ? ww : (-ww))) };
                        tile.mirrored = mirror;
                        tile.func_70296_d();
                        world.func_175641_c(pos2, (Block)IPContent.blockMetalMultiblock, 255, 0);
                    }
                }
            }
        }
        return false;
    }
    
    boolean structureCheck(final World world, final BlockPos startPos, final EnumFacing dir, final boolean mirror) {
        for (int h = -1; h <= 14; ++h) {
            for (int l = -3; l <= 0; ++l) {
                for (int w = 0; w <= 3; ++w) {
                    final int ww = mirror ? (-w) : w;
                    final BlockPos pos = startPos.func_177967_a(dir, l).func_177967_a(dir.func_176746_e(), ww).func_177982_a(0, h, 0);
                    if (w == 0 && l == -1) {
                        if (!Utils.isBlockAt(world, pos, (Block)IEContent.blockMetalDevice1, BlockTypes_MetalDevice1.FLUID_PIPE.getMeta())) {
                            return false;
                        }
                    }
                    else if (h == -1) {
                        if (l == -3 && w < 2) {
                            if (!Utils.isBlockAt(world, pos, (Block)IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (!Utils.isOreBlockAt(world, pos, "scaffoldingSteel")) {
                            return false;
                        }
                    }
                    else if (l > -3 && l < 0 && w > 0 && w < 3) {
                        if (!Utils.isOreBlockAt(world, pos, "blockSheetmetalIron")) {
                            return false;
                        }
                    }
                    else if (w == 3 && l == -2 && h < 12) {
                        if (!Utils.isOreBlockAt(world, pos, "scaffoldingSteel")) {
                            return false;
                        }
                    }
                    else if ((h + 1) % 4 == 0 && h > 0) {
                        if (!(world.func_180495_p(pos).func_177230_c() instanceof BlockIEScaffoldSlab)) {
                            System.out.println(pos + " " + world.func_180495_p(pos).func_177230_c());
                            return false;
                        }
                    }
                    else if (h == 0) {
                        if (l == -3 && w < 2 && !Utils.isBlockAt(world, pos, (Block)IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())) {
                            return false;
                        }
                    }
                    else if (h == 1 && l == -3 && w == 1 && !Utils.isBlockAt(world, pos, (Block)IEContent.blockMetalDevice1, BlockTypes_MetalDevice1.FLUID_PIPE.getMeta())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public IngredientStack[] getTotalMaterials() {
        return MultiblockDistillationTower.materials;
    }
    
    static {
        MultiblockDistillationTower.instance = new MultiblockDistillationTower();
        MultiblockDistillationTower.structure = new ItemStack[16][4][4];
        for (int h = 0; h < 16; ++h) {
            for (int l = 0; l < 4; ++l) {
                for (int w = 0; w < 4; ++w) {
                    if (h > 0 && l > 0 && l < 3 && w > 0 && w < 3) {
                        MultiblockDistillationTower.structure[h][w][3 - l] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.IRON.getMeta());
                    }
                    else if (l == 3 && w == 2) {
                        MultiblockDistillationTower.structure[h][w][3 - l] = new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.FLUID_PIPE.getMeta());
                    }
                    else if (h > 0 && l == 0 && w == 1 && h < 13) {
                        MultiblockDistillationTower.structure[h][w][3 - l] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_1.getMeta());
                    }
                    else if (h > 0 && h % 4 == 0) {
                        MultiblockDistillationTower.structure[h][w][3 - l] = new ItemStack((Block)IEContent.blockMetalDecorationSlabs1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_1.getMeta());
                    }
                    else if (h == 0) {
                        if (l > 1 && w == 0) {
                            MultiblockDistillationTower.structure[h][w][3 - l] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                        }
                        else {
                            MultiblockDistillationTower.structure[h][w][3 - l] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                    }
                    else if (h == 1) {
                        if (l == 3 && w == 3) {
                            MultiblockDistillationTower.structure[h][w][3 - l] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta());
                        }
                        else if (l > 1 && w == 0) {
                            MultiblockDistillationTower.structure[h][w][3 - l] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                        }
                    }
                    else if (h == 2 && w == 0 && l == 2) {
                        MultiblockDistillationTower.structure[h][w][3 - l] = new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.FLUID_PIPE.getMeta());
                    }
                    if (MultiblockDistillationTower.structure[h][w][3 - l] == null) {
                        MultiblockDistillationTower.structure[h][w][3 - l] = ItemStack.field_190927_a;
                    }
                }
            }
        }
        materials = new IngredientStack[] { new IngredientStack("scaffoldingSteel", 25), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecorationSlabs1, 33, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDevice1, 17, BlockTypes_MetalDevice1.FLUID_PIPE.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 4, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())), new IngredientStack("blockSheetmetalIron", 60) };
    }
}
