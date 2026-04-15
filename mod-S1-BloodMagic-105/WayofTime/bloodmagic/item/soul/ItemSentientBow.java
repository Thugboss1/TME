// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.soul;

import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.entity.mob.EntitySentientSpecter;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.item.Item;
import net.minecraft.stats.StatList;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.Items;
import net.minecraft.item.ItemArrow;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.MathHelper;
import WayofTime.bloodmagic.entity.projectile.EntitySentientArrow;
import net.minecraft.potion.PotionType;
import net.minecraft.entity.projectile.EntityTippedArrow;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Locale;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import WayofTime.bloodmagic.soul.PlayerDemonWillHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import WayofTime.bloodmagic.iface.ISentientTool;
import WayofTime.bloodmagic.iface.IMultiWillTool;
import net.minecraft.item.ItemBow;

public class ItemSentientBow extends ItemBow implements IMultiWillTool, ISentientTool, IVariantProvider
{
    public static int[] soulBracket;
    public static double[] defaultDamageAdded;
    public static float[] velocityAdded;
    public static double[] soulDrainPerSwing;
    public static double[] soulDrop;
    public static double[] staticDrop;
    public static float soullessShotVelocity;
    
    public ItemSentientBow() {
        this.func_77655_b("bloodmagic.sentientBow");
        this.func_77637_a(BloodMagic.TAB_BM);
        this.func_185043_a(new ResourceLocation("pull"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, final World world, final EntityLivingBase entityIn) {
                if (entityIn == null) {
                    return 0.0f;
                }
                final ItemStack itemstack = entityIn.func_184607_cu();
                return (!itemstack.func_190926_b() && itemstack.func_77973_b() == RegistrarBloodMagicItems.SENTIENT_BOW) ? ((stack.func_77988_m() - entityIn.func_184605_cv()) / 20.0f) : 0.0f;
            }
        });
        this.func_185043_a(new ResourceLocation("pulling"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, final World world, final EntityLivingBase entityIn) {
                return (entityIn != null && entityIn.func_184587_cr() && entityIn.func_184607_cu() == stack) ? 1.0f : 0.0f;
            }
        });
        this.func_185043_a(new ResourceLocation("type"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, final World world, final EntityLivingBase entityIn) {
                return (float)((ItemSentientBow)RegistrarBloodMagicItems.SENTIENT_BOW).getCurrentType(stack).ordinal();
            }
        });
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return RegistrarBloodMagicItems.ITEM_DEMON_CRYSTAL == repair.func_77973_b() || super.func_82789_a(toRepair, repair);
    }
    
    public void recalculatePowers(final ItemStack stack, final World world, final EntityPlayer player) {
        final EnumDemonWillType type = PlayerDemonWillHandler.getLargestWillType(player);
        final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(type, player);
        this.recalculatePowers(stack, type, soulsRemaining);
    }
    
    public void recalculatePowers(final ItemStack stack, final EnumDemonWillType type, final double will) {
        this.setCurrentType(stack, (will > 0.0) ? type : EnumDemonWillType.DEFAULT);
        final int level = this.getLevel(will);
        final double drain = (level >= 0) ? ItemSentientBow.soulDrainPerSwing[level] : 0.0;
        this.setDrainOfActivatedBow(stack, drain);
        this.setStaticDropOfActivatedBow(stack, (level >= 0) ? ItemSentientBow.staticDrop[level] : 1.0);
        this.setDropOfActivatedBow(stack, (level >= 0) ? ItemSentientBow.soulDrop[level] : 0.0);
        this.setVelocityOfArrow(stack, (level >= 0) ? (3.0f + this.getVelocityModifier(type, level)) : ItemSentientBow.soullessShotVelocity);
        this.setDamageAdded(stack, (level >= 0) ? this.getDamageModifier(type, level) : 0.0);
    }
    
    private int getLevel(final double soulsRemaining) {
        int lvl = -1;
        for (int i = 0; i < ItemSentientBow.soulBracket.length; ++i) {
            if (soulsRemaining >= ItemSentientBow.soulBracket[i]) {
                lvl = i;
            }
        }
        return lvl;
    }
    
    public EnumDemonWillType getCurrentType(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        if (!tag.func_74764_b("demonWillType")) {
            return EnumDemonWillType.DEFAULT;
        }
        return EnumDemonWillType.valueOf(tag.func_74779_i("demonWillType").toUpperCase(Locale.ENGLISH));
    }
    
    public double getDamageModifier(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            case VENGEFUL: {
                return 0.0;
            }
            case DEFAULT:
            case CORROSIVE:
            case DESTRUCTIVE:
            case STEADFAST: {
                return ItemSentientBow.defaultDamageAdded[willBracket];
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public float getVelocityModifier(final EnumDemonWillType type, final int willBracket) {
        switch (type) {
            case VENGEFUL: {
                return ItemSentientBow.velocityAdded[willBracket];
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public void setDamageAdded(final ItemStack stack, final double damage) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("damage", damage);
    }
    
    public double getDamageAdded(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("damage");
    }
    
    public void setVelocityOfArrow(final ItemStack stack, final float velocity) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74776_a("velocity", velocity);
    }
    
    public float getVelocityOfArrow(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        if (tag.func_74764_b("velocity")) {
            return tag.func_74760_g("velocity");
        }
        return 3.0f;
    }
    
    public void setCurrentType(final ItemStack stack, final EnumDemonWillType type) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74778_a("demonWillType", type.toString());
    }
    
    public double getDrainOfActivatedBow(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordActiveDrain");
    }
    
    public void setDrainOfActivatedBow(final ItemStack stack, final double drain) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordActiveDrain", drain);
    }
    
    public double getStaticDropOfActivatedBow(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordStaticDrop");
    }
    
    public void setStaticDropOfActivatedBow(final ItemStack stack, final double drop) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordStaticDrop", drop);
    }
    
    public double getDropOfActivatedBow(final ItemStack stack) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74769_h("soulSwordDrop");
    }
    
    public void setDropOfActivatedBow(final ItemStack stack, final double drop) {
        NBTHelper.checkNBT(stack);
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74780_a("soulSwordDrop", drop);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        this.recalculatePowers(stack, world, player);
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"inventory");
    }
    
    public EntityTippedArrow getArrowEntity(final World world, final ItemStack stack, final EntityLivingBase target, final EntityLivingBase user, final float velocity) {
        final EnumDemonWillType type = this.getCurrentType(stack);
        final double amount = (user instanceof EntityPlayer) ? (this.getDropOfActivatedBow(stack) * world.field_73012_v.nextDouble() + this.getStaticDropOfActivatedBow(stack)) : 0.0;
        final float newArrowVelocity = velocity * this.getVelocityOfArrow(stack);
        final double soulsRemaining = (user instanceof EntityPlayer) ? PlayerDemonWillHandler.getTotalDemonWill(type, (EntityPlayer)user) : 0.0;
        final EntitySentientArrow entityArrow = new EntitySentientArrow(world, user, type, amount, this.getLevel(soulsRemaining), (PotionType)null);
        final double d0 = target.field_70165_t - user.field_70165_t;
        final double d2 = target.func_174813_aQ().field_72338_b + target.field_70131_O / 3.0f - entityArrow.field_70163_u;
        final double d3 = target.field_70161_v - user.field_70161_v;
        final double d4 = MathHelper.func_76133_a(d0 * d0 + d3 * d3);
        entityArrow.func_70186_c(d0, d2 + d4 * 0.05, d3, newArrowVelocity, 0.0f);
        if (newArrowVelocity == 0.0f) {
            world.func_184133_a((EntityPlayer)null, user.func_180425_c(), SoundEvents.field_187646_bt, SoundCategory.NEUTRAL, 0.4f, 1.0f);
            return null;
        }
        if (velocity == 1.0f) {
            entityArrow.func_70243_d(true);
        }
        final int j = EnchantmentHelper.func_77506_a(Enchantments.field_185309_u, stack);
        entityArrow.func_70239_b(entityArrow.func_70242_d() + this.getDamageAdded(stack) + ((j > 0) ? (j * 0.5 + 0.5) : 0.0));
        final int k = EnchantmentHelper.func_77506_a(Enchantments.field_185310_v, stack);
        if (k > 0) {
            entityArrow.func_70240_a(k);
        }
        if (EnchantmentHelper.func_77506_a(Enchantments.field_185311_w, stack) > 0) {
            entityArrow.func_70015_d(100);
        }
        entityArrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
        return entityArrow;
    }
    
    public EntitySentientArrow getDuplicateArrow(final ItemStack bowStack, final World world, final EntityPlayer player, final double reimburseMultiplier) {
        final EnumDemonWillType willType = this.getCurrentType(bowStack);
        final ItemStack arrow = this.getFiredArrow(player);
        final ItemArrow itemarrow = (ItemArrow)((arrow.func_77973_b() instanceof ItemArrow) ? arrow.func_77973_b() : Items.field_151032_g);
        final double reimburseAmount = (this.getDropOfActivatedBow(bowStack) * world.field_73012_v.nextDouble() + this.getStaticDropOfActivatedBow(bowStack)) * reimburseMultiplier;
        EntitySentientArrow entityArrow;
        if (itemarrow == Items.field_151032_g) {
            final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(willType, player);
            entityArrow = new EntitySentientArrow(world, (EntityLivingBase)player, willType, reimburseAmount, this.getLevel(soulsRemaining), (PotionType)null);
        }
        else if (itemarrow == Items.field_185167_i) {
            final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(willType, player);
            entityArrow = new EntitySentientArrow(world, (EntityLivingBase)player, willType, reimburseAmount, this.getLevel(soulsRemaining), arrow);
        }
        else if (itemarrow == Items.field_185166_h) {
            final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(willType, player);
            entityArrow = new EntitySentientArrow(world, (EntityLivingBase)player, willType, reimburseAmount, this.getLevel(soulsRemaining), new PotionType(new PotionEffect[] { new PotionEffect(MobEffects.field_188423_x, 200, 0) }));
        }
        else {
            final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(willType, player);
            entityArrow = new EntitySentientArrow(world, (EntityLivingBase)player, willType, reimburseAmount, this.getLevel(soulsRemaining), itemarrow.func_185052_a(world, bowStack, (EntityLivingBase)player));
        }
        player.func_71029_a(StatList.func_188057_b((Item)this));
        return entityArrow;
    }
    
    public void func_77615_a(final ItemStack stack, final World world, final EntityLivingBase entityLiving, final int timeLeft) {
        if (entityLiving instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entityLiving;
            final boolean flag = player.field_71075_bZ.field_75098_d || EnchantmentHelper.func_77506_a(Enchantments.field_185312_x, stack) > 0;
            ItemStack itemstack = this.getFiredArrow(player);
            int i = this.func_77626_a(stack) - timeLeft;
            i = ForgeEventFactory.onArrowLoose(stack, world, (EntityPlayer)entityLiving, i, itemstack != null || flag);
            if (i < 0) {
                return;
            }
            if (itemstack != null || flag) {
                if (itemstack == null) {
                    itemstack = new ItemStack(Items.field_151032_g);
                }
                final float arrowVelocity = func_185059_b(i);
                if (arrowVelocity >= 0.1) {
                    final boolean flag2 = flag && itemstack.func_77973_b() == Items.field_151032_g;
                    if (!world.field_72995_K) {
                        this.recalculatePowers(stack, world, player);
                        final EnumDemonWillType type = this.getCurrentType(stack);
                        final ItemArrow itemarrow = (ItemArrow)((itemstack.func_77973_b() instanceof ItemArrow) ? itemstack.func_77973_b() : Items.field_151032_g);
                        final double amount = this.getDropOfActivatedBow(stack) * world.field_73012_v.nextDouble() + this.getStaticDropOfActivatedBow(stack);
                        final float newArrowVelocity = arrowVelocity * this.getVelocityOfArrow(stack);
                        EntityArrow entityArrow;
                        if (this.getLevel(PlayerDemonWillHandler.getTotalDemonWill(type, player)) <= 0) {
                            entityArrow = itemarrow.func_185052_a(world, itemstack, entityLiving);
                        }
                        else if (itemarrow == Items.field_151032_g) {
                            final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(type, player);
                            entityArrow = (EntityArrow)new EntitySentientArrow(world, entityLiving, type, amount, this.getLevel(soulsRemaining), (PotionType)null);
                        }
                        else if (itemarrow == Items.field_185167_i) {
                            final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(type, player);
                            entityArrow = (EntityArrow)new EntitySentientArrow(world, entityLiving, type, amount, this.getLevel(soulsRemaining), itemstack);
                        }
                        else if (itemarrow == Items.field_185166_h) {
                            final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(type, player);
                            entityArrow = (EntityArrow)new EntitySentientArrow(world, entityLiving, type, amount, this.getLevel(soulsRemaining), new PotionType(new PotionEffect[] { new PotionEffect(MobEffects.field_188423_x, 200, 0) }));
                        }
                        else {
                            final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(type, player);
                            entityArrow = (EntityArrow)new EntitySentientArrow(world, entityLiving, type, amount, this.getLevel(soulsRemaining), itemarrow.func_185052_a(world, stack, entityLiving));
                        }
                        entityArrow.func_184547_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, newArrowVelocity, 1.0f);
                        if (Float.compare(this.getVelocityOfArrow(stack), ItemSentientBow.soullessShotVelocity) < Float.MIN_NORMAL) {
                            world.func_184133_a((EntityPlayer)null, player.func_180425_c(), SoundEvents.field_187646_bt, SoundCategory.NEUTRAL, 0.4f, 1.0f);
                        }
                        if (arrowVelocity == 1.0f) {
                            entityArrow.func_70243_d(true);
                        }
                        final int j = EnchantmentHelper.func_77506_a(Enchantments.field_185309_u, stack);
                        entityArrow.func_70239_b(entityArrow.func_70242_d() + this.getDamageAdded(stack) + ((j > 0) ? (j * 0.5 + 0.5) : 0.0));
                        final int k = EnchantmentHelper.func_77506_a(Enchantments.field_185310_v, stack);
                        if (k > 0) {
                            entityArrow.func_70240_a(k);
                        }
                        if (EnchantmentHelper.func_77506_a(Enchantments.field_185311_w, stack) > 0) {
                            entityArrow.func_70015_d(100);
                        }
                        stack.func_77972_a(1, (EntityLivingBase)player);
                        if (flag2) {
                            entityArrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
                        }
                        world.func_72838_d((Entity)entityArrow);
                    }
                    world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.NEUTRAL, 1.0f, 1.0f / (ItemSentientBow.field_77697_d.nextFloat() * 0.4f + 1.2f) + arrowVelocity * 0.5f);
                    if (!flag2) {
                        itemstack.func_190918_g(1);
                        if (itemstack.func_190926_b()) {
                            player.field_71071_by.func_184437_d(itemstack);
                        }
                    }
                    player.func_71029_a(StatList.func_188057_b((Item)this));
                }
            }
        }
    }
    
    protected ItemStack getFiredArrow(final EntityPlayer player) {
        if (this.func_185058_h_(player.func_184586_b(EnumHand.OFF_HAND))) {
            return player.func_184586_b(EnumHand.OFF_HAND);
        }
        if (this.func_185058_h_(player.func_184586_b(EnumHand.MAIN_HAND))) {
            return player.func_184586_b(EnumHand.MAIN_HAND);
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack itemstack = player.field_71071_by.func_70301_a(i);
            if (this.func_185058_h_(itemstack)) {
                return itemstack;
            }
        }
        return null;
    }
    
    public boolean spawnSentientEntityOnDrop(final ItemStack droppedStack, final EntityPlayer player) {
        final World world = player.func_130014_f_();
        if (world.field_72995_K) {
            return false;
        }
        this.recalculatePowers(droppedStack, world, player);
        final EnumDemonWillType type = this.getCurrentType(droppedStack);
        final double soulsRemaining = PlayerDemonWillHandler.getTotalDemonWill(type, player);
        if (soulsRemaining < 1024.0) {
            return false;
        }
        PlayerDemonWillHandler.consumeDemonWill(type, player, 100.0);
        final EntitySentientSpecter specterEntity = new EntitySentientSpecter(world);
        specterEntity.func_70107_b(player.field_70165_t, player.field_70163_u, player.field_70161_v);
        world.func_72838_d((Entity)specterEntity);
        specterEntity.func_184201_a(EntityEquipmentSlot.MAINHAND, droppedStack.func_77946_l());
        specterEntity.setType(this.getCurrentType(droppedStack));
        specterEntity.setOwner(player);
        specterEntity.setTamed(true);
        return true;
    }
    
    static {
        ItemSentientBow.soulBracket = new int[] { 16, 60, 200, 400, 1000, 2000, 4000 };
        ItemSentientBow.defaultDamageAdded = new double[] { 0.25, 0.5, 0.75, 1.0, 1.25, 1.5, 1.75 };
        ItemSentientBow.velocityAdded = new float[] { 0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 1.75f };
        ItemSentientBow.soulDrainPerSwing = new double[] { 0.05, 0.1, 0.2, 0.4, 0.75, 1.0, 1.5 };
        ItemSentientBow.soulDrop = new double[] { 2.0, 4.0, 7.0, 10.0, 13.0, 16.0, 24.0 };
        ItemSentientBow.staticDrop = new double[] { 1.0, 1.0, 2.0, 3.0, 3.0, 3.0, 4.0 };
        ItemSentientBow.soullessShotVelocity = 2.5f;
    }
}
