// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks;

import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.util.EnumBlockRenderType;
import noppes.npcs.blocks.tiles.TileWaypoint;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomNpcsPermissions;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import noppes.npcs.CustomItems;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import noppes.npcs.util.IPermission;

public class BlockWaypoint extends BlockInterface implements IPermission
{
    public BlockWaypoint() {
        super(Material.field_151573_f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149647_a((CreativeTabs)CustomItems.tab);
    }
    
    public boolean func_180639_a(final World par1World, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (par1World.field_72995_K) {
            return false;
        }
        final ItemStack currentItem = player.field_71071_by.func_70448_g();
        if (currentItem != null && currentItem.func_77973_b() == CustomItems.wand && CustomNpcsPermissions.hasPermission(player, CustomNpcsPermissions.EDIT_BLOCKS)) {
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.Waypoint, null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            return true;
        }
        return false;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        if (entity instanceof EntityPlayer && !world.field_72995_K) {
            NoppesUtilServer.sendOpenGui((EntityPlayer)entity, EnumGuiType.Waypoint, null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
    }
    
    public TileEntity func_149915_a(final World var1, final int var2) {
        return new TileWaypoint();
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    @Override
    public boolean isAllowed(final EnumPacketServer e) {
        return e == EnumPacketServer.SaveTileEntity;
    }
}
