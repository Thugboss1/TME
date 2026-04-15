// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.blocks;

import binnie.botany.genetics.EnumFlowerType;
import binnie.botany.api.genetics.IFlowerType;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.NonNullList;
import java.util.Random;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.BlockStateContainer;
import binnie.botany.genetics.FlowerDefinition;
import net.minecraft.block.properties.IProperty;
import binnie.core.util.TileUtil;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.init.Blocks;
import binnie.botany.modules.ModuleFlowers;
import com.mojang.authlib.GameProfile;
import binnie.botany.api.genetics.IFlowerRoot;
import binnie.botany.tile.FlowerRenderInfo;
import binnie.botany.core.BotanyCore;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import binnie.botany.api.genetics.IFlowerGenome;
import binnie.botany.api.genetics.IFlower;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import binnie.core.network.packet.MessageBase;
import binnie.core.network.packet.MessageNBT;
import binnie.botany.network.PacketID;
import binnie.botany.Botany;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.BinnieCore;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;
import net.minecraftforge.client.model.ModelLoader;
import binnie.botany.models.StateMapperFlower;
import binnie.botany.tile.TileEntityFlower;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import binnie.botany.blocks.properties.PropertyFlower;
import net.minecraft.util.math.AxisAlignedBB;
import forestry.api.core.IStateMapperRegister;
import forestry.core.blocks.IColoredBlock;
import net.minecraft.block.BlockContainer;

public class BlockFlower extends BlockContainer implements IColoredBlock, IStateMapperRegister
{
    public static final AxisAlignedBB FLOWER_BLOCK_AABB;
    public static final PropertyFlower FLOWER;
    public static final PropertyInteger SECTION;
    public static final PropertyBool FLOWERED;
    public static final PropertyBool SEED;
    
    public BlockFlower() {
        super(Material.field_151585_k);
        this.func_149675_a(true);
        this.setRegistryName("flower");
        this.func_149672_a(SoundType.field_185850_c);
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        return new TileEntityFlower();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMapperFlower());
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack heldItem = player.func_184614_ca();
        if (heldItem.func_190926_b() || heldItem.func_77973_b() != BinnieCore.getFieldKit() || !player.func_70093_af()) {
            return false;
        }
        if (world.field_72995_K) {
            return true;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileEntityFlower)) {
            return true;
        }
        final TileEntityFlower tileFlower = (TileEntityFlower)tile;
        final IFlower flower = tileFlower.getFlower();
        if (flower == null) {
            return true;
        }
        final IFlowerGenome flowerGenome = flower.getGenome();
        final NBTTagCompound info = new NBTTagCompound();
        info.func_74778_a("Species", flowerGenome.getPrimary().getUID());
        info.func_74778_a("Species2", flowerGenome.getSecondary().getUID());
        info.func_74776_a("Age", (float)(flower.getAge() / flowerGenome.getLifespan()));
        info.func_74777_a("Colour", (short)flowerGenome.getPrimaryColor().getID());
        info.func_74777_a("Colour2", (short)flowerGenome.getSecondaryColor().getID());
        info.func_74757_a("Wilting", flower.isWilted());
        info.func_74757_a("Flowered", flower.hasFlowered());
        Botany.proxy.sendToPlayer(new MessageNBT(PacketID.FIELDKIT.ordinal(), info), player);
        heldItem.func_77972_a(1, (EntityLivingBase)player);
        return true;
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final TileEntity tile = source.func_175625_s(pos);
        if (tile instanceof TileEntityFlower) {
            final TileEntityFlower flower = (TileEntityFlower)tile;
            if (flower.getType().getSections() > 1) {
                return BlockFlower.field_185505_j;
            }
        }
        return BlockFlower.FLOWER_BLOCK_AABB.func_191194_a(this.func_190949_e(state, source, pos));
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(world, pos, state, placer, stack);
        final IFlowerRoot flowerRoot = BotanyCore.getFlowerRoot();
        final TileEntity flower = world.func_175625_s(pos);
        if (world.field_72995_K) {
            if (flower instanceof TileEntityFlower) {
                final IFlower f = flowerRoot.getMember(stack);
                if (f != null) {
                    ((TileEntityFlower)flower).setRender(new FlowerRenderInfo(f, (TileEntityFlower)flower));
                }
            }
            return;
        }
        final TileEntity below = world.func_175625_s(pos.func_177977_b());
        if (flower instanceof TileEntityFlower) {
            if (below instanceof TileEntityFlower) {
                ((TileEntityFlower)flower).setSection(((TileEntityFlower)below).getSection());
            }
            else {
                final GameProfile owner = (placer instanceof EntityPlayer) ? ((EntityPlayer)placer).func_146103_bH() : null;
                ((TileEntityFlower)flower).create(stack, owner);
            }
        }
        flowerRoot.tryGrowSection(world, pos);
    }
    
    public String func_149739_a() {
        return String.format("%s.block.flower", Botany.instance.getModId());
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess world, @Nullable final BlockPos pos, final int tintIndex) {
        if (world != null && pos != null) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileEntityFlower) {
                final TileEntityFlower flower = (TileEntityFlower)tile;
                if (tintIndex == 0) {
                    return flower.getStemColour();
                }
                if (tintIndex == 1) {
                    return flower.getPrimaryColour();
                }
                return flower.getSecondaryColour();
            }
        }
        return 16777215;
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        return super.func_176196_c(world, pos) && this.canBlockStay(world, pos);
    }
    
    public boolean canBlockStay(final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        final IBlockState downState = world.func_180495_p(pos.func_177977_b());
        if (tile instanceof TileEntityFlower && ((TileEntityFlower)tile).getSection() > 0) {
            return downState.func_177230_c() == ModuleFlowers.flower;
        }
        return this.canPlaceBlockOn(downState.func_177230_c());
    }
    
    protected boolean canPlaceBlockOn(final Block block) {
        return block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150458_ak || BotanyCore.getGardening().isSoil(block);
    }
    
    @SideOnly(Side.CLIENT)
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @SideOnly(Side.CLIENT)
    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntityFlower flower = TileUtil.getTile(world, pos, TileEntityFlower.class);
        if (flower != null && flower.getType() != null) {
            state = state.func_177226_a((IProperty)BlockFlower.FLOWER, (Comparable)flower.getType());
            state = state.func_177226_a((IProperty)BlockFlower.FLOWERED, (Comparable)flower.isFlowered());
            state = state.func_177226_a((IProperty)BlockFlower.SECTION, (Comparable)flower.getRenderSection());
            state = state.func_177226_a((IProperty)BlockFlower.SEED, (Comparable)(flower.getAge() == 0));
        }
        else {
            state = state.func_177226_a((IProperty)BlockFlower.FLOWER, (Comparable)FlowerDefinition.Dandelion.getSpecies().getType());
            state = state.func_177226_a((IProperty)BlockFlower.FLOWERED, (Comparable)false);
            state = state.func_177226_a((IProperty)BlockFlower.SEED, (Comparable)false);
        }
        return state;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockFlower.FLOWER, (IProperty)BlockFlower.FLOWERED, (IProperty)BlockFlower.SECTION, (IProperty)BlockFlower.SEED });
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        this.checkAndDropBlock(worldIn, pos);
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileEntityFlower) {
            final TileEntityFlower flower = (TileEntityFlower)tile;
            if (flower.getSection() == 0 && flower.getFlower() != null && flower.getFlower().getAge() > 0 && flower.getFlower().getGenome().getPrimary().getType().getSections() > 1 && worldIn.func_180495_p(pos.func_177984_a()).func_177230_c() != ModuleFlowers.flower) {
                this.func_176226_b(worldIn, pos, worldIn.func_180495_p(pos), 0);
                worldIn.func_175698_g(pos);
            }
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityFlower) {
            ((TileEntityFlower)tile).randomUpdate(rand);
            this.checkAndDropBlock(world, pos);
            return;
        }
        world.func_175698_g(pos);
    }
    
    protected void checkAndDropBlock(final World world, final BlockPos pos) {
        if (!this.canBlockStay(world, pos)) {
            this.func_176226_b(world, pos, world.func_180495_p(pos), 0);
            world.func_175698_g(pos);
        }
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityFlower && ((TileEntityFlower)tile).getSection() == 0) {
            final ItemStack flower = ((TileEntityFlower)tile).getItemStack();
            if (!flower.func_190926_b()) {
                drops.add((Object)flower);
            }
        }
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        final List<ItemStack> drops = this.getDrops((IBlockAccess)world, pos, world.func_180495_p(pos), 0);
        final boolean hasBeenBroken = world.func_175698_g(pos);
        if (hasBeenBroken && !world.field_72995_K && drops.size() > 0 && (player == null || !player.field_71075_bZ.field_75098_d)) {
            for (final ItemStack drop : drops) {
                func_180635_a(world, pos, drop);
            }
        }
        return hasBeenBroken;
    }
    
    static {
        FLOWER_BLOCK_AABB = new AxisAlignedBB(0.3, 0.0, 0.3, 0.7, 0.6, 0.7);
        FLOWER = new PropertyFlower("flower", (Class<I>)IFlowerType.class);
        SECTION = PropertyInteger.func_177719_a("section", 0, EnumFlowerType.highestSection - 1);
        FLOWERED = PropertyBool.func_177716_a("flowered");
        SEED = PropertyBool.func_177716_a("seed");
    }
}
