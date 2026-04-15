// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.tool;

import java.util.function.Consumer;
import arcaratus.bloodarsenal.client.mesh.CustomMeshDefinitionActivatable;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.core.data.SoulTicket;
import arcaratus.bloodarsenal.ConfigHandler;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.client.IMeshProvider;
import WayofTime.bloodmagic.iface.IActivatable;
import WayofTime.bloodmagic.iface.IBindable;
import net.minecraft.item.Item;

public class ItemBoundIgniter extends Item implements IBindable, IActivatable, IMeshProvider
{
    public ItemBoundIgniter(final String name) {
        this.func_77655_b("bloodarsenal.bound.igniter");
        this.setRegistryName(name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (I18n.func_188566_a("tooltip.bloodarsenal.bound.igniter.desc")) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.bound.igniter.desc", new Object[0]));
        }
        tooltip.add(TextHelper.localize("tooltip.bloodmagic." + (this.getActivated(stack) ? "activated" : "deactivated"), new Object[0]));
        if (!stack.func_77942_o()) {
            return;
        }
        final Binding binding = this.getBinding(stack);
        if (binding != null) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.currentOwner", new Object[] { binding.getOwnerName() }));
        }
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            this.setActivatedState(stack, !this.getActivated(stack));
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (player.func_184586_b(hand).func_190926_b() || !this.getActivated(player.func_184586_b(hand))) {
            return EnumActionResult.SUCCESS;
        }
        pos = pos.func_177972_a(facing);
        final ItemStack itemstack = player.func_184586_b(hand);
        if (!player.func_175151_a(pos, facing, itemstack)) {
            return EnumActionResult.FAIL;
        }
        if (worldIn.func_175623_d(pos)) {
            worldIn.func_184133_a(player, pos, SoundEvents.field_187649_bu, SoundCategory.BLOCKS, 1.0f, ItemBoundIgniter.field_77697_d.nextFloat() * 0.4f + 0.8f);
            worldIn.func_180501_a(pos, Blocks.field_150480_ab.func_176223_P(), 11);
        }
        if (player instanceof EntityPlayerMP) {
            CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, pos, itemstack);
        }
        NetworkHelper.getSoulNetwork(player).syphonAndDamage(player, SoulTicket.item(itemstack, worldIn, (Entity)player, ConfigHandler.values.boundIgniterCost));
        return EnumActionResult.SUCCESS;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        if (this.getActivated(stack) && target != null && !target.field_70128_L && attacker instanceof EntityPlayer) {
            target.func_70015_d(4);
            NetworkHelper.getSoulNetwork((EntityPlayer)attacker).syphonAndDamage((EntityPlayer)attacker, SoulTicket.item(stack, attacker.field_70170_p, (Entity)attacker, 2 * ConfigHandler.values.boundIgniterCost));
        }
        return true;
    }
    
    public ItemStack getContainerItem(final ItemStack stack) {
        return stack.func_77946_l();
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshDefinition() {
        return (ItemMeshDefinition)new CustomMeshDefinitionActivatable("bound_igniter");
    }
    
    public void gatherVariants(final Consumer<String> variants) {
        variants.accept("active=true");
        variants.accept("active=false");
    }
}
