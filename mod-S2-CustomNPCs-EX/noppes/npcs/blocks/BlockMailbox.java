// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks;

import java.util.List;
import noppes.npcs.blocks.tiles.TileMailbox;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import java.util.ArrayList;
import net.minecraft.world.IBlockAccess;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;

public class BlockMailbox extends BlockInterface
{
    public static final PropertyInteger ROTATION;
    public static final PropertyInteger TYPE;
    
    public BlockMailbox() {
        super(Material.field_151573_f);
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    public void func_149666_a(final CreativeTabs par2CreativeTabs, final NonNullList<ItemStack> par3List) {
        par3List.add((Object)new ItemStack((Block)this, 1, 0));
        par3List.add((Object)new ItemStack((Block)this, 1, 1));
        par3List.add((Object)new ItemStack((Block)this, 1, 2));
    }
    
    public boolean func_180639_a(final World par1World, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!par1World.field_72995_K) {
            Server.sendData((EntityPlayerMP)player, EnumPacketClient.GUI, EnumGuiType.PlayerMailbox, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public ArrayList<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
        final int damage = (int)state.func_177229_b((IProperty)BlockMailbox.TYPE);
        ret.add(new ItemStack((Block)this, 1, damage));
        return ret;
    }
    
    public int func_180651_a(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockMailbox.TYPE);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockMailbox.ROTATION) | (int)state.func_177229_b((IProperty)BlockMailbox.TYPE) << 2;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockMailbox.TYPE, (Comparable)((meta >> 2) % 3)).func_177226_a((IProperty)BlockMailbox.ROTATION, (Comparable)((meta | 0x4) % 4));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockMailbox.TYPE, (IProperty)BlockMailbox.ROTATION });
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        final int l = MathHelper.func_76128_c(entity.field_70177_z * 4.0f / 360.0f + 0.5) & 0x3;
        world.func_180501_a(pos, state.func_177226_a((IProperty)BlockMailbox.TYPE, (Comparable)stack.func_77952_i()).func_177226_a((IProperty)BlockMailbox.ROTATION, (Comparable)(l % 4)), 2);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public TileEntity func_149915_a(final World var1, final int var2) {
        return new TileMailbox();
    }
    
    static {
        ROTATION = PropertyInteger.func_177719_a("rotation", 0, 3);
        TYPE = PropertyInteger.func_177719_a("type", 0, 2);
    }
}
