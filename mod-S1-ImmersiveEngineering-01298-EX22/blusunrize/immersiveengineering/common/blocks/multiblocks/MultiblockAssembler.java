// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAssembler;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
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

public class MultiblockAssembler implements MultiblockHandler.IMultiblock
{
    public static MultiblockAssembler instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockAssembler.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        return (iterator == 10 || iterator == 16) && ImmersiveEngineering.proxy.drawConveyorInGui("immersiveengineering:conveyor", EnumFacing.EAST);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (MultiblockAssembler.renderStack.func_190926_b()) {
            MultiblockAssembler.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.ASSEMBLER.getMeta());
        }
        GlStateManager.func_179137_b(1.5, 1.5, 1.5);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(4.0f, 4.0f, 4.0f);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockAssembler.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public float getManualScale() {
        return 12.0f;
    }
    
    @Override
    public String getUniqueName() {
        return "IE:Assembler";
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
        final boolean mirror = false;
        for (int l = 0; l < 3; ++l) {
            for (int h = -1; h <= 1; ++h) {
                for (int w = -1; w <= 1; ++w) {
                    final int ww = mirror ? (-w) : w;
                    final BlockPos pos2 = pos.func_177967_a(side, l).func_177967_a(side.func_176746_e(), ww).func_177982_a(0, h, 0);
                    if (h == -1) {
                        if (l == 1 && w != 0) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (l == 1 && w == 0) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (!Utils.isOreBlockAt(world, pos2, "scaffoldingSteel")) {
                            return false;
                        }
                    }
                    else if (h == 0) {
                        if (w == -1 || w == 1) {
                            if (!Utils.isOreBlockAt(world, pos2, "blockSheetmetalIron")) {
                                return false;
                            }
                        }
                        else if (l == 1) {
                            if (!Utils.isBlockAt(world, pos2, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (!ConveyorHandler.isConveyor(world, pos2, "immersiveengineering:conveyor", null)) {
                            return false;
                        }
                    }
                    else if (h == 1) {
                        if (w == 0) {
                            if (!Utils.isOreBlockAt(world, pos2, "blockSheetmetalIron")) {
                                return false;
                            }
                        }
                        else if (!Utils.isOreBlockAt(world, pos2, "slabSheetmetalIron")) {
                            return false;
                        }
                    }
                }
            }
        }
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.ASSEMBLER.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)side);
        for (int i = 0; i < 3; ++i) {
            for (int w2 = -1; w2 <= 1; ++w2) {
                for (int h2 = -1; h2 <= 1; ++h2) {
                    final int ww2 = mirror ? (-w2) : w2;
                    final BlockPos pos3 = pos.func_177967_a(side, i).func_177967_a(side.func_176746_e(), ww2).func_177982_a(0, h2, 0);
                    world.func_175656_a(pos3, state);
                    final TileEntity curr = world.func_175625_s(pos3);
                    if (curr instanceof TileEntityAssembler) {
                        final TileEntityAssembler tile = (TileEntityAssembler)curr;
                        tile.formed = true;
                        tile.field_174879_c = (h2 + 1) * 9 + i * 3 + (w2 + 1);
                        tile.offset = new int[] { (side == EnumFacing.WEST) ? (1 - i) : ((side == EnumFacing.EAST) ? (i - 1) : ((side == EnumFacing.NORTH) ? ww2 : (-ww2))), h2, (side == EnumFacing.NORTH) ? (1 - i) : ((side == EnumFacing.SOUTH) ? (i - 1) : ((side == EnumFacing.EAST) ? ww2 : (-ww2))) };
                        tile.mirrored = mirror;
                        tile.func_70296_d();
                        world.func_175641_c(pos3, (Block)IEContent.blockMetalMultiblock, 255, 0);
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockAssembler.materials;
    }
    
    static {
        MultiblockAssembler.instance = new MultiblockAssembler();
        MultiblockAssembler.structure = new ItemStack[3][3][3];
        for (int h = 0; h < 3; ++h) {
            for (int l = 0; l < 3; ++l) {
                for (int w = 0; w < 3; ++w) {
                    if (h == 0) {
                        if (l == 1 && w != 1) {
                            MultiblockAssembler.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta());
                        }
                        else if (l == 1 && w == 1) {
                            MultiblockAssembler.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else {
                            MultiblockAssembler.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                    }
                    else if (h == 1) {
                        if (w == 0 || w == 2) {
                            MultiblockAssembler.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.IRON.getMeta());
                        }
                        else if (l == 1) {
                            MultiblockAssembler.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else {
                            MultiblockAssembler.structure[h][l][w] = ConveyorHandler.getConveyorStack("immersiveengineering:conveyor");
                        }
                    }
                    else if (h == 2) {
                        if (w == 1) {
                            MultiblockAssembler.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.IRON.getMeta());
                        }
                        else {
                            MultiblockAssembler.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetalSlabs, 1, BlockTypes_MetalsAll.IRON.getMeta());
                        }
                    }
                }
            }
        }
        MultiblockAssembler.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("scaffoldingSteel", 6), new IngredientStack("blockSheetmetalIron", 9), new IngredientStack("slabSheetmetalIron", 6), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 2, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 2, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())), new IngredientStack(Utils.copyStackWithAmount(ConveyorHandler.getConveyorStack("immersiveengineering:conveyor"), 2)) };
    }
}
