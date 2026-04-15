// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks;

import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.blocks.tiles.TileBorder;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomItems;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import noppes.npcs.util.IPermission;

public class BlockBorder extends BlockInterface implements IPermission
{
    public static final PropertyInteger ROTATION;
    
    public BlockBorder() {
        super(Material.field_151576_e);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149722_s();
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack currentItem = player.field_71071_by.func_70448_g();
        if (!world.field_72995_K && currentItem != null && currentItem.func_77973_b() == CustomItems.wand) {
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.Border, null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            return true;
        }
        return false;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        int l = MathHelper.func_76128_c(entity.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        l %= 4;
        world.func_175656_a(pos, state.func_177226_a((IProperty)BlockBorder.ROTATION, (Comparable)l));
        final TileBorder tile = (TileBorder)world.func_175625_s(pos);
        TileBorder adjacent = this.getTile(world, pos.func_177976_e());
        if (adjacent == null) {
            adjacent = this.getTile(world, pos.func_177968_d());
        }
        if (adjacent == null) {
            adjacent = this.getTile(world, pos.func_177978_c());
        }
        if (adjacent == null) {
            adjacent = this.getTile(world, pos.func_177974_f());
        }
        if (adjacent != null) {
            final NBTTagCompound compound = new NBTTagCompound();
            adjacent.writeExtraNBT(compound);
            tile.readExtraNBT(compound);
        }
        tile.rotation = l;
        if (entity instanceof EntityPlayer && !world.field_72995_K) {
            NoppesUtilServer.sendOpenGui((EntityPlayer)entity, EnumGuiType.Border, null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
    }
    
    private TileBorder getTile(final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && tile instanceof TileBorder) {
            return (TileBorder)tile;
        }
        return null;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public TileEntity func_149915_a(final World var1, final int var2) {
        return new TileBorder();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBorder.ROTATION });
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockBorder.ROTATION);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBorder.ROTATION, (Comparable)meta);
    }
    
    @Override
    public boolean isAllowed(final EnumPacketServer e) {
        return e == EnumPacketServer.SaveTileEntity;
    }
    
    static {
        ROTATION = PropertyInteger.func_177719_a("rotation", 0, 3);
    }
}
