// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsIE;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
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
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockExcavatorDemo implements MultiblockHandler.IMultiblock
{
    public static MultiblockExcavatorDemo instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static ItemStack renderStack2;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockExcavatorDemo.structure;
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
        if (MultiblockExcavatorDemo.renderStack.func_190926_b()) {
            MultiblockExcavatorDemo.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.EXCAVATOR.getMeta());
        }
        if (MultiblockExcavatorDemo.renderStack2.func_190926_b()) {
            MultiblockExcavatorDemo.renderStack2 = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.BUCKET_WHEEL.getMeta());
        }
        GlStateManager.func_179137_b(2.0, 3.5, 2.875);
        GlStateManager.func_179114_b(-225.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        final double s = 5.25;
        GlStateManager.func_179139_a(s, s, s);
        GlStateManager.func_179129_p();
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockExcavatorDemo.renderStack, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179139_a(1.0 / s, 1.0 / s, 1.0 / s);
        GlStateManager.func_179114_b(20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(225.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179137_b(2.5, 0.0, -1.375);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179139_a(6.875, 6.875, 6.875);
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockExcavatorDemo.renderStack2, ItemCameraTransforms.TransformType.GUI);
        GlStateManager.func_179089_o();
    }
    
    @Override
    public float getManualScale() {
        return 12.0f;
    }
    
    @Override
    public String getUniqueName() {
        return "IE:ExcavatorDemo";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return false;
    }
    
    @Override
    public boolean createStructure(final World world, final BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        return false;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockExcavatorDemo.materials;
    }
    
    static {
        MultiblockExcavatorDemo.instance = new MultiblockExcavatorDemo();
        MultiblockExcavatorDemo.structure = new ItemStack[7][8][3];
        for (int h = 0; h < 3; ++h) {
            for (int l = 0; l < 6; ++l) {
                for (int w = 0; w < 3; ++w) {
                    if (l <= 0 || w != 1) {
                        if (l == 0) {
                            if (w == 0 && h == 1) {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta());
                            }
                            else if ((w == 1 && h == 1) || (w == 0 && h == 2)) {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                            }
                            else if (w == 0 && h == 0) {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RADIATOR.getMeta());
                            }
                            else {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                            }
                        }
                        else if (w == 0) {
                            if (l < 3 && h == 2) {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RADIATOR.getMeta());
                            }
                            else if (l < 3) {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                            }
                            else if (h == 0) {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                            }
                            else {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                            }
                        }
                        else if (w == 2) {
                            if (l == 1) {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta());
                            }
                            else if (l == 2) {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                            }
                            else if (h == 0) {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                            }
                            else if (h == 1) {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta());
                            }
                            else {
                                MultiblockExcavatorDemo.structure[h + 2][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.STEEL.getMeta());
                            }
                        }
                    }
                }
            }
        }
        for (int h = 0; h < 7; ++h) {
            for (int l = 0; l < 7; ++l) {
                if ((h != 0 && h != 6) || l == 3) {
                    if ((l != 0 && l != 6) || h == 3) {
                        if (l == 0 || h == 0 || l == 6 || h == 6 || ((l == 1 || l == 5) && (h == 1 || h == 5)) || (h == 3 && l == 3)) {
                            MultiblockExcavatorDemo.structure[h][l + 1][1] = new ItemStack((Block)IEContent.blockStorage, 1, BlockTypes_MetalsIE.STEEL.getMeta());
                        }
                        else {
                            MultiblockExcavatorDemo.structure[h][l + 1][1] = new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta());
                        }
                    }
                }
            }
        }
        MultiblockExcavatorDemo.renderStack = ItemStack.field_190927_a;
        MultiblockExcavatorDemo.renderStack2 = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("scaffoldingSteel", 26), new IngredientStack("blockSheetmetalSteel", 15), new IngredientStack("blockSteel", 9), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 1, BlockTypes_MetalDecoration0.RS_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 9, BlockTypes_MetalDecoration0.LIGHT_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 5, BlockTypes_MetalDecoration0.HEAVY_ENGINEERING.getMeta())), new IngredientStack(new ItemStack((Block)IEContent.blockMetalDecoration0, 3, BlockTypes_MetalDecoration0.RADIATOR.getMeta())) };
    }
}
