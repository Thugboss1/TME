// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ic2.core.init.Localization;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import ic2.core.block.machine.tileentity.TileEntityTeleporter;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import ic2.core.IC2;
import ic2.core.util.StackUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import ic2.core.ref.ItemName;
import ic2.core.item.ItemIC2;

public class ItemFrequencyTransmitter extends ItemIC2
{
    private static final String targetSetNbt = "targetSet";
    private static final String targetJustSetNbt = "targetJustSet";
    private static final String targetXNbt = "targetX";
    private static final String targetYNbt = "targetY";
    private static final String targetZNbt = "targetZ";
    
    public ItemFrequencyTransmitter() {
        super(ItemName.frequency_transmitter);
        this.field_77777_bU = 1;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = StackUtil.get(player, hand);
        if (IC2.platform.isSimulating()) {
            final NBTTagCompound nbtData = StackUtil.getOrCreateNbtData(stack);
            final boolean hadJustSet = nbtData.func_74767_n("targetJustSet");
            if (nbtData.func_74767_n("targetSet") && !hadJustSet) {
                nbtData.func_74757_a("targetSet", false);
                IC2.platform.messagePlayer(player, "Frequency Transmitter unlinked", new Object[0]);
            }
            if (hadJustSet) {
                nbtData.func_74757_a("targetJustSet", false);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (world.field_72995_K) {
            return EnumActionResult.PASS;
        }
        final TileEntity te = world.func_175625_s(pos);
        if (!(te instanceof TileEntityTeleporter)) {
            return EnumActionResult.PASS;
        }
        final TileEntityTeleporter tp = (TileEntityTeleporter)te;
        final NBTTagCompound nbtData = StackUtil.getOrCreateNbtData(StackUtil.get(player, hand));
        boolean targetSet = nbtData.func_74767_n("targetSet");
        boolean justSetTarget = true;
        BlockPos target = new BlockPos(nbtData.func_74762_e("targetX"), nbtData.func_74762_e("targetY"), nbtData.func_74762_e("targetZ"));
        if (!targetSet) {
            targetSet = true;
            target = tp.func_174877_v();
            IC2.platform.messagePlayer(player, "Frequency Transmitter linked to Teleporter.", new Object[0]);
        }
        else if (tp.func_174877_v().equals((Object)target)) {
            IC2.platform.messagePlayer(player, "Can't link Teleporter to itself.", new Object[0]);
        }
        else if (tp.hasTarget() && tp.getTarget().equals((Object)target)) {
            IC2.platform.messagePlayer(player, "Teleportation link unchanged.", new Object[0]);
        }
        else {
            final TileEntity targetTe = world.func_175625_s(target);
            if (targetTe instanceof TileEntityTeleporter) {
                tp.setTarget(target);
                ((TileEntityTeleporter)targetTe).setTarget(pos);
                IC2.platform.messagePlayer(player, "Teleportation link established.", new Object[0]);
            }
            else {
                justSetTarget = (targetSet = false);
            }
        }
        nbtData.func_74757_a("targetSet", targetSet);
        nbtData.func_74757_a("targetJustSet", justSetTarget);
        nbtData.func_74768_a("targetX", target.func_177958_n());
        nbtData.func_74768_a("targetY", target.func_177956_o());
        nbtData.func_74768_a("targetZ", target.func_177952_p());
        return EnumActionResult.SUCCESS;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        final NBTTagCompound nbtData = StackUtil.getOrCreateNbtData(stack);
        if (nbtData.func_74767_n("targetSet")) {
            tooltip.add(Localization.translate("ic2.frequency_transmitter.tooltip.target", nbtData.func_74762_e("targetX"), nbtData.func_74762_e("targetY"), nbtData.func_74762_e("targetZ")));
        }
        else {
            tooltip.add(Localization.translate("ic2.frequency_transmitter.tooltip.blank"));
        }
    }
}
