// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.gear;

import WayofTime.bloodmagic.util.helper.NBTHelper;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.util.helper.ItemHelper;
import WayofTime.bloodmagic.altar.IBloodAltar;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.iface.IItemLPContainer;
import WayofTime.bloodmagic.altar.IAltarManipulator;
import net.minecraft.item.ItemArmor;

public class ItemPackSelfSacrifice extends ItemArmor implements IAltarManipulator, IItemLPContainer, IVariantProvider
{
    public final int CONVERSION = 100;
    public final int CAPACITY = 10000;
    public final int INTERVAL = 20;
    public final float HEALTHREQ = 0.5f;
    
    public ItemPackSelfSacrifice() {
        super(ItemArmor.ArmorMaterial.CHAIN, 0, EntityEquipmentSlot.CHEST);
        this.func_77655_b("bloodmagic.pack.selfSacrifice");
        this.func_77637_a(BloodMagic.TAB_BM);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        final RayTraceResult position = this.func_77621_a(world, player, false);
        if (position == null) {
            return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
        }
        if (position.field_72313_a == RayTraceResult.Type.BLOCK) {
            final TileEntity tile = world.func_175625_s(position.func_178782_a());
            if (!(tile instanceof IBloodAltar)) {
                return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
            }
            ItemHelper.LPContainer.tryAndFillAltar((IBloodAltar)tile, stack, world, position.func_178782_a());
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack stack) {
        if (world.field_72995_K || player.field_71075_bZ.field_75098_d) {
            return;
        }
        final boolean shouldSyphon = player.func_110143_aJ() / player.func_110138_aP() > 0.5f && this.getStoredLP(stack) < 10000;
        if (shouldSyphon & world.func_82737_E() % 20L == 0L) {
            NetworkHelper.getSoulNetwork(player).hurtPlayer(player, 1.0f);
            ItemHelper.LPContainer.addLPToItem(stack, 100, 10000);
        }
        if (this.getStoredLP(stack) > 10000) {
            this.setStoredLP(stack, 10000);
        }
    }
    
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        list.add(TextHelper.localize("tooltip.bloodmagic.pack.selfSacrifice.desc", new Object[0]));
        list.add(TextHelper.localize("tooltip.bloodmagic.pack.stored", this.getStoredLP(stack)));
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
    
    public int getCapacity() {
        this.getClass();
        return 10000;
    }
    
    public int getStoredLP(final ItemStack stack) {
        return (stack != null) ? NBTHelper.checkNBT(stack).func_77978_p().func_74762_e("storedLP") : 0;
    }
    
    public void setStoredLP(final ItemStack stack, final int lp) {
        if (stack != null) {
            NBTHelper.checkNBT(stack).func_77978_p().func_74768_a("storedLP", lp);
        }
    }
}
