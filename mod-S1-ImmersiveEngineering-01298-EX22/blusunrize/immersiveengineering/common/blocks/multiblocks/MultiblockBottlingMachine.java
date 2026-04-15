// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import net.minecraft.init.Blocks;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice0;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBottlingMachine;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockBottlingMachine implements MultiblockHandler.IMultiblock
{
    public static MultiblockBottlingMachine instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockBottlingMachine.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        if (iterator == 13) {
            ImmersiveEngineering.proxy.drawFluidPumpTop();
            return true;
        }
        return iterator >= 6 && iterator <= 8 && ImmersiveEngineering.proxy.drawConveyorInGui("immersiveengineering:conveyor", EnumFacing.SOUTH);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (MultiblockBottlingMachine.renderStack.func_190926_b()) {
            MultiblockBottlingMachine.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.BOTTLING_MACHINE.getMeta());
        }
        GlStateManager.func_179137_b(2.1875, 1.125, 0.8125);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(4.0f, 4.0f, 4.0f);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockBottlingMachine.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public float getManualScale() {
        return 15.0f;
    }
    
    @Override
    public String getUniqueName() {
        return "IE:BottlingMachine";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return state.func_177230_c() == IEContent.blockConveyor;
    }
    
    @Override
    public boolean createStructure(final World world, final BlockPos pos, EnumFacing side, final EntityPlayer player) {
        if (side.func_176740_k() == EnumFacing.Axis.Y) {
            side = EnumFacing.func_176733_a((double)player.field_70177_z);
        }
        else {
            side = side.func_176734_d();
        }
        boolean mirrored = false;
        boolean b = this.structureCheck(world, pos, side, mirrored);
        if (!b) {
            mirrored = true;
            b = this.structureCheck(world, pos, side, mirrored);
        }
        if (!b) {
            return false;
        }
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.BOTTLING_MACHINE.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)side);
        for (int l = 0; l < 2; ++l) {
            for (int w = -1; w <= 1; ++w) {
                for (int h = -1; h <= 1; ++h) {
                    if (h < 1 || w == 0) {
                        final int ww = mirrored ? (-w) : w;
                        final BlockPos pos2 = pos.func_177967_a(side, l).func_177967_a(side.func_176746_e(), ww).func_177982_a(0, h, 0);
                        world.func_175656_a(pos2, state);
                        final TileEntity curr = world.func_175625_s(pos2);
                        if (curr instanceof TileEntityBottlingMachine) {
                            final TileEntityBottlingMachine tile = (TileEntityBottlingMachine)curr;
                            tile.formed = true;
                            tile.field_174879_c = (h + 1) * 6 + l * 3 + (w + 1);
                            tile.offset = new int[] { (side == EnumFacing.WEST) ? (1 - l) : ((side == EnumFacing.EAST) ? (l - 1) : ((side == EnumFacing.NORTH) ? ww : (-ww))), h, (side == EnumFacing.NORTH) ? (1 - l) : ((side == EnumFacing.SOUTH) ? (l - 1) : ((side == EnumFacing.EAST) ? ww : (-ww))) };
                            tile.mirrored = mirrored;
                            tile.func_70296_d();
                            world.func_175641_c(pos2, (Block)IEContent.blockMetalMultiblock, 255, 0);
                        }
                    }
                }
            }
        }
        return true;
    }
    
    boolean structureCheck(final World world, final BlockPos startPos, final EnumFacing dir, final boolean mirror) {
        final EnumFacing conveyorDir = mirror ? dir.func_176735_f() : dir.func_176746_e();
        for (int l = 0; l < 2; ++l) {
            for (int h = -1; h <= 1; ++h) {
                for (int w = -1; w <= 1; ++w) {
                    final BlockPos pos2 = startPos.func_177967_a(dir, l).func_177967_a(conveyorDir, w).func_177982_a(0, h, 0);
                    if (h == -1) {
                        if (l == 0 && w == 0) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (w == -1 && l == 1) {
                            if (!Utils.isOreBlockAt(world, pos2, "blockSheetmetalIron")) {
                                return false;
                            }
                        }
                        else if (w == 1 && l == 1) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (!Utils.isOreBlockAt(world, pos2, "scaffoldingSteel")) {
                            return false;
                        }
                    }
                    else if (h == 0) {
                        if (l == 0) {
                            if (!ConveyorHandler.isConveyor(world, pos2, "immersiveengineering:conveyor", conveyorDir)) {
                                return false;
                            }
                        }
                        else if (w == -1 && l == 1) {
                            if (!Utils.isOreBlockAt(world, pos2, "blockSheetmetalIron")) {
                                return false;
                            }
                        }
                        else if (w == 1 && l == 1) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDevice0, BlockTypes_MetalDevice0.FLUID_PUMP.getMeta())) {
                            return false;
                        }
                    }
                    else if (h == 1 && w == 0 && l == 0 && !Utils.isOreBlockAt(world, pos2, "blockGlass")) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockBottlingMachine.materials;
    }
    
    static {
        MultiblockBottlingMachine.instance = new MultiblockBottlingMachine();
        MultiblockBottlingMachine.structure = new ItemStack[3][2][3];
        for (int h = 0; h < 3; ++h) {
            for (int l = 0; l < 2; ++l) {
                for (int w = 0; w < 3; ++w) {
                    if (h == 0) {
                        if (l == 0 && w == 1) {
                            MultiblockBottlingMachine.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta());
                        }
                        else if (l == 1 && w == 0) {
                            MultiblockBottlingMachine.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.IRON.getMeta());
                        }
                        else if (l == 1 && w == 2) {
                            MultiblockBottlingMachine.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else {
                            MultiblockBottlingMachine.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                    }
                    else if (h == 1) {
                        if (l == 0) {
                            MultiblockBottlingMachine.structure[h][l][w] = ConveyorHandler.getConveyorStack("immersiveengineering:conveyor");
                        }
                        else if (l == 1 && w == 0) {
                            MultiblockBottlingMachine.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.IRON.getMeta());
                        }
                        else if (l == 1 && w == 2) {
                            MultiblockBottlingMachine.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else {
                            MultiblockBottlingMachine.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDevice0, 1, BlockTypes_MetalDevice0.FLUID_PUMP.getMeta());
                        }
                    }
                    else if (h == 2) {
                        if (l == 0 && w == 1) {
                            MultiblockBottlingMachine.structure[h][l][w] = new ItemStack(Blocks.field_150359_w);
                        }
                        else if (l == 1 && w == 1) {
                            MultiblockBottlingMachine.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDevice0, 1, BlockTypes_MetalDevice0.FLUID_PUMP.getMeta());
                        }
                    }
                }
            }
        }
        MultiblockBottlingMachine.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("scaffoldingSteel", 3), new IngredientStack("blockSheetmetalIron", 2), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 2, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())), new IngredientStack(Utils.copyStackWithAmount(ConveyorHandler.getConveyorStack("immersiveengineering:conveyor"), 3)), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDevice0, 1, BlockTypes_MetalDevice0.FLUID_PUMP.getMeta())), new IngredientStack("blockGlass", 1) };
    }
}
