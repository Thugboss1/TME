// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.items;

import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import java.util.List;
import noppes.npcs.CustomNpcs;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.util.EnumActionResult;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomNpcsPermissions;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import noppes.npcs.CustomItems;
import noppes.npcs.util.IPermission;
import net.minecraft.item.Item;

public class ItemNpcMovingPath extends Item implements IPermission
{
    public ItemNpcMovingPath() {
        this.field_77777_bU = 1;
        this.func_77637_a((CreativeTabs)CustomItems.tab);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack itemstack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            final CustomNpcsPermissions instance = CustomNpcsPermissions.Instance;
            if (CustomNpcsPermissions.hasPermission(player, CustomNpcsPermissions.TOOL_MOUNTER)) {
                final EntityNPCInterface npc = this.getNpc(itemstack, world);
                if (npc != null) {
                    NoppesUtilServer.sendOpenGui(player, EnumGuiType.MovingPath, npc);
                }
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemstack);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos bpos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            final CustomNpcsPermissions instance = CustomNpcsPermissions.Instance;
            if (CustomNpcsPermissions.hasPermission(player, CustomNpcsPermissions.TOOL_MOUNTER)) {
                final ItemStack stack = player.func_184586_b(hand);
                final EntityNPCInterface npc = this.getNpc(stack, world);
                if (npc == null) {
                    return EnumActionResult.PASS;
                }
                final List<int[]> list = npc.ais.getMovingPath();
                final int[] pos = list.get(list.size() - 1);
                final int x = bpos.func_177958_n();
                final int y = bpos.func_177956_o();
                final int z = bpos.func_177952_p();
                list.add(new int[] { x, y, z });
                final double d3 = x - pos[0];
                final double d4 = y - pos[1];
                final double d5 = z - pos[2];
                final double distance = MathHelper.func_76133_a(d3 * d3 + d4 * d4 + d5 * d5);
                player.func_145747_a((ITextComponent)new TextComponentString("Added point x:" + x + " y:" + y + " z:" + z + " to npc " + npc.func_70005_c_()));
                if (distance > CustomNpcs.NpcNavRange) {
                    player.func_145747_a((ITextComponent)new TextComponentString("Warning: point is too far away from previous point. Max block walk distance = " + CustomNpcs.NpcNavRange));
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.FAIL;
    }
    
    private EntityNPCInterface getNpc(final ItemStack item, final World world) {
        if (world.field_72995_K || item.func_77978_p() == null) {
            return null;
        }
        final Entity entity = world.func_73045_a(item.func_77978_p().func_74762_e("NPCID"));
        if (entity == null || !(entity instanceof EntityNPCInterface)) {
            return null;
        }
        return (EntityNPCInterface)entity;
    }
    
    public Item func_77655_b(final String name) {
        this.setRegistryName(new ResourceLocation("customnpcs", name));
        return super.func_77655_b(name);
    }
    
    public boolean isAllowed(final EnumPacketServer e) {
        return e == EnumPacketServer.MovingPathGet || e == EnumPacketServer.MovingPathSave;
    }
}
