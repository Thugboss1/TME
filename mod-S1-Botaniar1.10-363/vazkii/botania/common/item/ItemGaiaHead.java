// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.math.MathHelper;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockSkull;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraftforge.client.ForgeHooksClient;
import vazkii.botania.common.block.tile.TileGaiaHead;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.common.Botania;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;

public class ItemGaiaHead extends ItemMod
{
    public ItemGaiaHead() {
        super("gaiaHead");
    }
    
    public boolean isValidArmor(final ItemStack stack, final EntityEquipmentSlot armorType, final Entity entity) {
        return armorType == EntityEquipmentSlot.HEAD;
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public ModelBiped getArmorModel(final EntityLivingBase entityLiving, final ItemStack itemStack, final EntityEquipmentSlot armorSlot, final ModelBiped _default) {
        return (ModelBiped)Botania.proxy.getEmptyModelBiped();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        super.registerModels();
        ForgeHooksClient.registerTESRItemStack((Item)this, 0, (Class)TileGaiaHead.class);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer playerIn, final World worldIn, BlockPos pos, final EnumHand hand, EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (facing == EnumFacing.DOWN) {
            return EnumActionResult.FAIL;
        }
        if (worldIn.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)worldIn, pos)) {
            facing = EnumFacing.UP;
            pos = pos.func_177977_b();
        }
        final IBlockState iblockstate = worldIn.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        final boolean flag = block.func_176200_f((IBlockAccess)worldIn, pos);
        if (!flag) {
            if (!worldIn.func_180495_p(pos).func_185904_a().func_76220_a() && !worldIn.isSideSolid(pos, facing, true)) {
                return EnumActionResult.FAIL;
            }
            pos = pos.func_177972_a(facing);
        }
        final ItemStack itemstack = playerIn.func_184586_b(hand);
        if (!playerIn.func_175151_a(pos, facing, itemstack) || !Blocks.field_150465_bP.func_176196_c(worldIn, pos)) {
            return EnumActionResult.FAIL;
        }
        if (worldIn.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        worldIn.func_180501_a(pos, ModBlocks.gaiaHead.func_176223_P().func_177226_a((IProperty)BlockSkull.field_176418_a, (Comparable)facing), 11);
        int i = 0;
        if (facing == EnumFacing.UP) {
            i = (MathHelper.func_76128_c(playerIn.field_70177_z * 16.0f / 360.0f + 0.5) & 0xF);
        }
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity instanceof TileEntitySkull) {
            final TileEntitySkull tileentityskull = (TileEntitySkull)tileentity;
            if (itemstack.func_77960_j() != 3) {
                tileentityskull.func_152107_a(3);
            }
            tileentityskull.func_145903_a(i);
            Blocks.field_150465_bP.func_180679_a(worldIn, pos, tileentityskull);
        }
        itemstack.func_190918_g(1);
        return EnumActionResult.SUCCESS;
    }
}
