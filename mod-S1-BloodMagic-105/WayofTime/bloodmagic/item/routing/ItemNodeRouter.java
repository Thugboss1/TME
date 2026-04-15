// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.routing;

import WayofTime.bloodmagic.util.helper.NBTHelper;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.tileentity.TileEntity;
import java.util.LinkedList;
import WayofTime.bloodmagic.routing.IMasterRoutingNode;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import WayofTime.bloodmagic.routing.IRoutingNode;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.iface.INodeRenderer;
import net.minecraft.item.Item;

public class ItemNodeRouter extends Item implements INodeRenderer, IVariantProvider
{
    public ItemNodeRouter() {
        this.func_77655_b("bloodmagic.nodeRouter");
        this.func_77625_d(1);
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        final NBTTagCompound tag = stack.func_77978_p();
        final BlockPos coords = this.getBlockPos(stack);
        if (coords != null && tag != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.telepositionFocus.coords", coords.func_177958_n(), coords.func_177956_o(), coords.func_177952_p()));
        }
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (world.field_72995_K) {
            return EnumActionResult.PASS;
        }
        final TileEntity tileHit = world.func_175625_s(pos);
        if (!(tileHit instanceof IRoutingNode)) {
            final BlockPos containedPos = this.getBlockPos(stack);
            if (!containedPos.equals((Object)BlockPos.field_177992_a)) {
                this.setBlockPos(stack, BlockPos.field_177992_a);
                player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.routing.remove", new Object[0]), true);
                return EnumActionResult.FAIL;
            }
            return EnumActionResult.FAIL;
        }
        else {
            final IRoutingNode node = (IRoutingNode)tileHit;
            final BlockPos containedPos2 = this.getBlockPos(stack);
            if (containedPos2.equals((Object)BlockPos.field_177992_a)) {
                this.setBlockPos(stack, pos);
                player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.routing.set", new Object[0]), true);
                return EnumActionResult.SUCCESS;
            }
            final TileEntity pastTile = world.func_175625_s(containedPos2);
            if (pastTile instanceof IRoutingNode) {
                final IRoutingNode pastNode = (IRoutingNode)pastTile;
                if (pastNode instanceof IMasterRoutingNode) {
                    final IMasterRoutingNode master = (IMasterRoutingNode)pastNode;
                    if (node.isMaster(master)) {
                        master.addConnection(pos, containedPos2);
                        node.addConnection(containedPos2);
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.routing.link.master", new Object[0]), true);
                        this.setBlockPos(stack, BlockPos.field_177992_a);
                        return EnumActionResult.SUCCESS;
                    }
                    if (node.getMasterPos().equals((Object)BlockPos.field_177992_a)) {
                        node.connectMasterToRemainingNode(world, new LinkedList<BlockPos>(), master);
                        master.addConnection(pos, containedPos2);
                        master.addNodeToList(node);
                        node.addConnection(containedPos2);
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.routing.link.master", new Object[0]), true);
                        this.setBlockPos(stack, BlockPos.field_177992_a);
                        return EnumActionResult.SUCCESS;
                    }
                }
                else if (node instanceof IMasterRoutingNode) {
                    final IMasterRoutingNode master = (IMasterRoutingNode)node;
                    if (pastNode.isMaster(master)) {
                        master.addConnection(pos, containedPos2);
                        pastNode.addConnection(pos);
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.routing.link.master", new Object[0]), true);
                        this.setBlockPos(stack, BlockPos.field_177992_a);
                        return EnumActionResult.SUCCESS;
                    }
                    if (pastNode.getMasterPos().equals((Object)BlockPos.field_177992_a)) {
                        pastNode.connectMasterToRemainingNode(world, new LinkedList<BlockPos>(), master);
                        master.addConnection(pos, containedPos2);
                        pastNode.addConnection(pos);
                        master.addNodeToList(pastNode);
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.routing.link.master", new Object[0]), true);
                        this.setBlockPos(stack, BlockPos.field_177992_a);
                        return EnumActionResult.SUCCESS;
                    }
                }
                else {
                    if (pastNode.getMasterPos().equals((Object)node.getMasterPos())) {
                        if (!pastNode.getMasterPos().equals((Object)BlockPos.field_177992_a)) {
                            final TileEntity testTile = world.func_175625_s(pastNode.getMasterPos());
                            if (testTile instanceof IMasterRoutingNode) {
                                final IMasterRoutingNode master2 = (IMasterRoutingNode)testTile;
                                master2.addConnection(pos, containedPos2);
                            }
                        }
                        pastNode.addConnection(pos);
                        node.addConnection(containedPos2);
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.routing.link.master", new Object[0]), true);
                        this.setBlockPos(stack, BlockPos.field_177992_a);
                        return EnumActionResult.SUCCESS;
                    }
                    if (pastNode.getMasterPos().equals((Object)BlockPos.field_177992_a)) {
                        final TileEntity tile = world.func_175625_s(node.getMasterPos());
                        if (tile instanceof IMasterRoutingNode) {
                            final IMasterRoutingNode master2 = (IMasterRoutingNode)tile;
                            master2.addConnection(pos, containedPos2);
                            master2.addNodeToList(pastNode);
                            pastNode.connectMasterToRemainingNode(world, new LinkedList<BlockPos>(), master2);
                        }
                        pastNode.addConnection(pos);
                        node.addConnection(containedPos2);
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.routing.link", new Object[0]), true);
                        this.setBlockPos(stack, BlockPos.field_177992_a);
                        return EnumActionResult.SUCCESS;
                    }
                    if (node.getMasterPos().equals((Object)BlockPos.field_177992_a)) {
                        final TileEntity tile = world.func_175625_s(pastNode.getMasterPos());
                        if (tile instanceof IMasterRoutingNode) {
                            final IMasterRoutingNode master2 = (IMasterRoutingNode)tile;
                            master2.addConnection(pos, containedPos2);
                            master2.addNodeToList(node);
                            node.connectMasterToRemainingNode(world, new LinkedList<BlockPos>(), master2);
                        }
                        pastNode.addConnection(pos);
                        node.addConnection(containedPos2);
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.routing.link", new Object[0]), true);
                        this.setBlockPos(stack, BlockPos.field_177992_a);
                        return EnumActionResult.SUCCESS;
                    }
                    this.setBlockPos(stack, BlockPos.field_177992_a);
                    return EnumActionResult.SUCCESS;
                }
            }
            return EnumActionResult.FAIL;
        }
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
    
    public BlockPos getBlockPos(ItemStack stack) {
        stack = NBTHelper.checkNBT(stack);
        return new BlockPos(stack.func_77978_p().func_74762_e("xCoord"), stack.func_77978_p().func_74762_e("yCoord"), stack.func_77978_p().func_74762_e("zCoord"));
    }
    
    public ItemStack setBlockPos(final ItemStack stack, final BlockPos pos) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound itemTag = stack.func_77978_p();
        itemTag.func_74768_a("xCoord", pos.func_177958_n());
        itemTag.func_74768_a("yCoord", pos.func_177956_o());
        itemTag.func_74768_a("zCoord", pos.func_177952_p());
        return stack;
    }
}
