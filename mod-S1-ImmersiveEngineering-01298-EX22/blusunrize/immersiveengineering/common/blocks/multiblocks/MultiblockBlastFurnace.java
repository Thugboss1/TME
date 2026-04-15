// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.multiblocks;

import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityBlastFurnace;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDevices;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDecoration;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.MultiblockHandler;

public class MultiblockBlastFurnace implements MultiblockHandler.IMultiblock
{
    public static MultiblockBlastFurnace instance;
    static ItemStack[][][] structure;
    static final IngredientStack[] materials;
    
    @Override
    public ItemStack[][][] getStructureManual() {
        return MultiblockBlastFurnace.structure;
    }
    
    @Override
    public float getManualScale() {
        return 16.0f;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean overwriteBlockRender(final ItemStack stack, final int iterator) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canRenderFormedStructure() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderFormedStructure() {
    }
    
    @Override
    public String getUniqueName() {
        return "IE:BlastFurnace";
    }
    
    @Override
    public boolean isBlockTrigger(final IBlockState state) {
        return state.func_177230_c() == IEContent.blockStoneDecoration && state.func_177230_c().func_176201_c(state) == BlockTypes_StoneDecoration.BLASTBRICK.getMeta();
    }
    
    @Override
    public boolean createStructure(final World world, BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        final EnumFacing f = EnumFacing.func_176733_a((double)player.field_70177_z);
        pos = pos.func_177972_a(f);
        for (int h = -1; h <= 1; ++h) {
            for (int xx = -1; xx <= 1; ++xx) {
                for (int zz = -1; zz <= 1; ++zz) {
                    if (!Utils.isBlockAt(world, pos.func_177982_a(xx, h, zz), IEContent.blockStoneDecoration, BlockTypes_StoneDecoration.BLASTBRICK.getMeta())) {
                        return false;
                    }
                }
            }
        }
        final ItemStack hammer = player.func_184614_ca().func_77973_b().getToolClasses(player.func_184614_ca()).contains("IE_HAMMER") ? player.func_184614_ca() : player.func_184592_cb();
        if (MultiblockHandler.fireMultiblockFormationEventPost(player, this, pos, hammer).isCanceled()) {
            return false;
        }
        IBlockState state = IEContent.blockStoneDevice.func_176203_a(BlockTypes_StoneDevices.BLAST_FURNACE.getMeta());
        state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)f.func_176734_d());
        for (int h2 = -1; h2 <= 1; ++h2) {
            for (int l = -1; l <= 1; ++l) {
                for (int w = -1; w <= 1; ++w) {
                    final int xx2 = (f == EnumFacing.EAST) ? l : ((f == EnumFacing.WEST) ? (-l) : ((f == EnumFacing.NORTH) ? (-w) : w));
                    final int zz2 = (f == EnumFacing.NORTH) ? l : ((f == EnumFacing.SOUTH) ? (-l) : ((f == EnumFacing.EAST) ? w : (-w)));
                    final BlockPos pos2 = pos.func_177982_a(xx2, h2, zz2);
                    world.func_175656_a(pos2, state);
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
        return true;
    }
    
    @Override
    public IngredientStack[] getTotalMaterials() {
        return MultiblockBlastFurnace.materials;
    }
    
    static {
        MultiblockBlastFurnace.instance = new MultiblockBlastFurnace();
        MultiblockBlastFurnace.structure = new ItemStack[3][3][3];
        for (int h = 0; h < 3; ++h) {
            for (int l = 0; l < 3; ++l) {
                for (int w = 0; w < 3; ++w) {
                    MultiblockBlastFurnace.structure[h][l][w] = new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.BLASTBRICK.getMeta());
                }
            }
        }
        materials = new IngredientStack[] { new IngredientStack(new ItemStack((Block)IEContent.blockStoneDecoration, 27, BlockTypes_StoneDecoration.BLASTBRICK.getMeta())) };
    }
}
