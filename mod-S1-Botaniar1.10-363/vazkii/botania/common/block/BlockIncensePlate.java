// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import vazkii.botania.common.block.tile.TileIncensePlate;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockIncensePlate extends BlockMod implements ILexiconable
{
    private static final AxisAlignedBB X_AABB;
    private static final AxisAlignedBB Z_AABB;
    
    protected BlockIncensePlate() {
        super(Material.field_151575_d, "incensePlate");
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)EnumFacing.SOUTH));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.CARDINALS });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BotaniaStateProps.CARDINALS)).func_176745_a();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta < 2 || meta > 5) {
            meta = 2;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)EnumFacing.func_82600_a(meta));
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing s, final float xs, final float ys, final float zs) {
        final TileIncensePlate plate = (TileIncensePlate)world.func_175625_s(pos);
        final ItemStack plateStack = plate.getItemHandler().getStackInSlot(0);
        final ItemStack stack = player.func_184586_b(hand);
        boolean did = false;
        if (world.field_72995_K) {
            return true;
        }
        if (plateStack.func_190926_b() && plate.acceptsItem(stack)) {
            plate.getItemHandler().setStackInSlot(0, stack.func_77946_l());
            stack.func_190918_g(1);
            did = true;
        }
        else if (!plateStack.func_190926_b() && !plate.burning) {
            if (!stack.func_190926_b() && stack.func_77973_b() == Items.field_151033_d) {
                plate.ignite();
                stack.func_77972_a(1, (EntityLivingBase)player);
                did = true;
            }
            else {
                ItemHandlerHelper.giveItemToPlayer(player, plateStack);
                plate.getItemHandler().setStackInSlot(0, ItemStack.field_190927_a);
                did = true;
            }
        }
        if (did) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(plate);
        }
        return did;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        world.func_175656_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)placer.func_174811_aO().func_176734_d()));
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        return ((TileIncensePlate)world.func_175625_s(pos)).comparatorOutput;
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (((EnumFacing)state.func_177229_b((IProperty)BotaniaStateProps.CARDINALS)).func_176740_k() == EnumFacing.Axis.X) {
            return BlockIncensePlate.X_AABB;
        }
        return BlockIncensePlate.Z_AABB;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileIncensePlate();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.incense;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        X_AABB = new AxisAlignedBB(0.375, 0.0, 0.125, 0.625, 0.0625, 0.875);
        Z_AABB = new AxisAlignedBB(0.125, 0.0, 0.375, 0.875, 0.0625, 0.625);
    }
}
