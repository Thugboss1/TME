// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import net.minecraftforge.common.util.EnumHelper;
import com.meteor.extrabotany.common.lib.LibAdvancements;
import vazkii.botania.common.item.ModItems;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Iterator;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.monster.IMob;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import com.meteor.extrabotany.common.entity.gaia.EntityVoidHerrscher;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import javax.annotation.Nonnull;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.EnumRarity;
import java.util.UUID;
import vazkii.botania.common.item.relic.ItemRelic;
import vazkii.botania.common.advancements.RelicBindTrigger;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.meteor.extrabotany.common.core.network.AbstractPacket;
import com.meteor.extrabotany.common.core.network.ExtraBotanyNetwork;
import com.meteor.extrabotany.common.core.network.PacketLeftClick;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import javax.annotation.Nullable;
import com.meteor.extrabotany.common.entity.EntityItemUnbreakable;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.EnumHand;
import vazkii.botania.common.entity.EntityManaBurst;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import java.util.List;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import com.meteor.extrabotany.ExtraBotanyCreativeTab;
import net.minecraft.item.Item;
import com.meteor.extrabotany.api.item.IAdvancementRequired;
import vazkii.botania.api.mana.IManaUsingItem;
import com.meteor.extrabotany.client.render.IModelReg;
import vazkii.botania.api.mana.ILensEffect;
import vazkii.botania.api.item.IRelic;
import net.minecraft.item.ItemSword;

public class ItemExcaliber extends ItemSword implements IRelic, ILensEffect, IModelReg, IManaUsingItem, IAdvancementRequired
{
    private static final String TAG_ATTACKER_USERNAME = "attackerUsername";
    private static final String TAG_HOME_ID = "homeID";
    private static final String TAG_SOULBIND_UUID = "soulbindUUID";
    private static final int MANA_PER_DAMAGE = 160;
    public static Item.ToolMaterial toolMaterial;
    
    public ItemExcaliber() {
        this("excaliber");
    }
    
    public ItemExcaliber(final String name) {
        super(ItemExcaliber.toolMaterial);
        this.func_77637_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("extrabotany", name));
        this.func_77655_b(name);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    private static void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    public static DamageSource damageSource() {
        return new DamageSource("botania-relic");
    }
    
    public static EntityManaBurst getBurst(final EntityPlayer player, final ItemStack stack) {
        final EntityManaBurst burst = new EntityManaBurst(player, EnumHand.MAIN_HAND);
        final float motionModifier = 9.0f;
        burst.setColor(16776992);
        burst.setMana(160);
        burst.setStartingMana(160);
        burst.setMinManaLoss(40);
        burst.setManaLossPerTick(4.0f);
        burst.setGravity(0.0f);
        burst.setMotion(burst.field_70159_w * motionModifier, burst.field_70181_x * motionModifier, burst.field_70179_y * motionModifier);
        final ItemStack lens = stack.func_77946_l();
        ItemNBTHelper.setString(lens, "attackerUsername", player.func_70005_c_());
        burst.setSourceLens(lens);
        return burst;
    }
    
    @Nullable
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityItemUnbreakable(world, location.field_70165_t, location.field_70163_u, location.field_70161_v, itemstack);
    }
    
    @SubscribeEvent
    public void leftClick(final PlayerInteractEvent.LeftClickEmpty evt) {
        if (!evt.getItemStack().func_190926_b() && evt.getItemStack().func_77973_b() == this) {
            ExtraBotanyNetwork.sendToServer(new PacketLeftClick());
        }
    }
    
    @SubscribeEvent
    public void attackEntity(final AttackEntityEvent evt) {
        if (!evt.getEntityPlayer().field_70170_p.field_72995_K) {
            this.trySpawnBurst(evt.getEntityPlayer());
        }
    }
    
    public void trySpawnBurst(final EntityPlayer player) {
        if (!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() == this && player.func_184825_o(0.0f) == 1.0f) {
            final EntityManaBurst burst = getBurst(player, player.func_184614_ca());
            player.field_70170_p.func_72838_d((Entity)burst);
            ToolCommons.damageItem(player.func_184614_ca(), 1, (EntityLivingBase)player, 160);
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.terraBlade, SoundCategory.PLAYERS, 0.4f, 1.4f);
        }
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean selected) {
        if (!world.field_72995_K && entity instanceof EntityPlayer) {
            this.updateRelic(stack, (EntityPlayer)entity);
        }
        if (!world.field_72995_K && entity instanceof EntityPlayer && stack.func_77952_i() > 0 && ManaItemHandler.requestManaExactForTool(stack, (EntityPlayer)entity, this.getManaPerDamage() * 2, true)) {
            stack.func_77964_b(stack.func_77952_i() - 1);
        }
    }
    
    public boolean func_77616_k(final ItemStack stack) {
        return true;
    }
    
    public int getManaPerDamage() {
        return 160;
    }
    
    public boolean usesMana(final ItemStack stack) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flags) {
        this.addBindInfo(tooltip, stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void addBindInfo(final List<String> list, final ItemStack stack) {
        if (GuiScreen.func_146272_n()) {
            if (!this.hasUUID(stack)) {
                addStringToTooltip(I18n.func_135052_a("botaniamisc.relicUnbound", new Object[0]), list);
            }
            else if (!this.getSoulbindUUID(stack).equals(Minecraft.func_71410_x().field_71439_g.func_110124_au())) {
                addStringToTooltip(I18n.func_135052_a("botaniamisc.notYourSagittarius", new Object[0]), list);
            }
            else {
                addStringToTooltip(I18n.func_135052_a("botaniamisc.relicSoulbound", new Object[] { Minecraft.func_71410_x().field_71439_g.func_70005_c_() }), list);
            }
        }
        else {
            addStringToTooltip(I18n.func_135052_a("botaniamisc.shiftinfo", new Object[0]), list);
        }
    }
    
    public boolean shouldDamageWrongPlayer() {
        return true;
    }
    
    public int getEntityLifespan(final ItemStack itemStack, final World world) {
        return Integer.MAX_VALUE;
    }
    
    public void updateRelic(final ItemStack stack, final EntityPlayer player) {
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IRelic)) {
            return;
        }
        boolean rightPlayer = true;
        if (!this.hasUUID(stack)) {
            this.bindToUUID(player.func_110124_au(), stack);
            if (player instanceof EntityPlayerMP) {
                RelicBindTrigger.INSTANCE.trigger((EntityPlayerMP)player, stack);
            }
        }
        else if (!this.getSoulbindUUID(stack).equals(player.func_110124_au())) {
            rightPlayer = false;
        }
        if (!rightPlayer && player.field_70173_aa % 10 == 0 && (!(stack.func_77973_b() instanceof ItemRelic) || ((ItemRelic)stack.func_77973_b()).shouldDamageWrongPlayer())) {
            player.func_70097_a(damageSource(), 2.0f);
        }
    }
    
    public boolean isRightPlayer(final EntityPlayer player, final ItemStack stack) {
        return this.hasUUID(stack) && this.getSoulbindUUID(stack).equals(player.func_110124_au());
    }
    
    public void bindToUUID(final UUID uuid, final ItemStack stack) {
        ItemNBTHelper.setString(stack, "soulbindUUID", uuid.toString());
    }
    
    public UUID getSoulbindUUID(final ItemStack stack) {
        if (ItemNBTHelper.verifyExistance(stack, "soulbindUUID")) {
            try {
                return UUID.fromString(ItemNBTHelper.getString(stack, "soulbindUUID", ""));
            }
            catch (final IllegalArgumentException ex) {
                ItemNBTHelper.removeEntry(stack, "soulbindUUID");
            }
        }
        return null;
    }
    
    public boolean hasUUID(final ItemStack stack) {
        return this.getSoulbindUUID(stack) != null;
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack stack) {
        return BotaniaAPI.rarityRelic;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final Multimap<String, AttributeModifier> attrib = (Multimap<String, AttributeModifier>)super.getAttributeModifiers(slot, stack);
        final UUID uuid = new UUID((this.func_77658_a() + slot).hashCode(), 0L);
        if (slot == EntityEquipmentSlot.MAINHAND) {
            attrib.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", 2.0, 0));
            attrib.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", 0.3, 1));
        }
        return attrib;
    }
    
    public void apply(final ItemStack stack, final BurstProperties props) {
    }
    
    public void updateBurst(final IManaBurst burst, final ItemStack stack) {
        final EntityThrowable entity = (EntityThrowable)burst;
        if (!entity.field_70170_p.field_72995_K && burst.getFakePlayerContainer() == null) {
            return;
        }
        final String attacker = ItemNBTHelper.getString(burst.getSourceLens(), "attackerUsername", "");
        final EntityPlayer player = entity.field_70170_p.func_72924_a(attacker);
        final AxisAlignedBB axis = new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70142_S, entity.field_70137_T, entity.field_70136_U).func_186662_g(1.0);
        if (burst.getColor() == 16756480 || burst.getColor() == 16766720) {
            final AxisAlignedBB axis2 = new AxisAlignedBB(entity.field_70165_t - 1.2999999523162842, entity.field_70163_u - 1.2999999523162842, entity.field_70161_v - 1.2999999523162842, entity.field_70142_S + 1.2999999523162842, entity.field_70137_T + 1.2999999523162842, entity.field_70136_U + 1.2999999523162842);
            if (burst.getColor() == 16766720) {
                axis2.func_186662_g(2.200000047683716);
            }
            final List<EntityLivingBase> entities = entity.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis2);
            for (final EntityLivingBase living : entities) {
                if (living instanceof EntityPlayer && (living.func_70005_c_().equals(attacker) || (FMLCommonHandler.instance().getMinecraftServerInstance() != null && !FMLCommonHandler.instance().getMinecraftServerInstance().func_71219_W())) && burst.getColor() == 16756480) {
                    continue;
                }
                if (burst.getColor() == 16766720 && living instanceof EntityVoidHerrscher) {
                    continue;
                }
                if (entity.func_184222_aU() && entity.field_70173_aa % 10 == 0 && player != null && !entity.field_70170_p.field_72995_K) {
                    ExtraBotanyAPI.dealTrueDamage((EntityLivingBase)player, living, (burst.getColor() == 16766720) ? 1.4f : 0.22f);
                }
                if (living.field_70172_ad != 0 || burst.isFake()) {
                    continue;
                }
                if (!entity.field_70170_p.field_72995_K && burst.getFakePlayerContainer() != null && burst.getFakePlayerContainer().cantAttack((Entity)living)) {
                    continue;
                }
                living.func_70097_a(ItemRelic.damageSource(), (burst.getColor() == 16766720) ? 10.0f : (living.func_184222_aU() ? 16.0f : 22.0f));
                if (!entity.field_70170_p.field_72995_K) {
                    ExtraBotanyAPI.dealTrueDamage(living, living, (burst.getColor() == 16766720) ? 4.0f : (living.func_184222_aU() ? 7.0f : 9.0f));
                }
                living.field_70172_ad = 10;
                burst.setFake(true);
            }
            return;
        }
        int homeID = ItemNBTHelper.getInt(stack, "homeID", -1);
        if (homeID == -1) {
            final AxisAlignedBB axis3 = new AxisAlignedBB(entity.field_70165_t - 5.0, entity.field_70163_u - 5.0, entity.field_70161_v - 5.0, entity.field_70142_S + 5.0, entity.field_70137_T + 5.0, entity.field_70136_U + 5.0);
            final List<EntityLivingBase> entities2 = entity.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis3);
            for (final EntityLivingBase living2 : entities2) {
                if (!(living2 instanceof EntityPlayer) && living2 instanceof IMob) {
                    if (living2.field_70737_aN != 0) {
                        continue;
                    }
                    homeID = living2.func_145782_y();
                    ItemNBTHelper.setInt(stack, "homeID", homeID);
                    break;
                }
            }
        }
        final List<EntityLivingBase> entities = entity.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
        if (homeID != -1) {
            final Entity home = entity.field_70170_p.func_73045_a(homeID);
            if (home != null) {
                final Vector3 vecEntity = Vector3.fromEntityCenter(home);
                final Vector3 vecThis = Vector3.fromEntityCenter((Entity)entity);
                final Vector3 vecMotion = vecEntity.subtract(vecThis);
                final Vector3 vecCurrentMotion = new Vector3(entity.field_70159_w, entity.field_70181_x, entity.field_70179_y);
                vecMotion.normalize().multiply(vecCurrentMotion.mag());
                burst.setMotion(vecMotion.x, vecMotion.y, vecMotion.z);
            }
        }
        for (final EntityLivingBase living : entities) {
            if (living instanceof EntityPlayer) {
                if (living.func_70005_c_().equals(attacker)) {
                    continue;
                }
                if (FMLCommonHandler.instance().getMinecraftServerInstance() != null && !FMLCommonHandler.instance().getMinecraftServerInstance().func_71219_W()) {
                    continue;
                }
            }
            if (living.func_70089_S()) {
                final int cost = 53;
                final int mana = burst.getMana();
                if (mana < cost) {
                    continue;
                }
                burst.setMana(mana - cost);
                final float damage = BotaniaAPI.terrasteelToolMaterial.func_78000_c() + 3.0f;
                if (!burst.isFake() && !entity.field_70170_p.field_72995_K) {
                    living.func_70097_a((player == null) ? ItemRelic.damageSource() : DamageSource.func_76365_a(player), damage);
                    ExtraBotanyAPI.dealTrueDamage((EntityLivingBase)player, living, 3.0f);
                    entity.func_70106_y();
                    break;
                }
                continue;
            }
        }
    }
    
    public boolean doParticles(final IManaBurst burst, final ItemStack stack) {
        return true;
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item\\.", "item.extrabotany:");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public boolean collideBurst(final IManaBurst burst, final RayTraceResult arg1, final boolean arg2, final boolean dead, final ItemStack arg4) {
        final EntityThrowable entity = (EntityThrowable)burst;
        if (burst.getColor() == 16756480) {
            entity.func_130014_f_().func_175688_a(EnumParticleTypes.EXPLOSION_HUGE, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 1.0, 0.0, 0.0, new int[0]);
        }
        return dead;
    }
    
    public boolean func_82789_a(final ItemStack par1ItemStack, @Nonnull final ItemStack par2ItemStack) {
        return (par2ItemStack.func_77973_b() == ModItems.manaResource && par2ItemStack.func_77952_i() == 4) || super.func_82789_a(par1ItemStack, par2ItemStack);
    }
    
    public ResourceLocation getRequiredAdvancementId(final ItemStack stack) {
        return LibAdvancements.GAIA_DEFEAT_ID;
    }
    
    static {
        ItemExcaliber.toolMaterial = EnumHelper.addToolMaterial("B_EXCALIBER", 3, -1, 6.2f, 6.0f, 40);
    }
}
