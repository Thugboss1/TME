// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityExcavator;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockExcavator implements MultiblockHandler.IMultiblock
{
    public static MultiblockExcavator instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockExcavator.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (MultiblockExcavator.renderStack.func_190926_b()) {
            MultiblockExcavator.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.EXCAVATOR.getMeta());
        }
        GlStateManager.func_179137_b(2.0, 1.5, 2.875);
        GlStateManager.func_179114_b(-225.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179139_a(5.25, 5.25, 5.25);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockExcavator.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public float getManualScale() {
        return 12.0f;
    }
    
    @Override
    public String getUniqueName() {
        return "IE:Excavator";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return state.func_177230_c() == IEContent.blockMetalDecoration0 && state.func_177230_c().func_176201_c(state) == BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta();
    }
    
    @Override
    public boolean createStructure(final World world, final BlockPos pos, EnumFacing side, final EntityPlayer player) {
        side = side.func_176734_d();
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
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.EXCAVATOR.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)side);
        for (int l = 0; l < 6; ++l) {
            for (int w = -1; w <= 1; ++w) {
                for (int h = -1; h <= 1; ++h) {
                    if (l <= 0 || w != 0) {
                        final int ww = mirror ? (-w) : w;
                        final BlockPos pos2 = pos.func_177967_a(side, l).func_177967_a(side.func_176746_e(), ww).func_177982_a(0, h, 0);
                        world.func_175656_a(pos2, state);
                        final TileEntity curr = world.func_175625_s(pos2);
                        if (curr instanceof TileEntityExcavator) {
                            final TileEntityExcavator tile = (TileEntityExcavator)curr;
                            tile.formed = true;
                            tile.field_174879_c = (h + 1) * 18 + l * 3 + (w + 1);
                            tile.offset = new int[] { (side == EnumFacing.WEST) ? (-l) : ((side == EnumFacing.EAST) ? l : ((side == EnumFacing.NORTH) ? ww : (-ww))), h, (side == EnumFacing.NORTH) ? (-l) : ((side == EnumFacing.SOUTH) ? l : ((side == EnumFacing.EAST) ? ww : (-ww))) };
                            tile.mirrored = mirror;
                            tile.func_70296_d();
                            world.func_175641_c(pos2, (Block)IEContent.blockMetalMultiblock, 255, 0);
                        }
                    }
                }
            }
        }
        final BlockPos wheelPos = pos.func_177967_a(side, 4);
        if (MultiblockBucketWheel.instance.isBlockTrigger(world.func_180495_p(wheelPos))) {
            MultiblockBucketWheel.instance.createStructure(world, wheelPos, side.func_176735_f(), player);
        }
        return true;
    }
    
    boolean structureCheck(final World world, final BlockPos startPos, final EnumFacing dir, final boolean mirror) {
        for (int l = 0; l < 6; ++l) {
            for (int w = -1; w <= 1; ++w) {
                for (int h = -1; h <= 1; ++h) {
                    if (l <= 0 || w != 0) {
                        final int ww = mirror ? (-w) : w;
                        final BlockPos pos = startPos.func_177967_a(dir, l).func_177967_a(dir.func_176746_e(), ww).func_177982_a(0, h, 0);
                        if (l == 0) {
                            if (w == -1 && h == 0) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())) {
                                    return false;
                                }
                            }
                            else if ((w == 0 && h == 0) || (w == -1 && h == 1)) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())) {
                                    return false;
                                }
                            }
                            else if (w == -1 && h == -1) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.RADIATOR.getMeta())) {
                                    return false;
                                }
                            }
                            else if (!Utils.isOreBlockAt(world, pos, "blockSheetmetalSteel")) {
                                return false;
                            }
                        }
                        else if (w == -1) {
                            if (l < 3 && h == 1) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.RADIATOR.getMeta())) {
                                    return false;
                                }
                            }
                            else if (l < 3) {
                                if (!Utils.isOreBlockAt(world, pos, "blockSheetmetalSteel")) {
                                    return false;
                                }
                            }
                            else if (h == -1) {
                                if (!Utils.isOreBlockAt(world, pos, "scaffoldingSteel")) {
                                    return false;
                                }
                            }
                            else if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                return false;
                            }
                        }
                        else if (w == 1) {
                            if (l == 1) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                    return false;
                                }
                            }
                            else if (l == 2) {
                                if (!Utils.isOreBlockAt(world, pos, "blockSheetmetalSteel")) {
                                    return false;
                                }
                            }
                            else if (h == -1) {
                                if (!Utils.isOreBlockAt(world, pos, "scaffoldingSteel")) {
                                    return false;
                                }
                            }
                            else if (h == 0) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())) {
                                    return false;
                                }
                            }
                            else if (!Utils.isOreBlockAt(world, pos, "blockSheetmetalSteel")) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockExcavator.materials;
    }
    
    static {
        MultiblockExcavator.instance = new MultiblockExcavator();
        MultiblockExcavator.structure = new ItemStack[3][6][3];
        for (int h = 0; h < 3; ++h) {
            for (int l = 0; l < 6; ++l) {
                for (int w = 0; w < 3; ++w) {
                    if (l <= 0 || w != 1) {
                        if (l == 0) {
                            if (w == 0 && h == 1) {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta());
                            }
                            else if ((w == 1 && h == 1) || (w == 0 && h == 2)) {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                            }
                            else if (w == 0 && h == 0) {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RADIATOR.getMeta());
                            }
                            else {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                            }
                        }
                        else if (w == 0) {
                            if (l < 3 && h == 2) {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RADIATOR.getMeta());
                            }
                            else if (l < 3) {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                            }
                            else if (h == 0) {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                            }
                            else {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                            }
                        }
                        else if (w == 2) {
                            if (l == 1) {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                            }
                            else if (l == 2) {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                            }
                            else if (h == 0) {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                            }
                            else if (h == 1) {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                            }
                            else {
                                MultiblockExcavator.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                            }
                        }
                    }
                }
            }
        }
        MultiblockExcavator.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("scaffoldingSteel", 6), new IngredientStack("blockSheetmetalSteel", 15), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 9, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 5, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 3, BlockTypes_MetalDecoration0.RADIATOR.getMeta())) };
    }
}
