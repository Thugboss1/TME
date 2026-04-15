// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.item.tool;

import net.minecraft.util.math.RayTraceResult;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import cofh.core.util.helpers.BlockHelper;
import cofh.api.block.IDismantleable;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.util.math.Vec3d;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Optional;
import crazypants.enderio.api.tool.ITool;
import buildcraft.api.tools.IToolWrench;
import cofh.api.item.IToolHammer;

@Optional.InterfaceList({ @Optional.Interface(iface = "buildcraft.api.tools.IToolWrench", modid = "buildcraftcore"), @Optional.Interface(iface = "crazypants.enderio.api.tool.ITool", modid = "enderio") })
public class ItemBattleWrenchFlux extends ItemSwordFlux implements IToolHammer, IToolWrench, ITool
{
    public ItemBattleWrenchFlux(final Item.ToolMaterial toolMaterial) {
        super(toolMaterial);
        this.setHarvestLevel("wrench", 1);
        this.damage = 5;
        this.damageCharged = 8;
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    @Override
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase entity, final EntityLivingBase player) {
        entity.field_70177_z += 90.0f;
        entity.field_70177_z %= 360.0f;
        return super.func_77644_a(stack, entity, player);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer playerIn, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return ServerHelper.isClientWorld(world) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77952_i() > 0) {
            stack.func_77964_b(0);
        }
        if (!player.field_71075_bZ.field_75098_d && this.getEnergyStored(stack) < this.getEnergyPerUse(stack)) {
            return EnumActionResult.PASS;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (world.func_175623_d(pos)) {
            return EnumActionResult.PASS;
        }
        final PlayerInteractEvent.RightClickBlock event = new PlayerInteractEvent.RightClickBlock(player, hand, pos, side, new Vec3d((double)hitX, (double)hitY, (double)hitZ));
        if (MinecraftForge.EVENT_BUS.post((Event)event) || event.getResult() == Event.Result.DENY || event.getUseBlock() == Event.Result.DENY || event.getUseItem() == Event.Result.DENY) {
            return EnumActionResult.PASS;
        }
        if (ServerHelper.isServerWorld(world) && player.func_70093_af() && block instanceof IDismantleable && ((IDismantleable)block).canDismantle(world, pos, state, player)) {
            ((IDismantleable)block).dismantleBlock(world, pos, state, player, false);
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
            return EnumActionResult.SUCCESS;
        }
        if (BlockHelper.canRotate(block)) {
            world.func_180501_a(pos, BlockHelper.rotateVanillaBlock(world, state, pos), 3);
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
            player.func_184609_a(hand);
            return ServerHelper.isServerWorld(world) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
        }
        if (!player.func_70093_af() && block.rotateBlock(world, pos, side)) {
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(stack, false);
            }
            player.func_184609_a(hand);
            return ServerHelper.isServerWorld(world) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
        }
        return EnumActionResult.PASS;
    }
    
    public boolean isUsable(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
        return (user instanceof EntityPlayer && ((EntityPlayer)user).field_71075_bZ.field_75098_d) || this.getEnergyStored(item) >= this.getEnergyPerUse(item);
    }
    
    public boolean isUsable(final ItemStack item, final EntityLivingBase user, final Entity entity) {
        return (user instanceof EntityPlayer && ((EntityPlayer)user).field_71075_bZ.field_75098_d) || this.getEnergyStored(item) >= this.getEnergyPerUse(item);
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
        if (user instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)user;
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(player.func_184614_ca(), false);
            }
        }
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final Entity entity) {
        if (user instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)user;
            if (!player.field_71075_bZ.field_75098_d) {
                this.useEnergy(player.func_184614_ca(), false);
            }
        }
    }
    
    public boolean shouldHideFacades(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player) {
        return false;
    }
    
    public boolean canUse(@Nonnull final EnumHand stack, @Nonnull final EntityPlayer player, @Nonnull final BlockPos pos) {
        return true;
    }
    
    public void used(@Nonnull final EnumHand stack, @Nonnull final EntityPlayer player, @Nonnull final BlockPos pos) {
    }
    
    public boolean canWrench(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
        return true;
    }
    
    public void wrenchUsed(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
    }
}
