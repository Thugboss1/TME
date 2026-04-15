// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.items;

import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.CustomNpcs;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import noppes.npcs.CustomItems;
import noppes.npcs.util.IPermission;
import net.minecraft.item.Item;

public class ItemTeleporter extends Item implements IPermission
{
    public ItemTeleporter() {
        this.field_77777_bU = 1;
        this.func_77637_a((CreativeTabs)CustomItems.tab);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack itemstack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
        }
        CustomNpcs.proxy.openGui(null, EnumGuiType.NpcDimensions);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
    }
    
    public boolean onEntitySwing(final EntityLivingBase par3EntityPlayer, final ItemStack stack) {
        if (par3EntityPlayer.field_70170_p.field_72995_K) {
            return false;
        }
        final float f = 1.0f;
        final float f2 = par3EntityPlayer.field_70127_C + (par3EntityPlayer.field_70125_A - par3EntityPlayer.field_70127_C) * f;
        final float f3 = par3EntityPlayer.field_70126_B + (par3EntityPlayer.field_70177_z - par3EntityPlayer.field_70126_B) * f;
        final double d0 = par3EntityPlayer.field_70169_q + (par3EntityPlayer.field_70165_t - par3EntityPlayer.field_70169_q) * f;
        final double d2 = par3EntityPlayer.field_70167_r + (par3EntityPlayer.field_70163_u - par3EntityPlayer.field_70167_r) * f + 1.62;
        final double d3 = par3EntityPlayer.field_70166_s + (par3EntityPlayer.field_70161_v - par3EntityPlayer.field_70166_s) * f;
        final Vec3d vec3 = new Vec3d(d0, d2, d3);
        final float f4 = MathHelper.func_76134_b(-f3 * 0.017453292f - 3.1415927f);
        final float f5 = MathHelper.func_76126_a(-f3 * 0.017453292f - 3.1415927f);
        final float f6 = -MathHelper.func_76134_b(-f2 * 0.017453292f);
        final float f7 = MathHelper.func_76126_a(-f2 * 0.017453292f);
        final float f8 = f5 * f6;
        final float f9 = f4 * f6;
        final double d4 = 80.0;
        final Vec3d vec4 = vec3.func_72441_c(f8 * d4, f7 * d4, f9 * d4);
        final RayTraceResult movingobjectposition = par3EntityPlayer.field_70170_p.func_72901_a(vec3, vec4, true);
        if (movingobjectposition == null) {
            return false;
        }
        final Vec3d vec5 = par3EntityPlayer.func_70676_i(f);
        boolean flag = false;
        final float f10 = 1.0f;
        final List list = par3EntityPlayer.field_70170_p.func_72839_b((Entity)par3EntityPlayer, par3EntityPlayer.func_174813_aQ().func_72314_b(vec5.field_72450_a * d4, vec5.field_72448_b * d4, vec5.field_72449_c * d4).func_72314_b((double)f10, (double)f10, (double)f10));
        for (int i = 0; i < list.size(); ++i) {
            final Entity entity = list.get(i);
            if (entity.func_70067_L()) {
                final float f11 = entity.func_70111_Y();
                final AxisAlignedBB axisalignedbb = entity.func_174813_aQ().func_72314_b((double)f11, (double)f11, (double)f11);
                if (axisalignedbb.func_72318_a(vec3)) {
                    flag = true;
                }
            }
        }
        if (flag) {
            return false;
        }
        if (movingobjectposition.field_72313_a == RayTraceResult.Type.BLOCK) {
            BlockPos pos;
            for (pos = movingobjectposition.func_178782_a(); par3EntityPlayer.field_70170_p.func_180495_p(pos).func_177230_c() != Blocks.field_150350_a; pos = pos.func_177984_a()) {}
            par3EntityPlayer.func_70634_a((double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 1.0f), (double)(pos.func_177952_p() + 0.5f));
        }
        return true;
    }
    
    public Item func_77655_b(final String name) {
        this.setRegistryName(new ResourceLocation("customnpcs", name));
        return super.func_77655_b(name);
    }
    
    public boolean isAllowed(final EnumPacketServer e) {
        return e == EnumPacketServer.DimensionsGet || e == EnumPacketServer.DimensionTeleport;
    }
}
