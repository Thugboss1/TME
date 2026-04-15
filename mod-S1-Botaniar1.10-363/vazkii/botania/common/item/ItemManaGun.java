// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import java.util.Collection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import vazkii.botania.api.mana.ILens;
import vazkii.botania.api.mana.BurstProperties;
import vazkii.botania.common.entity.EntityManaBurst;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.common.advancements.UseItemSuccessTrigger;
import net.minecraft.entity.Entity;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.EnumActionResult;
import vazkii.botania.client.core.handler.ItemsRemainingRenderHandler;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemManaGun extends ItemMod implements IManaUsingItem
{
    private static final String TAG_LENS = "lens";
    private static final String TAG_CLIP = "clip";
    private static final String TAG_CLIP_POS = "clipPos";
    private static final int CLIP_SLOTS = 6;
    private static final int COOLDOWN = 30;
    
    public ItemManaGun() {
        super("manaGun");
        this.func_77656_e(30);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        int effCd = 30;
        final PotionEffect effect = player.func_70660_b(MobEffects.field_76422_e);
        if (effect != null) {
            effCd -= (effect.func_76458_c() + 1) * 8;
        }
        if (player.func_70093_af() && hasClip(stack)) {
            rotatePos(stack);
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187839_fV, SoundCategory.PLAYERS, 0.6f, (1.0f + (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.2f) * 0.7f);
            if (world.field_72995_K) {
                player.func_184609_a(hand);
            }
            final ItemStack lens = getLens(stack);
            ItemsRemainingRenderHandler.set(lens, -2);
            stack.func_77964_b(effCd);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        if (stack.func_77952_i() == 0) {
            final EntityManaBurst burst = this.getBurst(player, stack, true, hand);
            if (burst != null && ManaItemHandler.requestManaExact(stack, player, burst.getMana(), true)) {
                if (!world.field_72995_K) {
                    world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.manaBlaster, SoundCategory.PLAYERS, 0.6f, 1.0f);
                    world.func_72838_d((Entity)burst);
                    UseItemSuccessTrigger.INSTANCE.trigger((EntityPlayerMP)player, stack, (WorldServer)world, player.field_70165_t, player.field_70163_u, player.field_70161_v);
                }
                else {
                    player.func_184609_a(hand);
                    player.field_70159_w -= burst.field_70159_w * 0.1;
                    player.field_70181_x -= burst.field_70181_x * 0.3;
                    player.field_70179_y -= burst.field_70179_y * 0.1;
                }
                stack.func_77964_b(effCd);
            }
            else if (!world.field_72995_K) {
                world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187750_dc, SoundCategory.PLAYERS, 0.6f, (1.0f + (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.2f) * 0.7f);
            }
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    private boolean isSugoiKawaiiDesuNe(final ItemStack stack) {
        return stack.func_82833_r().equalsIgnoreCase("desu gun");
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return !getLens(stack).func_190926_b();
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack itemStack) {
        return getLens(itemStack);
    }
    
    @Nonnull
    public BurstProperties getBurstProps(final EntityPlayer player, final ItemStack stack, final boolean request, final EnumHand hand) {
        final int maxMana = 120;
        final int color = 2162464;
        final int ticksBeforeManaLoss = 60;
        final float manaLossPerTick = 4.0f;
        final float motionModifier = 5.0f;
        final float gravity = 0.0f;
        final BurstProperties props = new BurstProperties(maxMana, ticksBeforeManaLoss, manaLossPerTick, gravity, motionModifier, color);
        final ItemStack lens = getLens(stack);
        if (!lens.func_190926_b()) {
            ((ILens)lens.func_77973_b()).apply(lens, props);
        }
        return props;
    }
    
    public EntityManaBurst getBurst(final EntityPlayer player, final ItemStack stack, final boolean request, final EnumHand hand) {
        final EntityManaBurst burst = new EntityManaBurst(player, hand);
        final BurstProperties props = this.getBurstProps(player, stack, request, hand);
        burst.setSourceLens(getLens(stack));
        if (!request || ManaItemHandler.requestManaExact(stack, player, props.maxMana, false)) {
            burst.setColor(props.color);
            burst.setMana(props.maxMana);
            burst.setStartingMana(props.maxMana);
            burst.setMinManaLoss(props.ticksBeforeManaLoss);
            burst.setManaLossPerTick(props.manaLossPerTick);
            burst.setGravity(props.gravity);
            burst.setMotion(burst.field_70159_w * props.motionModifier, burst.field_70181_x * props.motionModifier, burst.field_70179_y * props.motionModifier);
            return burst;
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        final boolean clip = hasClip(par1ItemStack);
        if (clip && !GuiScreen.func_146272_n()) {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.shiftinfo", new Object[0]), stacks);
            return;
        }
        final ItemStack lens = getLens(par1ItemStack);
        if (!lens.func_190926_b()) {
            final List<String> tooltip = lens.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL);
            if (tooltip.size() > 1) {
                stacks.addAll(tooltip.subList(1, tooltip.size()));
            }
        }
        if (clip) {
            final int pos = getClipPos(par1ItemStack);
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.hasClip", new Object[0]), stacks);
            for (int i = 0; i < 6; ++i) {
                final TextFormatting formatting = (i == pos) ? TextFormatting.GREEN : TextFormatting.GRAY;
                final ItemStack lensAt = getLensAtPos(par1ItemStack, i);
                String name;
                if (lensAt.func_190926_b()) {
                    name = I18n.func_135052_a("botaniamisc.clipEmpty", new Object[0]);
                }
                else {
                    name = lensAt.func_82833_r();
                }
                this.addStringToTooltip(formatting + " - " + name, stacks);
            }
        }
    }
    
    private void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack par1ItemStack) {
        final ItemStack lens = getLens(par1ItemStack);
        return super.func_77653_i(par1ItemStack) + (lens.func_190926_b() ? "" : (" (" + TextFormatting.GREEN + lens.func_82833_r() + TextFormatting.RESET + ")"));
    }
    
    public static boolean hasClip(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "clip", false);
    }
    
    public static void setClip(final ItemStack stack, final boolean clip) {
        ItemNBTHelper.setBoolean(stack, "clip", clip);
    }
    
    public static int getClipPos(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "clipPos", 0);
    }
    
    public static void setClipPos(final ItemStack stack, final int pos) {
        ItemNBTHelper.setInt(stack, "clipPos", pos);
    }
    
    public static void rotatePos(final ItemStack stack) {
        final int currPos = getClipPos(stack);
        final boolean acceptEmpty = !getLensAtPos(stack, currPos).func_190926_b();
        final int[] slots = new int[5];
        int index = 0;
        for (int i = currPos + 1; i < 6; ++i, ++index) {
            slots[index] = i;
        }
        for (int i = 0; i < currPos; ++i, ++index) {
            slots[index] = i;
        }
        for (final int j : slots) {
            final ItemStack lensAt = getLensAtPos(stack, j);
            if (acceptEmpty || !lensAt.func_190926_b()) {
                setClipPos(stack, j);
                return;
            }
        }
    }
    
    public static ItemStack getLensAtPos(final ItemStack stack, final int pos) {
        final NBTTagCompound cmp = ItemNBTHelper.getCompound(stack, "lens" + pos, true);
        if (cmp != null) {
            return new ItemStack(cmp);
        }
        return ItemStack.field_190927_a;
    }
    
    public static void setLensAtPos(final ItemStack stack, final ItemStack lens, final int pos) {
        NBTTagCompound cmp = new NBTTagCompound();
        if (lens != null) {
            cmp = lens.func_77955_b(cmp);
        }
        ItemNBTHelper.setCompound(stack, "lens" + pos, cmp);
    }
    
    public static void setLens(final ItemStack stack, final ItemStack lens) {
        if (hasClip(stack)) {
            setLensAtPos(stack, lens, getClipPos(stack));
        }
        NBTTagCompound cmp = new NBTTagCompound();
        if (!lens.func_190926_b()) {
            cmp = lens.func_77955_b(cmp);
        }
        ItemNBTHelper.setCompound(stack, "lens", cmp);
    }
    
    public static ItemStack getLens(final ItemStack stack) {
        if (hasClip(stack)) {
            return getLensAtPos(stack, getClipPos(stack));
        }
        final NBTTagCompound cmp = ItemNBTHelper.getCompound(stack, "lens", true);
        if (cmp != null) {
            return new ItemStack(cmp);
        }
        return ItemStack.field_190927_a;
    }
    
    public static List<ItemStack> getAllLens(final ItemStack stack) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        for (int i = 0; i < 6; ++i) {
            ret.add(getLensAtPos(stack, i));
        }
        return ret;
    }
    
    public void func_77663_a(final ItemStack par1ItemStack, final World world, final Entity par3Entity, final int par4, final boolean par5) {
        if (par1ItemStack.func_77951_h()) {
            par1ItemStack.func_77964_b(par1ItemStack.func_77952_i() - 1);
        }
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)new ModelResourceLocation("botania:desuGunClip", "inventory"), (ResourceLocation)new ModelResourceLocation("botania:desuGun", "inventory"), (ResourceLocation)new ModelResourceLocation("botania:manaGunClip", "inventory"), (ResourceLocation)new ModelResourceLocation("botania:manaGun", "inventory") });
        ModelLoader.setCustomMeshDefinition((Item)this, stack -> {
            if (hasClip(stack) && this.isSugoiKawaiiDesuNe(stack)) {
                return new ModelResourceLocation("botania:desuGunClip", "inventory");
            }
            if (this.isSugoiKawaiiDesuNe(stack)) {
                return new ModelResourceLocation("botania:desuGun", "inventory");
            }
            if (hasClip(stack)) {
                return new ModelResourceLocation("botania:manaGunClip", "inventory");
            }
            return new ModelResourceLocation("botania:manaGun", "inventory");
        });
    }
}
