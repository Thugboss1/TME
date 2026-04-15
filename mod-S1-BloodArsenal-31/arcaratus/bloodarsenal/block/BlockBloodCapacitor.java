// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.block;

import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.util.helper.TextHelper;
import arcaratus.bloodarsenal.tile.TileBloodCapacitor;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import arcaratus.bloodarsenal.BloodArsenal;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.Block;

public class BlockBloodCapacitor extends Block implements IVariantProvider, IBABlock
{
    public BlockBloodCapacitor(final String name) {
        super(Material.field_151573_f);
        this.func_149663_c("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_149647_a(BloodArsenal.TAB_BLOOD_ARSENAL);
        this.func_149711_c(5.0f);
        this.func_149752_b(2.0f);
        this.setHarvestLevel("pickaxe", 1);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileBloodCapacitor) {
            final TileBloodCapacitor capacitor = (TileBloodCapacitor)tile;
            if (!world.field_72995_K) {
                player.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localizeEffect("tooltip.bloodarsenal.energy", new Object[] { capacitor.getEnergyStored() })), true);
            }
        }
        return true;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World worldIn, final IBlockState blockState) {
        return (TileEntity)new TileBloodCapacitor();
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        final TileBloodCapacitor capacitor = (TileBloodCapacitor)world.func_175625_s(pos);
        if (stack.func_77942_o()) {
            final NBTTagCompound tag = stack.func_77978_p();
            capacitor.amountRecv = tag.func_74762_e("Recv");
            capacitor.amountSend = tag.func_74762_e("Send");
            capacitor.setEnergyStored(tag.func_74762_e("Stored"));
        }
        world.markAndNotifyBlock(pos, world.func_175726_f(pos), state, state, 3);
    }
    
    public void func_176208_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (!player.field_71075_bZ.field_75098_d) {
            this.func_176226_b(worldIn, pos, state, 0);
        }
        super.func_176208_a(worldIn, pos, state, player);
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity tile, final ItemStack stack) {
        super.func_180657_a(world, player, pos, state, tile, stack);
        world.func_175698_g(pos);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return willHarvest || super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState blockState, final int fortune) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileBloodCapacitor) {
            final TileBloodCapacitor capacitor = (TileBloodCapacitor)tile;
            final ItemStack drop = new ItemStack((Block)this);
            final NBTTagCompound energyTag = new NBTTagCompound();
            energyTag.func_74768_a("Recv", capacitor.amountRecv);
            energyTag.func_74768_a("Send", capacitor.amountSend);
            energyTag.func_74768_a("Stored", capacitor.getEnergyStored());
            drop.func_77982_d(energyTag);
            drops.add((Object)drop);
        }
    }
}
