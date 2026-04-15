// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import vazkii.botania.common.core.helper.PlayerHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumFacing;
import baubles.api.cap.BaublesCapabilities;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import vazkii.botania.common.entity.EntityDoppleganger;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.Mod;
import vazkii.botania.api.item.IPhantomInkable;
import vazkii.botania.api.item.ICosmeticAttachable;
import baubles.api.IBauble;
import vazkii.botania.common.item.ItemMod;

@Mod.EventBusSubscriber(modid = "botania")
public abstract class ItemBauble extends ItemMod implements IBauble, ICosmeticAttachable, IPhantomInkable
{
    private static final String TAG_HASHCODE = "playerHashcode";
    private static final String TAG_BAUBLE_UUID_MOST = "baubleUUIDMost";
    private static final String TAG_BAUBLE_UUID_LEAST = "baubleUUIDLeast";
    private static final String TAG_COSMETIC_ITEM = "cosmeticItem";
    private static final String TAG_PHANTOM_INK = "phantomInk";
    
    public ItemBauble(final String name) {
        super(name);
        this.func_77625_d(1);
    }
    
    @SubscribeEvent
    public static void onDeath(final LivingDeathEvent evt) {
        if (!evt.getEntityLiving().field_70170_p.field_72995_K && evt.getEntityLiving() instanceof EntityPlayer && !evt.getEntityLiving().field_70170_p.func_82736_K().func_82766_b("keepInventory") && !((EntityPlayer)evt.getEntityLiving()).func_175149_v()) {
            final IItemHandler inv = (IItemHandler)BaublesApi.getBaublesHandler((EntityPlayer)evt.getEntityLiving());
            for (int i = 0; i < inv.getSlots(); ++i) {
                final ItemStack stack = inv.getStackInSlot(i);
                if (!stack.func_190926_b() && stack.func_77973_b().getRegistryName().func_110624_b().equals("botania")) {
                    ((ItemBauble)stack.func_77973_b()).onUnequipped(stack, evt.getEntityLiving());
                }
            }
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!EntityDoppleganger.isTruePlayer((Entity)player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        final ItemStack toEquip = stack.func_77946_l();
        toEquip.func_190920_e(1);
        if (this.canEquip(toEquip, (EntityLivingBase)player)) {
            if (world.field_72995_K) {
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
            }
            final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
            for (int i = 0; i < baubles.getSlots(); ++i) {
                if (baubles.isItemValidForSlot(i, toEquip, (EntityLivingBase)player)) {
                    final ItemStack stackInSlot = baubles.getStackInSlot(i);
                    final IBauble baubleInSlot = (IBauble)stackInSlot.getCapability(BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null);
                    if (stackInSlot.func_190926_b() || baubleInSlot == null || baubleInSlot.canUnequip(stackInSlot, (EntityLivingBase)player)) {
                        baubles.setStackInSlot(i, ItemStack.field_190927_a);
                        baubles.setStackInSlot(i, toEquip);
                        ((IBauble)toEquip.func_77973_b()).onEquipped(toEquip, (EntityLivingBase)player);
                        stack.func_190918_g(1);
                        PlayerHelper.grantCriterion((EntityPlayerMP)player, new ResourceLocation("botania", "main/bauble_wear"), "code_triggered");
                        if (!stackInSlot.func_190926_b()) {
                            if (baubleInSlot != null) {
                                baubleInSlot.onUnequipped(stackInSlot, (EntityLivingBase)player);
                            }
                            if (stack.func_190926_b()) {
                                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stackInSlot);
                            }
                            ItemHandlerHelper.giveItemToPlayer(player, stackInSlot);
                        }
                        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
                    }
                }
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        if (GuiScreen.func_146272_n()) {
            this.addHiddenTooltip(par1ItemStack, world, stacks, flags);
        }
        else {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.shiftinfo", new Object[0]), stacks);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void addHiddenTooltip(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final String key = RenderHelper.getKeyDisplayString("Baubles Inventory");
        if (key != null) {
            this.addStringToTooltip(I18n.func_135052_a("botania.baubletooltip", new Object[] { key }), stacks);
        }
        final ItemStack cosmetic = this.getCosmeticItem(par1ItemStack);
        if (!cosmetic.func_190926_b()) {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.hasCosmetic", new Object[] { cosmetic.func_82833_r() }), stacks);
        }
        if (this.hasPhantomInk(par1ItemStack)) {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.hasPhantomInk", new Object[0]), stacks);
        }
    }
    
    void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    public boolean canEquip(final ItemStack stack, final EntityLivingBase player) {
        return true;
    }
    
    public boolean canUnequip(final ItemStack stack, final EntityLivingBase player) {
        return true;
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        if (getLastPlayerHashcode(stack) != player.hashCode()) {
            this.onEquippedOrLoadedIntoWorld(stack, player);
            setLastPlayerHashcode(stack, player.hashCode());
        }
    }
    
    public void onEquipped(final ItemStack stack, final EntityLivingBase player) {
        if (player != null) {
            if (!player.field_70170_p.field_72995_K) {
                player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.equipBauble, SoundCategory.PLAYERS, 0.1f, 1.3f);
                PlayerHelper.grantCriterion((EntityPlayerMP)player, new ResourceLocation("botania", "main/bauble_wear"), "code_triggered");
            }
            this.onEquippedOrLoadedIntoWorld(stack, player);
            setLastPlayerHashcode(stack, player.hashCode());
        }
    }
    
    public void onEquippedOrLoadedIntoWorld(final ItemStack stack, final EntityLivingBase player) {
    }
    
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
    }
    
    public ItemStack getCosmeticItem(final ItemStack stack) {
        final NBTTagCompound cmp = ItemNBTHelper.getCompound(stack, "cosmeticItem", true);
        if (cmp == null) {
            return ItemStack.field_190927_a;
        }
        return new ItemStack(cmp);
    }
    
    public void setCosmeticItem(final ItemStack stack, final ItemStack cosmetic) {
        NBTTagCompound cmp = new NBTTagCompound();
        if (!cosmetic.func_190926_b()) {
            cmp = cosmetic.func_77955_b(cmp);
        }
        ItemNBTHelper.setCompound(stack, "cosmeticItem", cmp);
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return !this.getContainerItem(stack).func_190926_b();
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack itemStack) {
        return this.getCosmeticItem(itemStack);
    }
    
    public static UUID getBaubleUUID(final ItemStack stack) {
        final long most = ItemNBTHelper.getLong(stack, "baubleUUIDMost", 0L);
        if (most == 0L) {
            final UUID uuid = UUID.randomUUID();
            ItemNBTHelper.setLong(stack, "baubleUUIDMost", uuid.getMostSignificantBits());
            ItemNBTHelper.setLong(stack, "baubleUUIDLeast", uuid.getLeastSignificantBits());
            return getBaubleUUID(stack);
        }
        final long least = ItemNBTHelper.getLong(stack, "baubleUUIDLeast", 0L);
        return new UUID(most, least);
    }
    
    public static int getLastPlayerHashcode(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "playerHashcode", 0);
    }
    
    public static void setLastPlayerHashcode(final ItemStack stack, final int hash) {
        ItemNBTHelper.setInt(stack, "playerHashcode", hash);
    }
    
    public boolean hasPhantomInk(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "phantomInk", false);
    }
    
    public void setPhantomInk(final ItemStack stack, final boolean ink) {
        ItemNBTHelper.setBoolean(stack, "phantomInk", ink);
    }
}
