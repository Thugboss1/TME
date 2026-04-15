// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice1;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMixer;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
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
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockMixer implements MultiblockHandler.IMultiblock
{
    public static MultiblockMixer instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockMixer.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        if (iterator == 1) {
            ImmersiveEngineering.proxy.drawSpecificFluidPipe("000200");
            return true;
        }
        if (iterator == 3) {
            ImmersiveEngineering.proxy.drawSpecificFluidPipe("000020");
            return true;
        }
        if (iterator == 4) {
            ImmersiveEngineering.proxy.drawSpecificFluidPipe("022002");
            return true;
        }
        return false;
    }
    
    @Override
    public float getManualScale() {
        return 13.0f;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (MultiblockMixer.renderStack.func_190926_b()) {
            MultiblockMixer.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.MIXER.getMeta());
        }
        GlStateManager.func_179137_b(1.5, 1.5, 1.5);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(4.0f, 4.0f, 4.0f);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockMixer.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public String getUniqueName() {
        return "IE:Mixer";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return Utils.compareToOreName(new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state)), "blockSheetmetalIron");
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
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.MIXER.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)side);
        for (int h = -1; h <= 1; ++h) {
            for (int l = -1; l <= 1; ++l) {
                for (int w = -1; w <= 1; ++w) {
                    if ((h != 0 || w != 0 || l != -1) && (h != 0 || w != -1 || l != 1)) {
                        if (h == 1) {
                            if (l != 0) {
                                continue;
                            }
                            if (w > 0) {
                                continue;
                            }
                        }
                        final int ww = mirror ? (-w) : w;
                        final BlockPos pos2 = pos.func_177967_a(side, l).func_177967_a(side.func_176746_e(), ww).func_177982_a(0, h, 0);
                        world.func_175656_a(pos2, state);
                        final TileEntity curr = world.func_175625_s(pos2);
                        if (curr instanceof TileEntityMixer) {
                            final TileEntityMixer tile = (TileEntityMixer)curr;
                            tile.formed = true;
                            tile.field_174879_c = (h + 1) * 9 + (l + 1) * 3 + (w + 1);
                            tile.offset = new int[] { (side == EnumFacing.WEST) ? (-l) : ((side == EnumFacing.EAST) ? l : ((side == EnumFacing.NORTH) ? ww : (-ww))), h, (side == EnumFacing.NORTH) ? (-l) : ((side == EnumFacing.SOUTH) ? l : ((side == EnumFacing.EAST) ? ww : (-ww))) };
                            tile.mirrored = mirror;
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
        for (int h = -1; h <= 1; ++h) {
            for (int l = -1; l <= 1; ++l) {
                for (int w = -1; w <= 1; ++w) {
                    if ((h != 0 || w != 0 || l != -1) && (h != 0 || w != 1 || l <= -1)) {
                        if (h == 1) {
                            if (l < 0) {
                                continue;
                            }
                            if (w > 0) {
                                continue;
                            }
                        }
                        final int ww = mirror ? (-w) : w;
                        final BlockPos pos = startPos.func_177967_a(dir, l).func_177967_a(dir.func_176746_e(), ww).func_177982_a(0, h, 0);
                        if (h == -1) {
                            if (l == -1 && w == -1) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                    return false;
                                }
                            }
                            else if ((l < 1 && w == 0) || (l == 0 && w == -1)) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDevice1, BlockTypes_MetalDevice1.FLUID_PIPE.getMeta())) {
                                    return false;
                                }
                            }
                            else if (!Utils.isOreBlockAt(world, pos, "scaffoldingSteel")) {
                                return false;
                            }
                        }
                        else if (h == 0) {
                            if (l < 1 && w == -1) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
                                    return false;
                                }
                            }
                            else if (l == -1 && w == 1) {
                                if (!Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())) {
                                    return false;
                                }
                            }
                            else if (l > -1 && w > -1 && !Utils.isOreBlockAt(world, pos, "blockSheetmetalIron")) {
                                return false;
                            }
                        }
                        else if (h == 1) {
                            if (l == 0 && w == -1) {
                                if (!Utils.isOreBlockAt(world, pos, "fenceSteel")) {
                                    return false;
                                }
                            }
                            else if (l == 0 && w == 0 && !Utils.isBlockAt(world, pos, IEContent.blockMetalDecoration0, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())) {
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
        return MultiblockMixer.materials;
    }
    
    static {
        MultiblockMixer.instance = new MultiblockMixer();
        MultiblockMixer.structure = new ItemStack[3][3][3];
        for (int h = 0; h < 3; ++h) {
            for (int l = 0; l < 3; ++l) {
                for (int w = 0; w < 3; ++w) {
                    if (h == 0) {
                        if (l == 0 && w == 0) {
                            MultiblockMixer.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else if ((l < 2 && w == 1) || (l == 1 && w == 0)) {
                            MultiblockMixer.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDevice1, 1, BlockTypes_MetalDevice1.FLUID_PIPE.getMeta());
                        }
                        else {
                            MultiblockMixer.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                    }
                    else if (h == 1) {
                        if (l < 2 && w == 0) {
                            MultiblockMixer.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                        else if (l == 0 && w == 2) {
                            MultiblockMixer.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta());
                        }
                        else if (l > 0 && w > 0) {
                            MultiblockMixer.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.IRON.getMeta());
                        }
                    }
                    else if (h == 2) {
                        if (l == 1 && w == 0) {
                            MultiblockMixer.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta());
                        }
                        else if (l == 1 && w == 1) {
                            MultiblockMixer.structure[h][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                        }
                    }
                }
            }
        }
        MultiblockMixer.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("scaffoldingSteel", 5), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDevice1, 3, BlockTypes_MetalDevice1.FLUID_PIPE.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 4, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())), new IngredientStack("blockSheetmetalIron", 4), new IngredientStack("fenceSteel", 1) };
    }
}
