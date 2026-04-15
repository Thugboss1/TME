// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.baubles;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.altar.IBloodAltar;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.util.helper.ItemHelper;
import arcaratus.bloodarsenal.ConfigHandler;
import baubles.api.IBauble;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;
import baubles.api.BaubleType;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.iface.IItemLPContainer;
import WayofTime.bloodmagic.altar.IAltarManipulator;

public class ItemSacrificeAmulet extends ItemBauble implements IAltarManipulator, IItemLPContainer, IVariantProvider
{
    public final int CAPACITY = 10000;
    
    public ItemSacrificeAmulet(final String name) {
        super(name, BaubleType.AMULET);
        this.func_77627_a(true);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onEntityHurt(final LivingHurtEvent event) {
        if (event.getEntity().func_130014_f_().field_72995_K) {
            return;
        }
        if (event.getSource().func_76364_f() instanceof EntityPlayer && !PlayerHelper.isFakePlayer((EntityPlayer)event.getSource().func_76364_f())) {
            final EntityPlayer player = (EntityPlayer)event.getSource().func_76364_f();
            final ItemStack baubleStack = BaubleUtils.getBaubleStackInPlayer(player, (IBauble)this);
            if (baubleStack.func_77973_b() instanceof ItemSacrificeAmulet) {
                final ItemSacrificeAmulet amulet = (ItemSacrificeAmulet)baubleStack.func_77973_b();
                final int storedLP = amulet.getStoredLP(baubleStack);
                amulet.getClass();
                final boolean shouldSyphon = storedLP < 10000;
                final float damageDone = (event.getEntityLiving().func_110143_aJ() < event.getAmount()) ? (event.getAmount() - event.getEntityLiving().func_110143_aJ()) : event.getAmount();
                final int totalLP = (int)Math.round(damageDone * ConfigHandler.values.sacrificeAmuletMultiplier);
                if (shouldSyphon) {
                    final ItemStack itemStack = baubleStack;
                    final int n = totalLP;
                    amulet.getClass();
                    ItemHelper.LPContainer.addLPToItem(itemStack, n, 10000);
                }
            }
        }
    }
    
    @Override
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (PlayerHelper.isFakePlayer(player)) {
            return super.func_77659_a(world, player, hand);
        }
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        final RayTraceResult rayTrace = this.func_77621_a(world, player, false);
        if (rayTrace == null) {
            return super.func_77659_a(world, player, EnumHand.MAIN_HAND);
        }
        if (rayTrace.field_72313_a == RayTraceResult.Type.BLOCK) {
            final TileEntity tile = world.func_175625_s(rayTrace.func_178782_a());
            if (!(tile instanceof IBloodAltar)) {
                return super.func_77659_a(world, player, EnumHand.MAIN_HAND);
            }
            ItemHelper.LPContainer.tryAndFillAltar((IBloodAltar)tile, stack, world, rayTrace.func_178782_a());
        }
        return super.func_77659_a(world, player, hand);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        list.add(TextHelper.localize("tooltip.bloodarsenal.self_sacrifice_amulet.desc", new Object[0]));
        list.add(TextHelper.localizeEffect("tooltip.bloodarsenal.stored", new Object[] { this.getStoredLP(stack) }));
        super.func_77624_a(stack, world, (List)list, flag);
    }
    
    @Override
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
        if (this.getStoredLP(itemstack) > 10000) {
            this.setStoredLP(itemstack, 10000);
        }
    }
    
    public int getCapacity() {
        this.getClass();
        return 10000;
    }
    
    public int getStoredLP(final ItemStack stack) {
        return stack.func_190926_b() ? 0 : NBTHelper.checkNBT(stack).func_77978_p().func_74762_e("storedLP");
    }
    
    public void setStoredLP(final ItemStack stack, final int lp) {
        if (!stack.func_190926_b()) {
            NBTHelper.checkNBT(stack).func_77978_p().func_74768_a("storedLP", lp);
        }
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=normal");
    }
}
