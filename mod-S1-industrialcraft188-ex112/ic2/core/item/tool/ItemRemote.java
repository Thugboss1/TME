// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tool;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import ic2.core.audio.PositionSpec;
import net.minecraft.util.ActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import ic2.core.IC2;
import net.minecraft.block.properties.IProperty;
import ic2.core.block.BlockDynamite;
import ic2.core.util.StackUtil;
import ic2.core.ref.BlockName;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import ic2.core.ref.ItemName;
import ic2.core.item.ItemIC2;

public class ItemRemote extends ItemIC2
{
    public ItemRemote() {
        super(ItemName.remote);
        this.func_77625_d(1);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (block != BlockName.dynamite.getInstance()) {
            return EnumActionResult.SUCCESS;
        }
        final ItemStack stack = StackUtil.get(player, hand);
        if (!(boolean)state.func_177229_b((IProperty)BlockDynamite.linked)) {
            addRemote(pos, stack);
            world.func_175656_a(pos, state.func_177226_a((IProperty)BlockDynamite.linked, (Comparable)true));
        }
        else {
            final int index = hasRemote(pos, stack);
            if (index > -1) {
                world.func_175656_a(pos, state.func_177226_a((IProperty)BlockDynamite.linked, (Comparable)false));
                removeRemote(index, stack);
            }
            else {
                IC2.platform.messagePlayer(player, "This dynamite stick is not linked to this remote, cannot unlink.", new Object[0]);
            }
        }
        return EnumActionResult.SUCCESS;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = StackUtil.get(player, hand);
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        IC2.audioManager.playOnce(player, PositionSpec.Hand, "Tools/dynamiteomote.ogg", true, IC2.audioManager.getDefaultVolume());
        launchRemotes(world, stack, player);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public static void addRemote(final BlockPos pos, final ItemStack freq) {
        final NBTTagCompound compound = StackUtil.getOrCreateNbtData(freq);
        if (!compound.func_74764_b("coords")) {
            compound.func_74782_a("coords", (NBTBase)new NBTTagList());
        }
        final NBTTagList coords = compound.func_150295_c("coords", 10);
        final NBTTagCompound coord = new NBTTagCompound();
        coord.func_74768_a("x", pos.func_177958_n());
        coord.func_74768_a("y", pos.func_177956_o());
        coord.func_74768_a("z", pos.func_177952_p());
        coords.func_74742_a((NBTBase)coord);
        compound.func_74782_a("coords", (NBTBase)coords);
        freq.func_77964_b(coords.func_74745_c());
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag advanced) {
        if (stack.func_77952_i() > 0) {
            tooltip.add("Linked to " + stack.func_77952_i() + " dynamite");
        }
    }
    
    public static void launchRemotes(final World world, final ItemStack freq, final EntityPlayer player) {
        final NBTTagCompound compound = StackUtil.getOrCreateNbtData(freq);
        if (!compound.func_74764_b("coords")) {
            return;
        }
        final NBTTagList coords = compound.func_150295_c("coords", 10);
        int i = 0;
        while (i < coords.func_74745_c()) {
            final NBTTagCompound coord = coords.func_150305_b(i);
            final BlockPos pos = new BlockPos(coord.func_74762_e("x"), coord.func_74762_e("y"), coord.func_74762_e("z"));
            if (world.func_175667_e(pos)) {
                final IBlockState state = world.func_180495_p(pos);
                if (state.func_177230_c() == BlockName.dynamite.getInstance() && (boolean)state.func_177229_b((IProperty)BlockDynamite.linked)) {
                    state.func_177230_c().removedByPlayer(state, world, pos, player, false);
                    world.func_175698_g(pos);
                }
                coords.func_74744_a(i);
            }
            else {
                ++i;
            }
        }
        freq.func_77964_b(0);
    }
    
    public static int hasRemote(final BlockPos pos, final ItemStack freq) {
        final NBTTagCompound compound = StackUtil.getOrCreateNbtData(freq);
        if (!compound.func_74764_b("coords")) {
            return -1;
        }
        final NBTTagList coords = compound.func_150295_c("coords", 10);
        for (int i = 0; i < coords.func_74745_c(); ++i) {
            final NBTTagCompound coord = coords.func_150305_b(i);
            if (coord.func_74762_e("x") == pos.func_177958_n() && coord.func_74762_e("y") == pos.func_177956_o() && coord.func_74762_e("z") == pos.func_177952_p()) {
                return i;
            }
        }
        return -1;
    }
    
    public static void removeRemote(final int index, final ItemStack freq) {
        final NBTTagCompound compound = StackUtil.getOrCreateNbtData(freq);
        if (!compound.func_74764_b("coords")) {
            return;
        }
        final NBTTagList coords = compound.func_150295_c("coords", 10);
        final NBTTagList newCoords = new NBTTagList();
        for (int i = 0; i < coords.func_74745_c(); ++i) {
            if (i != index) {
                newCoords.func_74742_a((NBTBase)coords.func_150305_b(i));
            }
        }
        compound.func_74782_a("coords", (NBTBase)newCoords);
        freq.func_77964_b(newCoords.func_74745_c());
    }
}
