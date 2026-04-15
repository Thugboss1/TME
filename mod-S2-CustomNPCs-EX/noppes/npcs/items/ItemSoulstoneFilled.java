// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.items;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import noppes.npcs.roles.RoleFollower;
import noppes.npcs.roles.RoleCompanion;
import noppes.npcs.controllers.data.PlayerData;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;

public class ItemSoulstoneFilled extends Item
{
    public ItemSoulstoneFilled() {
        this.func_77625_d(1);
    }
    
    public Item func_77655_b(final String name) {
        super.func_77655_b(name);
        this.setRegistryName(new ResourceLocation("customnpcs", name));
        return this;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flag) {
        final NBTTagCompound compound = stack.func_77978_p();
        if (compound == null || !compound.func_150297_b("Entity", 10)) {
            list.add(TextFormatting.RED + "Error");
            return;
        }
        String name = I18n.func_74838_a(compound.func_74779_i("Name"));
        if (compound.func_74764_b("DisplayName")) {
            name = compound.func_74779_i("DisplayName") + " (" + name + ")";
        }
        list.add(TextFormatting.BLUE + name);
        if (stack.func_77978_p().func_74764_b("ExtraText")) {
            String text = "";
            final String[] split2;
            final String[] split = split2 = compound.func_74779_i("ExtraText").split(",");
            for (final String s : split2) {
                text += I18n.func_74838_a(s);
            }
            list.add(text);
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        if (Spawn(player, stack, world, pos) == null) {
            return EnumActionResult.FAIL;
        }
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_77979_a(1);
        }
        return EnumActionResult.SUCCESS;
    }
    
    public static Entity Spawn(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos) {
        if (world.field_72995_K) {
            return null;
        }
        if (stack.func_77978_p() == null || !stack.func_77978_p().func_150297_b("Entity", 10)) {
            return null;
        }
        final NBTTagCompound compound = stack.func_77978_p().func_74775_l("Entity");
        final Entity entity = EntityList.func_75615_a(compound, world);
        if (entity == null) {
            return null;
        }
        entity.func_70107_b(pos.func_177958_n() + 0.5, (double)(pos.func_177956_o() + 1 + 0.2f), pos.func_177952_p() + 0.5);
        if (entity instanceof EntityNPCInterface) {
            final EntityNPCInterface npc = (EntityNPCInterface)entity;
            npc.ais.setStartPos(pos);
            npc.func_70606_j(npc.func_110138_aP());
            npc.func_70107_b((double)(pos.func_177958_n() + 0.5f), npc.getStartYPos(), (double)(pos.func_177952_p() + 0.5f));
            if (npc.advanced.role == 6 && player != null) {
                final PlayerData data = PlayerData.get(player);
                if (data.hasCompanion()) {
                    return null;
                }
                ((RoleCompanion)npc.roleInterface).setOwner(player);
                data.setCompanion(npc);
            }
            if (npc.advanced.role == 2 && player != null) {
                ((RoleFollower)npc.roleInterface).setOwner(player);
            }
        }
        if (!world.func_72838_d(entity)) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("error.failedToSpawn", new Object[0]));
            return null;
        }
        return entity;
    }
}
