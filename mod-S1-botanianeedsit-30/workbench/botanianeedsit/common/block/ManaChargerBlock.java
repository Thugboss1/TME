// 
// Decompiled by Procyon v0.6.0
// 

package workbench.botanianeedsit.common.block;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.block.state.BlockFaceShape;
import javax.annotation.Nullable;
import workbench.botanianeedsit.common.lexicon.LexiconIntegration;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.mana.IManaPool;
import net.minecraft.item.ItemStack;
import workbench.botanianeedsit.ModObjects;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.tileentity.TileEntity;
import workbench.botanianeedsit.common.tile.ManaChargerTile;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import workbench.botanianeedsit.client.ModelHandler;
import vazkii.botania.api.lexicon.ILexiconable;
import net.minecraft.block.Block;

public class ManaChargerBlock extends Block implements ILexiconable, ModelHandler.IModelRegister
{
    public static final AxisAlignedBB AABB;
    
    public ManaChargerBlock() {
        super(Material.field_151575_d);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149711_c(1.0f);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return ManaChargerBlock.AABB;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return true;
        }
        final TileEntity tileEntity = worldIn.func_175625_s(pos);
        return !(tileEntity instanceof ManaChargerTile) || ((ManaChargerTile)tileEntity).handleClick(playerIn, hand);
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        this.checkAndDestroy((World)world, pos, world.func_180495_p(pos));
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (!worldIn.field_72995_K) {
            final TileEntity te = worldIn.func_175625_s(pos);
            if (te instanceof ManaChargerTile) {
                final ManaChargerTile.ItemHandler itemHandler = ((ManaChargerTile)te).getItemHandler();
                InventoryHelper.func_180173_a(worldIn, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), itemHandler.getStackInSlot(0));
            }
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return this.canStay(worldIn, pos);
    }
    
    protected boolean checkAndDestroy(final World world, final BlockPos pos, final IBlockState state) {
        if (world.field_72995_K) {
            return true;
        }
        if (this.canStay(world, pos)) {
            return true;
        }
        world.func_175698_g(pos);
        InventoryHelper.func_180173_a(world, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), new ItemStack(ModObjects.MANA_CHARGER_BLOCK, 1));
        return false;
    }
    
    public boolean canStay(final World world, final BlockPos pos) {
        return world.func_175625_s(pos.func_177977_b()) instanceof IManaPool;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        if (!worldIn.field_72995_K) {
            final TileEntity tileEntity = worldIn.func_175625_s(pos);
            if (tileEntity instanceof ManaChargerTile) {
                return ((ManaChargerTile)tileEntity).getComparatorOutput();
            }
        }
        return 0;
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconIntegration.manaChargerEntry;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new ManaChargerTile();
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public void registerModels() {
        if (Item.func_150898_a((Block)this) != Items.field_190931_a) {
            ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), 0, new ModelResourceLocation(this.getRegistryName(), "normal"));
        }
    }
    
    static {
        AABB = new AxisAlignedBB(0.15625, 0.09375, 0.15625, 0.84375, 0.21875, 0.84375);
    }
}
