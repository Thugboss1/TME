// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityBlastFurnace;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDevices;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDecoration;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockBlastFurnaceAdvanced implements MultiblockHandler.IMultiblock
{
    public static MultiblockBlastFurnaceAdvanced instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockBlastFurnaceAdvanced.structure;
    }
    
    @Override
    public float getManualScale() {
        return 14.0f;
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
        if (MultiblockBlastFurnaceAdvanced.renderStack.func_190926_b()) {
            MultiblockBlastFurnaceAdvanced.renderStack = new ItemStack((Block)IEContent.blockStoneDevice, 1, BlockTypes_StoneDecoration.BLASTBRICK_REINFORCED.getMeta());
        }
        GlStateManager.func_179137_b(1.5, 1.5, 1.5);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(4.0f, 4.0f, 4.0f);
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockBlastFurnaceAdvanced.renderStack, ItemCameraTransforms.TransformType.GUI);
    }
    
    @Override
    public String getUniqueName() {
        return "IE:BlastFurnaceAdvanced";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return state.func_177230_c() == IEContent.blockStoneDecoration && state.func_177230_c().func_176201_c(state) == 2;
    }
    
    @Override
    public boolean createStructure(final World world, BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        final EnumFacing f = EnumFacing.func_176733_a((double)player.field_70177_z);
        pos = pos.func_177972_a(f);
        for (int h = -1; h <= 2; ++h) {
            for (int xx = -1; xx <= 1; ++xx) {
                for (int zz = -1; zz <= 1; ++zz) {
                    if (h != 2 || (xx == 0 && zz == 0)) {
                        if (h == 2) {
                            if (!Utils.isBlockAt(world, pos.func_177982_a(xx, h, zz), (Block)Blocks.field_150438_bZ, -1)) {
                                return false;
                            }
                        }
                        else if (!Utils.isBlockAt(world, pos.func_177982_a(xx, h, zz), IEContent.blockStoneDecoration, BlockTypes_StoneDecoration.BLASTBRICK_REINFORCED.getMeta())) {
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
        IBlockState state = IEContent.blockStoneDevice.func_176203_a(BlockTypes_StoneDevices.BLAST_FURNACE_ADVANCED.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)f.func_176734_d());
        for (int h2 = -1; h2 <= 2; ++h2) {
            for (int l = -1; l <= 1; ++l) {
                for (int w = -1; w <= 1; ++w) {
                    if (h2 != 2 || (w == 0 && l == 0)) {
                        final int xx2 = (f == EnumFacing.EAST) ? l : ((f == EnumFacing.WEST) ? (-l) : ((f == EnumFacing.NORTH) ? (-w) : w));
                        final int zz2 = (f == EnumFacing.NORTH) ? l : ((f == EnumFacing.SOUTH) ? (-l) : ((f == EnumFacing.EAST) ? w : (-w)));
                        world.func_175656_a(pos.func_177982_a(xx2, h2, zz2), state);
                        final BlockPos pos2 = pos.func_177982_a(xx2, h2, zz2);
                        final TileEntity curr = world.func_175625_s(pos2);
                        if (curr instanceof TileEntityBlastFurnace) {
                            final TileEntityBlastFurnace currBlast = (TileEntityBlastFurnace)curr;
                            currBlast.offset = new int[] { xx2, h2, zz2 };
                            currBlast.field_174879_c = (h2 + 1) * 9 + (l + 1) * 3 + (w + 1);
                            currBlast.formed = true;
                            currBlast.func_70296_d();
                            world.func_175641_c(pos2, (Block)IEContent.blockStoneDevice, 255, 0);
                        }
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockBlastFurnaceAdvanced.materials;
    }
    
    static {
        MultiblockBlastFurnaceAdvanced.instance = new MultiblockBlastFurnaceAdvanced();
        MultiblockBlastFurnaceAdvanced.structure = new ItemStack[4][3][3];
        for (int h = 0; h < 4; ++h) {
            for (int l = 0; l < 3; ++l) {
                for (int w = 0; w < 3; ++w) {
                    if (h == 3 && w == 1 && l == 1) {
                        MultiblockBlastFurnaceAdvanced.structure[h][l][w] = new ItemStack((Block)Blocks.field_150438_bZ);
                    }
                    else if (h < 3) {
                        MultiblockBlastFurnaceAdvanced.structure[h][l][w] = new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.BLASTBRICK_REINFORCED.getMeta());
                    }
                }
            }
        }
        MultiblockBlastFurnaceAdvanced.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack(new ItemStack((Block)IEContent.blockStoneDecoration, 27, BlockTypes_StoneDecoration.BLASTBRICK_REINFORCED.getMeta())), ApiUtils.createIngredientStack(Blocks.field_150438_bZ) };
    }
}
