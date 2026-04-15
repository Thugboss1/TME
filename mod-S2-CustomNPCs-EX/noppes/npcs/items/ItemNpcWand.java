// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.items;

import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.util.CustomNPCsScheduler;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.entity.Entity;
import noppes.npcs.entity.EntityCustomNpc;
import noppes.npcs.CustomNpcsPermissions;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.constants.EnumGuiType;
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

public class ItemNpcWand extends Item implements IPermission
{
    public ItemNpcWand() {
        this.field_77777_bU = 1;
        this.func_77637_a((CreativeTabs)CustomItems.tab);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack itemstack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
        }
        CustomNpcs.proxy.openGui(0, 0, 0, EnumGuiType.NpcRemote, player);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos bpos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        if (CustomNpcs.OpsOnly && !player.func_184102_h().func_184103_al().func_152596_g(player.func_146103_bH())) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("availability.permission", new Object[0]));
        }
        else if (CustomNpcsPermissions.hasPermission(player, CustomNpcsPermissions.NPC_CREATE)) {
            final EntityCustomNpc npc = new EntityCustomNpc(world);
            npc.ais.setStartPos(bpos.func_177984_a());
            npc.func_70012_b((double)(bpos.func_177958_n() + 0.5f), npc.getStartYPos(), (double)(bpos.func_177952_p() + 0.5f), player.field_70177_z, player.field_70125_A);
            world.func_72838_d((Entity)npc);
            npc.func_70606_j(npc.func_110138_aP());
            CustomNPCsScheduler.runTack(() -> NoppesUtilServer.sendOpenGui(player, EnumGuiType.MainMenuDisplay, npc), 100);
        }
        else {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("availability.permission", new Object[0]));
        }
        return EnumActionResult.SUCCESS;
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World worldIn, final EntityLivingBase playerIn) {
        return stack;
    }
    
    public Item func_77655_b(final String name) {
        this.setRegistryName(new ResourceLocation("customnpcs", name));
        return super.func_77655_b(name);
    }
    
    public boolean isAllowed(final EnumPacketServer e) {
        return true;
    }
}
