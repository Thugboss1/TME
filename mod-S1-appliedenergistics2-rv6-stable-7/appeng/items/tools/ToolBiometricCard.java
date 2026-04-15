// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import appeng.core.localization.GuiText;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import appeng.api.features.IPlayerRegistry;
import appeng.api.networking.security.ISecurityRegistry;
import appeng.api.config.SecurityPermissions;
import java.util.EnumSet;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.Platform;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import appeng.api.implementations.items.IBiometricCard;
import appeng.items.AEBaseItem;

public class ToolBiometricCard extends AEBaseItem implements IBiometricCard
{
    public ToolBiometricCard() {
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World w, final EntityPlayer p, final EnumHand hand) {
        if (p.func_70093_af()) {
            this.encode(p.func_184586_b(hand), p);
            p.func_184609_a(hand);
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)p.func_184586_b(hand));
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)p.func_184586_b(hand));
    }
    
    public boolean func_111207_a(ItemStack is, final EntityPlayer player, final EntityLivingBase target, final EnumHand hand) {
        if (target instanceof EntityPlayer && !player.func_70093_af()) {
            if (player.field_71075_bZ.field_75098_d) {
                is = player.func_184586_b(hand);
            }
            this.encode(is, (EntityPlayer)target);
            player.func_184609_a(hand);
            return true;
        }
        return false;
    }
    
    public String func_77653_i(final ItemStack is) {
        final GameProfile username = this.getProfile(is);
        return (username != null) ? (super.func_77653_i(is) + " - " + username.getName()) : super.func_77653_i(is);
    }
    
    private void encode(final ItemStack is, final EntityPlayer p) {
        final GameProfile username = this.getProfile(is);
        if (username != null && username.equals((Object)p.func_146103_bH())) {
            this.setProfile(is, null);
        }
        else {
            this.setProfile(is, p.func_146103_bH());
        }
    }
    
    @Override
    public void setProfile(final ItemStack itemStack, final GameProfile profile) {
        final NBTTagCompound tag = Platform.openNbtData(itemStack);
        if (profile != null) {
            final NBTTagCompound pNBT = new NBTTagCompound();
            NBTUtil.func_180708_a(pNBT, profile);
            tag.func_74782_a("profile", (NBTBase)pNBT);
        }
        else {
            tag.func_82580_o("profile");
        }
    }
    
    @Override
    public GameProfile getProfile(final ItemStack is) {
        final NBTTagCompound tag = Platform.openNbtData(is);
        if (tag.func_74764_b("profile")) {
            return NBTUtil.func_152459_a(tag.func_74775_l("profile"));
        }
        return null;
    }
    
    @Override
    public EnumSet<SecurityPermissions> getPermissions(final ItemStack is) {
        final NBTTagCompound tag = Platform.openNbtData(is);
        final EnumSet<SecurityPermissions> result = EnumSet.noneOf(SecurityPermissions.class);
        for (final SecurityPermissions sp : SecurityPermissions.values()) {
            if (tag.func_74767_n(sp.name())) {
                result.add(sp);
            }
        }
        return result;
    }
    
    @Override
    public boolean hasPermission(final ItemStack is, final SecurityPermissions permission) {
        final NBTTagCompound tag = Platform.openNbtData(is);
        return tag.func_74767_n(permission.name());
    }
    
    @Override
    public void removePermission(final ItemStack itemStack, final SecurityPermissions permission) {
        final NBTTagCompound tag = Platform.openNbtData(itemStack);
        if (tag.func_74764_b(permission.name())) {
            tag.func_82580_o(permission.name());
        }
    }
    
    @Override
    public void addPermission(final ItemStack itemStack, final SecurityPermissions permission) {
        final NBTTagCompound tag = Platform.openNbtData(itemStack);
        tag.func_74757_a(permission.name(), true);
    }
    
    @Override
    public void registerPermissions(final ISecurityRegistry register, final IPlayerRegistry pr, final ItemStack is) {
        register.addPlayer(pr.getID(this.getProfile(is)), this.getPermissions(is));
    }
    
    @SideOnly(Side.CLIENT)
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        final EnumSet<SecurityPermissions> perms = this.getPermissions(stack);
        if (perms.isEmpty()) {
            lines.add(GuiText.NoPermissions.getLocal());
        }
        else {
            String msg = null;
            for (final SecurityPermissions sp : perms) {
                if (msg == null) {
                    msg = Platform.gui_localize(sp.getUnlocalizedName());
                }
                else {
                    msg = msg + ", " + Platform.gui_localize(sp.getUnlocalizedName());
                }
            }
            lines.add(msg);
        }
    }
}
