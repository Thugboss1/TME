// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import net.minecraftforge.common.util.EnumHelper;
import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import javax.annotation.Nonnull;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.EnumRarity;
import vazkii.botania.common.core.helper.ItemNBTHelper;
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
import javax.annotation.Nullable;
import com.meteor.extrabotany.common.entity.EntityItemUnbreakable;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.common.entity.EntityPhantomSword;
import vazkii.botania.common.item.equipment.tool.ToolCommons;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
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
import vazkii.botania.api.item.IRelic;
import net.minecraft.item.ItemSword;

public class ItemFirstFractal extends ItemSword implements IRelic, IModelReg, IManaUsingItem, IAdvancementRequired
{
    private static final int MANA_PER_DAMAGE = 160;
    private static final String TAG_SOULBIND_UUID = "soulbindUUID";
    public static Item.ToolMaterial toolMaterial;
    
    public ItemFirstFractal() {
        this("firstfractal");
    }
    
    public ItemFirstFractal(final String name) {
        super(ItemFirstFractal.toolMaterial);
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
    
    @SubscribeEvent
    public void attackEntity(final AttackEntityEvent evt) {
        if (!evt.getEntityPlayer().field_70170_p.field_72995_K) {
            this.trySpawnPhantomSword(evt.getEntityPlayer(), evt.getTarget());
        }
    }
    
    @SubscribeEvent
    public void leftClick(final PlayerInteractEvent.LeftClickEmpty event) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        if (!event.getItemStack().func_190926_b() && event.getItemStack().func_77973_b() == this) {
            this.trySpawnPhantomSword(event.getEntityPlayer(), null);
        }
    }
    
    @SubscribeEvent
    public void leftClick(final PlayerInteractEvent.LeftClickBlock event) {
        if (!event.getItemStack().func_190926_b() && event.getItemStack().func_77973_b() == this) {
            this.trySpawnPhantomSword(event.getEntityPlayer(), null);
        }
    }
    
    public void trySpawnPhantomSword(final EntityPlayer player, final Entity target) {
        if (!player.field_70170_p.field_72995_K && !player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() == this && player.func_184825_o(0.0f) == 1.0f) {
            for (int i = 0; i < 3; ++i) {
                final EntityPhantomSword sword = new EntityPhantomSword(player.field_70170_p, (EntityLivingBase)player, (target == null) ? ToolCommons.raytraceFromEntity(player.field_70170_p, (Entity)player, false, 80.0).func_178782_a().func_177982_a(0, 1, 0) : target.func_180425_c().func_177982_a(0, 1, 0));
                sword.setDelay(5 + 5 * i);
                player.field_70170_p.func_72838_d((Entity)sword);
                ToolCommons.damageItem(player.func_184614_ca(), 1, (EntityLivingBase)player, 160);
            }
            final EntityPhantomSword sword2 = new EntityPhantomSword(player.field_70170_p, (EntityLivingBase)player, (target == null) ? ToolCommons.raytraceFromEntity(player.field_70170_p, (Entity)player, false, 80.0).func_178782_a().func_177982_a(0, 1, 0) : target.func_180425_c().func_177982_a(0, 1, 0));
            sword2.setVariety(9);
            player.field_70170_p.func_72838_d((Entity)sword2);
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.terraBlade, SoundCategory.PLAYERS, 0.4f, 1.4f);
        }
    }
    
    @Nullable
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return (Entity)new EntityItemUnbreakable(world, location.field_70165_t, location.field_70163_u, location.field_70161_v, itemstack);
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
            attrib.put((Object)SharedMonsterAttributes.field_111263_d.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", 0.3, 1));
            attrib.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", 0.15, 1));
            attrib.put((Object)EntityPlayer.REACH_DISTANCE.func_111108_a(), (Object)new AttributeModifier(uuid, "Weapon modifier", 5.0, 0));
        }
        return attrib;
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item\\.", "item.extrabotany:");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public ResourceLocation getRequiredAdvancementId(final ItemStack stack) {
        return LibAdvancements.HERRSCHER_DEFEAT_ID;
    }
    
    static {
        ItemFirstFractal.toolMaterial = EnumHelper.addToolMaterial("B_FIRSTFRACTAL", 3, -1, 5.8f, 8.0f, 20);
    }
}
