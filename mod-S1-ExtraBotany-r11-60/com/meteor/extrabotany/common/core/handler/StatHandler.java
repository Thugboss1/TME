// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.handler;

import net.minecraft.advancements.AdvancementProgress;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.advancements.AdvancementManager;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.advancements.Advancement;
import com.meteor.extrabotany.common.block.ModBlocks;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import com.meteor.extrabotany.common.lib.LibAdvancements;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableSet;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "extrabotany")
public class StatHandler
{
    public static final ImmutableSet<ResourceLocation> advancements;
    
    @SubscribeEvent
    public static void onAchievement(final AdvancementEvent event) {
        final EntityPlayerMP player = (EntityPlayerMP)event.getEntityPlayer();
        final Advancement advancement = event.getAdvancement();
        if (!player.func_192039_O().func_192747_a(advancement).func_192105_a()) {
            return;
        }
        final ResourceLocation id = advancement.func_192067_g();
        if (!"extrabotany".equals(id.func_110624_b())) {
            return;
        }
        if (LibAdvancements.MANA_DRIVER_RING_ID.equals((Object)id)) {
            dropItem(player, new ItemStack(ModItems.manadriverring));
        }
        else if (LibAdvancements.MAGIC_FINGER_GET_ID.equals((Object)id)) {
            dropItem(player, new ItemStack(ModItems.magicfinger));
        }
        else if (LibAdvancements.JINGWEI_FEATHER_ID.equals((Object)id)) {
            dropItem(player, new ItemStack(ModItems.jingweifeather));
        }
        else if (LibAdvancements.HERRSCHER_DEFEAT_ID.equals((Object)id)) {
            dropItem(player, new ItemStack(ModItems.mask, 1, 8));
        }
        else if (LibAdvancements.ENDGAME_GOAL_ID.equals((Object)id)) {
            dropItem(player, new ItemStack(ModItems.mask, 1, 9));
            dropItem(player, new ItemStack(ModItems.gaiarecord));
            dropItem(player, new ItemStack(ModItems.herrscherrecord));
        }
        else if (LibAdvancements.ALL_STATS_ID.equals((Object)id)) {
            dropItem(player, new ItemStack(ModBlocks.trophy));
        }
    }
    
    @SubscribeEvent
    public static void checkAdvancements(final AdvancementEvent event) {
        final EntityPlayerMP player = (EntityPlayerMP)event.getEntityPlayer();
        final Advancement advancement = event.getAdvancement();
        if (!player.func_192039_O().func_192747_a(advancement).func_192105_a()) {
            return;
        }
        final ResourceLocation id = advancement.func_192067_g();
        if (!"extrabotany".equals(id.func_110624_b())) {
            return;
        }
        final int amount = statsAmount((EntityPlayer)player);
        if (amount == StatHandler.advancements.size()) {
            if (!LibAdvancements.ALL_STATS_ID.equals((Object)id)) {
                ExtraBotanyAPI.unlockAdvancement((EntityPlayer)player, LibAdvancements.ALL_STATS_ID);
            }
        }
        else if (amount >= 18) {
            if (!LibAdvancements.JINGWEI_FEATHER_ID.equals((Object)id)) {
                ExtraBotanyAPI.unlockAdvancement((EntityPlayer)player, LibAdvancements.JINGWEI_FEATHER_ID);
            }
        }
        else if (amount >= 12) {
            if (!LibAdvancements.MAGIC_FINGER_GET_ID.equals((Object)id)) {
                ExtraBotanyAPI.unlockAdvancement((EntityPlayer)player, LibAdvancements.MAGIC_FINGER_GET_ID);
            }
        }
        else if (amount >= 6 && !LibAdvancements.MANA_DRIVER_RING_ID.equals((Object)id)) {
            ExtraBotanyAPI.unlockAdvancement((EntityPlayer)player, LibAdvancements.MANA_DRIVER_RING_ID);
        }
    }
    
    public static int statsAmount(final EntityPlayer player) {
        return (int)StatHandler.advancements.stream().filter(advancement -> hasStat(player, advancement)).count();
    }
    
    public static boolean hasStat(final EntityPlayer player, final ResourceLocation id) {
        if (player instanceof EntityPlayerMP) {
            final EntityPlayerMP playerMP = (EntityPlayerMP)player;
            final AdvancementManager manager = playerMP.func_71121_q().func_191952_z();
            final Advancement advancement = manager.func_192778_a(id);
            final boolean stat = hasStat(player, advancement);
            return stat;
        }
        return false;
    }
    
    public static boolean hasStat(final EntityPlayer player, final Advancement advancement) {
        return player != null && advancement != null && ((EntityPlayerMP)player).func_192039_O().func_192747_a(advancement).func_192105_a();
    }
    
    public static void dropItem(final EntityPlayerMP player, final ItemStack itemStack) {
        if (!itemStack.func_190926_b()) {
            final EntityItem entityItem = player.func_70099_a(itemStack, 0.0f);
            if (entityItem != null) {
                entityItem.func_174868_q();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static Advancement getSideAdvancement(final ResourceLocation id) {
        return Minecraft.func_71410_x().field_71439_g.field_71174_a.func_191982_f().func_194229_a().func_192084_a(id);
    }
    
    @SideOnly(Side.CLIENT)
    public static boolean hasAdvancement(final ResourceLocation id) {
        final AdvancementProgress progress = Minecraft.func_71410_x().field_71439_g.field_71174_a.func_191982_f().field_192803_d.get(getSideAdvancement(id));
        return progress != null && progress.func_192105_a();
    }
    
    static {
        advancements = ImmutableSet.of((Object)LibAdvancements.ANNOYING_DOG_SUMMON_ID, (Object)LibAdvancements.BLOODY_ENCHANTRESS_USE_ID, (Object)LibAdvancements.CAMERA_CRAFT_ID, (Object)LibAdvancements.FAIL_NAUGHT_CRAFT_ID, (Object)LibAdvancements.FRAGMENT_FORGE_ID, (Object)LibAdvancements.GAIA_DEFEAT_ID, (Object[])new ResourceLocation[] { LibAdvancements.KING_GARDEN_USE_ID, LibAdvancements.LANDMINE_ACTIVE_ID, LibAdvancements.MANA_BUFFER_CRAFT_ID, LibAdvancements.MANA_LINKIUM_USE_ID, LibAdvancements.MANA_READER_CRAFT_ID, LibAdvancements.MASTER_MANA_RING_FILL_ID, LibAdvancements.MASTER_MANA_RING_CRAFT_ID, LibAdvancements.MUSIC_ALL_ID, LibAdvancements.NATURE_ORB_CRAFT_ID, LibAdvancements.NEW_KNOWLEDGE_UNLOCK_ID, LibAdvancements.NIGHTMARE_FUEL_EATING_ID, LibAdvancements.PEDESTAL_CRAFT_ID, LibAdvancements.POS_BINDER_CRAFT_ID, LibAdvancements.RELICSHIELD_CRAFT_ID, LibAdvancements.STARDUST_LOTUS_TELEPORT_ID, LibAdvancements.TINKLE_USE_ID, LibAdvancements.ULTIMATE_HAMMER_CRAFT_ID, LibAdvancements.ULTIMATE_HAMMER_UPGRADE_ID, LibAdvancements.ARMORSET_COMBAT_ID, LibAdvancements.ARMORSET_COS_ID, LibAdvancements.ARMORSET_SW_ID, LibAdvancements.ARMORSET_GS_ID, LibAdvancements.INFINITE_WINE_ID, LibAdvancements.EXCALIBUR_ID, LibAdvancements.BUDDHIST_RELICS_ID, LibAdvancements.LUCKY_DRAW_ID, LibAdvancements.SPEAR_SUBSPACE_ID, LibAdvancements.HERRSCHER_DEFEAT_ID, LibAdvancements.ENDGAME_GOAL_ID, LibAdvancements.JINGWEI_FEATHER_ID, LibAdvancements.ONE_PUNCHMAN_ID, LibAdvancements.BOTTLE_SET_ID, LibAdvancements.RING_SET_ID, LibAdvancements.CORE_GOD_ID, LibAdvancements.MANA_DRIVER_RING_ID, LibAdvancements.MAGIC_FINGER_GET_ID });
    }
}
