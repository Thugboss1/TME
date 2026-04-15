// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import vazkii.botania.common.core.helper.InventoryHelper;
import vazkii.botania.common.block.tile.TileSimpleInventory;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.block.tile.TileHourglass;
import net.minecraft.util.EnumFacing;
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
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandHUD;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.api.mana.IManaTrigger;

public class BlockHourglass extends BlockMod implements IManaTrigger, IWandable, IWandHUD, ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    protected BlockHourglass() {
        super(Material.field_151573_f, "hourglass");
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false));
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockHourglass.AABB;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.POWERED });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)BotaniaStateProps.POWERED)) ? 1 : 0;
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)(meta == 1));
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float xs, final float ys, final float zs) {
        final TileHourglass hourglass = (TileHourglass)world.func_175625_s(pos);
        final ItemStack hgStack = hourglass.getItemHandler().getStackInSlot(0);
        final ItemStack stack = player.func_184586_b(hand);
        if (!stack.func_190926_b() && stack.func_77973_b() == ModItems.twigWand) {
            return false;
        }
        if (hourglass.lock) {
            if (!player.field_70170_p.field_72995_K) {
                player.func_145747_a((ITextComponent)new TextComponentTranslation("botaniamisc.hourglassLock", new Object[0]));
            }
            return true;
        }
        if (hgStack.func_190926_b() && TileHourglass.getStackItemTime(stack) > 0) {
            hourglass.getItemHandler().setStackInSlot(0, stack.func_77946_l());
            hourglass.func_70296_d();
            stack.func_190920_e(0);
            return true;
        }
        if (!hgStack.func_190926_b()) {
            ItemHandlerHelper.giveItemToPlayer(player, hgStack);
            hourglass.getItemHandler().setStackInSlot(0, ItemStack.field_190927_a);
            hourglass.func_70296_d();
            return true;
        }
        return false;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return state.func_177229_b((IProperty)BotaniaStateProps.POWERED) ? 15 : 0;
    }
    
    public int func_149738_a(final World world) {
        return 4;
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (state.func_177229_b((IProperty)BotaniaStateProps.POWERED)) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false), 3);
        }
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileSimpleInventory inv = (TileSimpleInventory)world.func_175625_s(pos);
        InventoryHelper.dropInventory(inv, world, state, pos);
        super.func_180663_b(world, pos, state);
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
        return new TileHourglass();
    }
    
    @Override
    public void onBurstCollision(final IManaBurst burst, final World world, final BlockPos pos) {
        if (!burst.isFake()) {
            final TileHourglass tile = (TileHourglass)world.func_175625_s(pos);
            tile.onManaCollide();
        }
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        final TileHourglass tile = (TileHourglass)world.func_175625_s(pos);
        tile.lock = !tile.lock;
        if (!world.field_72995_K) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(tile);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        final TileHourglass tile = (TileHourglass)world.func_175625_s(pos);
        tile.renderHUD(res);
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.hourglass;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BotaniaStateProps.POWERED }).func_178441_a());
        ForgeHooksClient.registerTESRItemStack(Item.func_150898_a((Block)this), 0, (Class)TileHourglass.class);
        ModelHandler.registerCustomItemblock(this, "hovering_hourglass");
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 1.15, 0.75);
    }
}
