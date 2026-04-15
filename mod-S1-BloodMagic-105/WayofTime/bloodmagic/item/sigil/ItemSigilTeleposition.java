// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.nbt.NBTBase;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.util.EnumFacing;
import java.util.UUID;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.teleport.ITeleport;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.teleport.Teleports;
import WayofTime.bloodmagic.teleport.TeleportQueue;
import WayofTime.bloodmagic.tile.TileTeleposer;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.iface.ISigil;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemSigilTeleposition extends ItemSigilBase
{
    public ItemSigilTeleposition() {
        super("teleposition");
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        super.func_77624_a(stack, world, tooltip, flag);
        final TeleportLocation location = this.getTeleportLocation(stack);
        if (location != null) {
            tooltip.add("");
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.telepositionFocus.coords", location.pos.func_177958_n(), location.pos.func_177956_o(), location.pos.func_177952_p()));
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.telepositionFocus.dimension", location.dim));
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77973_b() instanceof ISigil.Holding) {
            stack = ((ISigil.Holding)stack.func_77973_b()).getHeldItem(stack, player);
        }
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        final TeleportLocation location = this.getTeleportLocation(stack);
        final Binding binding = this.getBinding(stack);
        if (!world.field_72995_K && location != null && binding != null) {
            final World teleportTo = (World)DimensionManager.getWorld(location.dim);
            if (teleportTo != null) {
                final TileEntity tile = teleportTo.func_175625_s(location.pos);
                if (tile instanceof TileTeleposer) {
                    final BlockPos blockPos = location.pos.func_177984_a();
                    final UUID bindingOwnerID = binding.getOwnerId();
                    if (world.field_73011_w.getDimension() == location.dim) {
                        TeleportQueue.getInstance().addITeleport(new Teleports.TeleportSameDim(blockPos, (Entity)player, bindingOwnerID, true));
                    }
                    else {
                        TeleportQueue.getInstance().addITeleport(new Teleports.TeleportToDim(blockPos, (Entity)player, bindingOwnerID, world, tile.func_145831_w().field_73011_w.getDimension(), true));
                    }
                }
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77973_b() instanceof ISigil.Holding) {
            stack = ((ISigil.Holding)stack.func_77973_b()).getHeldItem(stack, player);
        }
        if (PlayerHelper.isFakePlayer(player)) {
            return EnumActionResult.FAIL;
        }
        if (!world.field_72995_K && player.func_70093_af() && NBTHelper.checkNBT(stack) != null && world.func_175625_s(pos) != null && world.func_175625_s(pos) instanceof TileTeleposer) {
            final TeleportLocation teleportLocation = new TeleportLocation(world.field_73011_w.getDimension(), pos);
            this.updateLocation(stack, teleportLocation);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    @Nullable
    public TeleportLocation getTeleportLocation(final ItemStack stack) {
        if (!(stack.func_77973_b() instanceof ItemSigilTeleposition)) {
            return null;
        }
        if (!stack.func_77942_o()) {
            return null;
        }
        final NBTTagCompound locationTag = stack.func_179543_a("tplocation");
        if (locationTag == null) {
            return null;
        }
        return TeleportLocation.fromTag(locationTag);
    }
    
    public void updateLocation(final ItemStack stack, final TeleportLocation location) {
        NBTTagCompound tagCompound;
        if (!stack.func_77942_o()) {
            stack.func_77982_d(tagCompound = new NBTTagCompound());
        }
        else {
            tagCompound = stack.func_77978_p();
        }
        tagCompound.func_74782_a("tplocation", (NBTBase)location.serializeNBT());
    }
    
    public static class TeleportLocation implements INBTSerializable<NBTTagCompound>
    {
        private int dim;
        private BlockPos pos;
        
        private TeleportLocation() {
        }
        
        public TeleportLocation(final int dim, final BlockPos pos) {
            this.dim = dim;
            this.pos = pos;
        }
        
        public TeleportLocation(final int dim, final int x, final int y, final int z) {
            this(dim, new BlockPos(x, y, z));
        }
        
        public NBTTagCompound serializeNBT() {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("dim", this.dim);
            tag.func_74772_a("pos", this.pos.func_177986_g());
            return tag;
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            this.dim = nbt.func_74762_e("dim");
            this.pos = BlockPos.func_177969_a(nbt.func_74763_f("pos"));
        }
        
        public static TeleportLocation fromTag(final NBTTagCompound tpTag) {
            final TeleportLocation location = new TeleportLocation();
            location.deserializeNBT(tpTag);
            return location;
        }
    }
}
