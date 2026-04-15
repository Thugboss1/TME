// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_TreatedWood;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAutoWorkbench;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.util.Utils;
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

public class MultiblockAutoWorkbench implements MultiblockHandler.IMultiblock
{
    public static MultiblockAutoWorkbench instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockAutoWorkbench.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        if (iterator == 13 || iterator == 14 || iterator == 15) {
            return ImmersiveEngineering.proxy.drawConveyorInGui("immersiveengineering:conveyor", EnumFacing.SOUTH);
        }
        return iterator == 16 && ImmersiveEngineering.proxy.drawConveyorInGui("immersiveengineering:conveyor", EnumFacing.WEST);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (MultiblockAutoWorkbench.renderStack.func_190926_b()) {
            MultiblockAutoWorkbench.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.AUTO_WORKBENCH.getMeta());
        }
        GlStateManager.func_179137_b(1.5, 1.5, 1.5);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(4.0f, 4.0f, 4.0f);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockAutoWorkbench.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public float getManualScale() {
        return 15.0f;
    }
    
    @Override
    public String getUniqueName() {
        return "IE:AutoWorkbench";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return Utils.compareToOreName(new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state)), "slabTreatedWood");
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
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.AUTO_WORKBENCH.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)side);
        for (int l = 0; l < 3; ++l) {
            for (int w = -1; w <= 1; ++w) {
                for (int h = -1; h <= 0; ++h) {
                    final int ww = mirrored ? (-w) : w;
                    final BlockPos pos2 = pos.func_177967_a(side, l).func_177967_a(side.func_176746_e(), ww).func_177982_a(0, h, 0);
                    world.func_175656_a(pos2, state);
                    final TileEntity curr = world.func_175625_s(pos2);
                    if (curr instanceof TileEntityAutoWorkbench) {
                        final TileEntityAutoWorkbench tile = (TileEntityAutoWorkbench)curr;
                        tile.formed = true;
                        tile.field_174879_c = (h + 1) * 9 + l * 3 + (w + 1);
                        tile.offset = new int[] { (side == EnumFacing.WEST) ? (1 - l) : ((side == EnumFacing.EAST) ? (l - 1) : ((side == EnumFacing.NORTH) ? ww : (-ww))), h, (side == EnumFacing.NORTH) ? (1 - l) : ((side == EnumFacing.SOUTH) ? (l - 1) : ((side == EnumFacing.EAST) ? ww : (-ww))) };
                        tile.mirrored = mirrored;
                        tile.func_70296_d();
                        world.func_175641_c(pos2, (Block)IEContent.blockMetalMultiblock, 255, 0);
                    }
                }
            }
        }
        return true;
    }
    
    boolean structureCheck(final World world, final BlockPos startPos, final EnumFacing dir, final boolean mirror) {
        for (int l = 0; l < 3; ++l) {
            for (int h = -1; h <= 0; ++h) {
                for (int w = -1; w <= 1; ++w) {
                    final int ww = mirror ? (-w) : w;
                    final BlockPos pos2 = startPos.func_177967_a(dir, l).func_177967_a(dir.func_176746_e(), ww).func_177982_a(0, h, 0);
                    if (h == -1) {
                        if (l == 0 && w == 0) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (w == -1 && l < 2) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (w == 1 && l == 2) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (!Utils.isOreBlockAt(world, pos2, "scaffoldingSteel")) {
                            return false;
                        }
                    }
                    else if (h == 0) {
                        if (w == -1 && l < 2) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (w == 1 && l == 2) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (l == 0) {
                            if (!Utils.isOreBlockAt(world, pos2, "slabTreatedWood")) {
                                return false;
                            }
                        }
                        else if (!ConveyorHandler.isConveyor(world, pos2, "immersiveengineering:conveyor", null)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockAutoWorkbench.materials;
    }
    
    static {
        MultiblockAutoWorkbench.instance = new MultiblockAutoWorkbench();
        MultiblockAutoWorkbench.structure = new ItemStack[2][3][3];
        for (int h = 0; h < 2; ++h) {
            for (int l = 0; l < 3; ++l) {
                for (int w = 0; w < 3; ++w) {
                    if (h == 0) {
                        if (l == 0 && w == 1) {
                            MultiblockAutoWorkbench.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta());
                        }
                        else if (w == 0 && l < 2) {
                            MultiblockAutoWorkbench.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else if (w == 2 && l == 2) {
                            MultiblockAutoWorkbench.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                        }
                        else {
                            MultiblockAutoWorkbench.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                    }
                    else if (h == 1) {
                        if (w == 0 && l < 2) {
                            MultiblockAutoWorkbench.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else if (w == 2 && l == 2) {
                            MultiblockAutoWorkbench.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                        }
                        else if (l == 0) {
                            MultiblockAutoWorkbench.structure[h][l][w] = new ItemStack((Block)IEContent.blockTreatedWoodSlabs, 1, BlockTypes_TreatedWood.HORIZONTAL.getMeta());
                        }
                        else {
                            MultiblockAutoWorkbench.structure[h][l][w] = ConveyorHandler.getConveyorStack("immersiveengineering:conveyor");
                        }
                    }
                }
            }
        }
        MultiblockAutoWorkbench.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("scaffoldingSteel", 5), new IngredientStack("slabTreatedWood", 2), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 4, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 2, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())), new IngredientStack(Utils.copyStackWithAmount(ConveyorHandler.getConveyorStack("immersiveengineering:conveyor"), 4)) };
    }
}
