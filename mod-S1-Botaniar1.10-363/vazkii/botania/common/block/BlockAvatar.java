// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.core.helper.InventoryHelper;
import vazkii.botania.common.block.tile.TileSimpleInventory;
import vazkii.botania.api.item.IAvatarWieldable;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.block.tile.TileAvatar;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockAvatar extends BlockMod implements ILexiconable
{
    private static final AxisAlignedBB X_AABB;
    private static final AxisAlignedBB Z_AABB;
    
    protected BlockAvatar() {
        super(Material.field_151575_d, "avatar");
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)EnumFacing.NORTH));
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (((EnumFacing)state.func_177229_b((IProperty)BotaniaStateProps.CARDINALS)).func_176740_k() == EnumFacing.Axis.X) {
            return BlockAvatar.X_AABB;
        }
        return BlockAvatar.Z_AABB;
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
        final TileAvatar avatar = (TileAvatar)world.func_175625_s(pos);
        final ItemStack stackOnAvatar = avatar.getItemHandler().getStackInSlot(0);
        final ItemStack stackOnPlayer = player.func_184586_b(hand);
        if (!stackOnAvatar.func_190926_b()) {
            avatar.getItemHandler().setStackInSlot(0, ItemStack.field_190927_a);
            ItemHandlerHelper.giveItemToPlayer(player, stackOnAvatar);
            return true;
        }
        if (!stackOnPlayer.func_190926_b() && stackOnPlayer.func_77973_b() instanceof IAvatarWieldable) {
            avatar.getItemHandler().setStackInSlot(0, stackOnPlayer.func_77979_a(1));
            return true;
        }
        return false;
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileSimpleInventory inv = (TileSimpleInventory)world.func_175625_s(pos);
        InventoryHelper.dropInventory(inv, world, state, pos);
        super.func_180663_b(world, pos, state);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        world.func_175656_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)placer.func_174811_aO().func_176734_d()));
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileAvatar();
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.avatar;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BotaniaStateProps.CARDINALS }).func_178441_a());
        ForgeHooksClient.registerTESRItemStack(Item.func_150898_a((Block)this), 0, (Class)TileAvatar.class);
        ModelHandler.registerCustomItemblock(this, "avatar");
    }
    
    static {
        X_AABB = new AxisAlignedBB(0.3125, 0.0, 0.21875, 0.6875, 1.0625, 0.78125);
        Z_AABB = new AxisAlignedBB(0.21875, 0.0, 0.3125, 0.78125, 1.0625, 0.6875);
    }
}
