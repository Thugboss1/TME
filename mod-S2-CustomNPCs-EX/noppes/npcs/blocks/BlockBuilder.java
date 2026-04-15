// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks;

import noppes.npcs.constants.EnumPacketServer;
import noppes.npcs.blocks.tiles.TileBuilder;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.constants.EnumGuiType;
import net.minecraft.item.Item;
import noppes.npcs.CustomItems;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import noppes.npcs.util.IPermission;

public class BlockBuilder extends BlockInterface implements IPermission
{
    public static final PropertyInteger ROTATION;
    
    public BlockBuilder() {
        super(Material.field_151576_e);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockBuilder.ROTATION);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBuilder.ROTATION, (Comparable)meta);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBuilder.ROTATION });
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_180639_a(final World par1World, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (par1World.field_72995_K) {
            return true;
        }
        final ItemStack currentItem = player.field_71071_by.func_70448_g();
        if (currentItem.func_77973_b() == CustomItems.wand || currentItem.func_77973_b() == Item.func_150898_a(CustomItems.builder)) {
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.BuilderBlock, null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        final int var6 = MathHelper.func_76128_c(entity.field_70177_z / 90.0f + 0.5) & 0x3;
        world.func_180501_a(pos, state.func_177226_a((IProperty)BlockBuilder.ROTATION, (Comparable)var6), 2);
        if (entity instanceof EntityPlayer && !world.field_72995_K) {
            NoppesUtilServer.sendOpenGui((EntityPlayer)entity, EnumGuiType.BuilderBlock, null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
    }
    
    public TileEntity func_149915_a(final World var1, final int var2) {
        return new TileBuilder();
    }
    
    @Override
    public boolean isAllowed(final EnumPacketServer e) {
        return e == EnumPacketServer.SchematicsSet || e == EnumPacketServer.SchematicsTile || e == EnumPacketServer.SchematicsTileSave || e == EnumPacketServer.SchematicsBuild;
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (TileBuilder.DrawPos != null && TileBuilder.DrawPos.equals((Object)pos)) {
            TileBuilder.SetDrawPos(null);
        }
    }
    
    static {
        ROTATION = PropertyInteger.func_177719_a("rotation", 0, 3);
    }
}
