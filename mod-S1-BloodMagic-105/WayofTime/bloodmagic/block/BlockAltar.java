// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.item.ItemBlock;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.util.text.TextComponentTranslation;
import WayofTime.bloodmagic.altar.ComponentType;
import WayofTime.bloodmagic.altar.AltarUtil;
import WayofTime.bloodmagic.altar.IBloodAltar;
import java.util.ArrayList;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import javax.annotation.Nullable;
import WayofTime.bloodmagic.tile.TileInventory;
import WayofTime.bloodmagic.util.Utils;
import WayofTime.bloodmagic.altar.IAltarManipulator;
import WayofTime.bloodmagic.iface.IAltarReader;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumBlockRenderType;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.orb.BloodOrb;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.iface.IBindable;
import WayofTime.bloodmagic.orb.IBloodOrb;
import WayofTime.bloodmagic.tile.TileAltar;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyBool;
import WayofTime.bloodmagic.iface.IDocumentedBlock;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.Block;

public class BlockAltar extends Block implements IVariantProvider, IDocumentedBlock, IBMBlock
{
    public static final PropertyBool POWERED;
    private static final AxisAlignedBB BODY;
    
    public BlockAltar() {
        super(Material.field_151576_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockAltar.POWERED, (Comparable)false));
        this.func_149663_c("bloodmagic.altar");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 1);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockAltar.BODY;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        if (world.field_72995_K) {
            return 0;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileAltar) {
            final TileAltar altar = (TileAltar)tile;
            final ItemStack orbStack = altar.func_70301_a(0);
            if (!(world.func_180495_p(pos.func_177977_b()).func_177230_c() instanceof BlockDecorative)) {
                final int maxEssence = altar.getCapacity();
                final int currentEssence = altar.getCurrentBlood();
                final int level = currentEssence * 15 / maxEssence;
                return Math.min(15, level) % 16;
            }
            if (orbStack.func_77973_b() instanceof IBloodOrb && orbStack.func_77973_b() instanceof IBindable) {
                final BloodOrb orb = ((IBloodOrb)orbStack.func_77973_b()).getOrb(orbStack);
                final Binding binding = ((IBindable)orbStack.func_77973_b()).getBinding(orbStack);
                if (orb != null && binding != null) {
                    final SoulNetwork soulNetwork = NetworkHelper.getSoulNetwork(binding);
                    final int maxEssence2 = orb.getCapacity();
                    final int currentEssence2 = soulNetwork.getCurrentEssence();
                    final int level2 = currentEssence2 * 15 / maxEssence2;
                    return Math.min(15, level2) % 16;
                }
            }
        }
        return 0;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return true;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileAltar altar = (TileAltar)world.func_175625_s(pos);
        if (altar == null || player.func_70093_af()) {
            return false;
        }
        final ItemStack playerItem = player.func_184586_b(hand);
        if (playerItem.func_77973_b() instanceof IAltarReader || playerItem.func_77973_b() instanceof IAltarManipulator) {
            playerItem.func_77973_b().func_77659_a(world, player, hand);
            return true;
        }
        if (Utils.insertItemToTile(altar, player)) {
            altar.startCycle();
        }
        else {
            altar.setActive();
        }
        world.func_184138_a(pos, state, state, 3);
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos blockPos, final IBlockState blockState) {
        final TileEntity tile = world.func_175625_s(blockPos);
        if (tile instanceof TileAltar) {
            ((TileAltar)tile).dropItems();
        }
        super.func_180663_b(world, blockPos, blockState);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileAltar();
    }
    
    public List<ITextComponent> getDocumentation(final EntityPlayer player, final World world, final BlockPos pos, final IBlockState state) {
        final List<ITextComponent> docs = new ArrayList<ITextComponent>();
        final IBloodAltar altar = (IBloodAltar)world.func_175625_s(pos);
        final Pair<BlockPos, ComponentType> missingBlock = AltarUtil.getFirstMissingComponent(world, pos, altar.getTier().toInt());
        if (missingBlock != null) {
            docs.add((ITextComponent)new TextComponentTranslation("chat.bloodmagic.altar.nextTier", new Object[] { new TextComponentTranslation(((ComponentType)missingBlock.getRight()).getKey(), new Object[0]), Utils.prettifyBlockPosString((BlockPos)missingBlock.getLeft()) }));
        }
        return docs;
    }
    
    public ItemBlock getItem() {
        return new ItemBlock((Block)this);
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return blockState.func_177229_b((IProperty)BlockAltar.POWERED) ? 15 : 0;
    }
    
    public int func_176211_b(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        if (!(boolean)blockState.func_177229_b((IProperty)BlockAltar.POWERED)) {
            return 0;
        }
        return 15;
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockAltar.POWERED, (Comparable)(meta > 0));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((boolean)state.func_177229_b((IProperty)BlockAltar.POWERED)) ? 1 : 0;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockAltar.POWERED });
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)BlockAltar.POWERED, (Comparable)false);
    }
    
    static {
        POWERED = PropertyBool.func_177716_a("powered");
        BODY = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.75, 1.0);
    }
}
