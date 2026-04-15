// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDecoration;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySheetmetalTank;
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
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockSheetmetalTank implements MultiblockHandler.IMultiblock
{
    public static MultiblockSheetmetalTank instance;
    static ItemStack[][][] structure;
    static ItemStack renderStack;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockSheetmetalTank.structure;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        return false;
    }
    
    @Override
    public float getManualScale() {
        return 10.0f;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
        if (MultiblockSheetmetalTank.renderStack.func_190926_b()) {
            MultiblockSheetmetalTank.renderStack = new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.TANK.getMeta());
        }
        GlStateManager.func_179137_b(1.875, 1.75, 1.125);
        GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179139_a(5.5, 5.5, 5.5);
        ClientUtils.mc().func_175599_af().func_181564_a(MultiblockSheetmetalTank.renderStack, ItemCameraTransforms.TransformType.GUI);
    }
    
    @Override
    public String getUniqueName() {
        return "IE:SheetmetalTank";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return Utils.compareToOreName(new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state)), "blockSheetmetalIron");
    }
    
    @Override
    public boolean createStructure(final World world, BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        final EnumFacing f = EnumFacing.func_176733_a((double)player.field_70177_z);
        pos = pos.func_177972_a(f);
        if (!Utils.isOreBlockAt(world, pos.func_177967_a(f, -1).func_177972_a(f.func_176746_e()), "fenceTreatedWood") || !Utils.isOreBlockAt(world, pos.func_177967_a(f, -1).func_177972_a(f.func_176735_f()), "fenceTreatedWood")) {
            for (int i = 0; i < 4; ++i) {
                if (Utils.isOreBlockAt(world, pos.func_177982_a(0, -i, 0).func_177967_a(f, -1).func_177972_a(f.func_176746_e()), "fenceTreatedWood") && Utils.isOreBlockAt(world, pos.func_177982_a(0, -i, 0).func_177967_a(f, -1).func_177972_a(f.func_176735_f()), "fenceTreatedWood")) {
                    pos = pos.func_177982_a(0, -i, 0);
                    break;
                }
            }
        }
        for (int h = 0; h <= 4; ++h) {
            for (int xx = -1; xx <= 1; ++xx) {
                for (int zz = -1; zz <= 1; ++zz) {
                    if (h == 0) {
                        if (Math.abs(xx) == 1 && Math.abs(zz) == 1) {
                            if (!Utils.isOreBlockAt(world, pos.func_177982_a(xx, h, zz), "fenceTreatedWood")) {
                                return false;
                            }
                        }
                        else if (xx == 0 && zz == 0 && !Utils.isOreBlockAt(world, pos.func_177982_a(xx, h, zz), "blockSheetmetalIron")) {
                            return false;
                        }
                    }
                    else if (h < 4 && xx == 0 && zz == 0) {
                        if (!world.func_175623_d(pos.func_177982_a(xx, h, zz))) {
                            return false;
                        }
                    }
                    else if (!Utils.isOreBlockAt(world, pos.func_177982_a(xx, h, zz), "blockSheetmetalIron")) {
                        return false;
                    }
                }
            }
        }
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        IBlockState state = IEContent.blockMetalMultiblock.func_176203_a(BlockTypes_MetalMultiblock.TANK.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)f.func_176734_d());
        for (int h2 = 0; h2 <= 4; ++h2) {
            for (int l = -1; l <= 1; ++l) {
                for (int w = -1; w <= 1; ++w) {
                    if (h2 == 0 && (l != 0 || w != 0)) {
                        if (Math.abs(l) != 1) {
                            continue;
                        }
                        if (Math.abs(w) != 1) {
                            continue;
                        }
                    }
                    if (h2 <= 0 || h2 >= 4 || l != 0 || w != 0) {
                        final int xx2 = (f == EnumFacing.EAST) ? l : ((f == EnumFacing.WEST) ? (-l) : ((f == EnumFacing.NORTH) ? (-w) : w));
                        final int zz2 = (f == EnumFacing.NORTH) ? l : ((f == EnumFacing.SOUTH) ? (-l) : ((f == EnumFacing.EAST) ? w : (-w)));
                        world.func_175656_a(pos.func_177982_a(xx2, h2, zz2), state);
                        final BlockPos pos2 = pos.func_177982_a(xx2, h2, zz2);
                        final TileEntity curr = world.func_175625_s(pos2);
                        if (curr instanceof TileEntitySheetmetalTank) {
                            final TileEntitySheetmetalTank currTank = (TileEntitySheetmetalTank)curr;
                            currTank.offset = new int[] { xx2, h2, zz2 };
                            currTank.field_174879_c = h2 * 9 + (l + 1) * 3 + (w + 1);
                            currTank.formed = true;
                            currTank.offset = new int[] { xx2, h2, zz2 };
                            currTank.func_70296_d();
                            world.func_175641_c(pos2, (Block)IEContent.blockMetalMultiblock, 255, 0);
                        }
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockSheetmetalTank.materials;
    }
    
    static {
        MultiblockSheetmetalTank.instance = new MultiblockSheetmetalTank();
        MultiblockSheetmetalTank.structure = new ItemStack[5][3][3];
        for (int h = 0; h < 5; ++h) {
            for (int l = 0; l < 3; ++l) {
                for (int w = 0; w < 3; ++w) {
                    if (h == 0) {
                        if ((l == 0 || l == 2) && (w == 0 || w == 2)) {
                            MultiblockSheetmetalTank.structure[h][l][w] = new ItemStack((Block)IEContent.blockWoodenDecoration, 1, BlockTypes_WoodenDecoration.FENCE.getMeta());
                        }
                        else if (l == 1 && w == 1) {
                            MultiblockSheetmetalTank.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.IRON.getMeta());
                        }
                    }
                    else if (h < 1 || h > 3 || w != 1 || l != 1) {
                        MultiblockSheetmetalTank.structure[h][l][w] = new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.IRON.getMeta());
                    }
                }
            }
        }
        MultiblockSheetmetalTank.renderStack = ItemStack.field_190927_a;
        materials = new IngredientStack[] { new IngredientStack("fenceTreatedWood", 4), new IngredientStack("blockSheetmetalIron", 34) };
    }
}
