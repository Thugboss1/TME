// 
// Decompiled by Procyon v0.6.0
// 

package baubles.common.items;

import net.minecraft.init.SoundEvents;
import net.minecraft.item.EnumRarity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaublesApi;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.Mod;
import baubles.api.IBauble;
import net.minecraft.item.Item;

@Mod.EventBusSubscriber
public class ItemRing extends Item implements IBauble
{
    @GameRegistry.ObjectHolder("baubles:ring")
    public static final Item RING;
    
    public ItemRing() {
        this.func_77625_d(1);
        this.func_77627_a(true);
        this.func_77656_e(0);
        this.func_77637_a(CreativeTabs.field_78040_i);
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        event.getRegistry().register(new ItemRing().func_77655_b("Ring").setRegistryName("ring"));
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            list.add((Object)new ItemStack((Item)this, 1, 0));
        }
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.RING;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (!world.field_72995_K) {
            final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
            for (int i = 0; i < baubles.getSlots(); ++i) {
                if ((baubles.getStackInSlot(i) == null || baubles.getStackInSlot(i).func_190926_b()) && baubles.isItemValidForSlot(i, player.func_184586_b(hand), (EntityLivingBase)player)) {
                    baubles.setStackInSlot(i, player.func_184586_b(hand).func_77946_l());
                    if (!player.field_71075_bZ.field_75098_d) {
                        player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, ItemStack.field_190927_a);
                    }
                    this.onEquipped(player.func_184586_b(hand), (EntityLivingBase)player);
                    break;
                }
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
        if (itemstack.func_77952_i() == 0 && player.field_70173_aa % 39 == 0) {
            player.func_70690_d(new PotionEffect(MobEffects.field_76422_e, 40, 0, true, true));
        }
    }
    
    public boolean func_77636_d(final ItemStack par1ItemStack) {
        return true;
    }
    
    public EnumRarity func_77613_e(final ItemStack par1ItemStack) {
        return EnumRarity.RARE;
    }
    
    public String func_77667_c(final ItemStack par1ItemStack) {
        return super.func_77658_a() + "." + par1ItemStack.func_77952_i();
    }
    
    public void onEquipped(final ItemStack itemstack, final EntityLivingBase player) {
        player.func_184185_a(SoundEvents.field_187716_o, 0.75f, 1.9f);
    }
    
    public void onUnequipped(final ItemStack itemstack, final EntityLivingBase player) {
        player.func_184185_a(SoundEvents.field_187716_o, 0.75f, 2.0f);
    }
    
    static {
        RING = null;
    }
}
