// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.core.handler;

import baubles.api.BaublesApi;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import com.meteor.extrabotany.common.core.handler.PersistentVariableHandler;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import net.minecraft.entity.Entity;
import com.meteor.extrabotany.client.particle.ParticleCloudPattern;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "extrabotany")
public class ContributorHandler
{
    public static final String TAG_PLAYER_HAS_GIFT = "contributorspawnedgift";
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public static void onClientTick(final TickEvent.ClientTickEvent event) {
        if (Minecraft.func_71410_x().field_71439_g != null && Minecraft.func_71410_x().field_71439_g.field_70170_p != null && !Minecraft.func_71410_x().func_147113_T() && Minecraft.func_71410_x().field_71439_g.field_70170_p.func_82737_E() % 11L == 0L) {
            final BlockPos pos = new BlockPos(Minecraft.func_71410_x().field_71439_g.field_70165_t, Minecraft.func_71410_x().field_71439_g.field_70163_u, Minecraft.func_71410_x().field_71439_g.field_70161_v);
            Minecraft.func_71410_x().field_71439_g.field_70170_p.func_175647_a((Class)EntityPlayer.class, new AxisAlignedBB(pos.func_177982_a(32, 32, 32), pos.func_177982_a(-32, -32, -32)), input -> BaublesApi.isBaubleEquipped(input, ModItems.mask) == -1 && (PersistentVariableHandler.contributors.contains(input.func_146103_bH().getName()) || PersistentVariableHandler.contributorsuuid.contains(input.func_110124_au().toString()))).forEach(living -> Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new ParticleCloudPattern((Entity)living)));
        }
    }
    
    @SubscribeEvent
    public static void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        final NBTTagCompound playerData = event.player.getEntityData();
        final NBTTagCompound data = getTagSafe(playerData, "PlayerPersisted");
        if (!PersistentVariableHandler.contributors.contains(event.player.func_146103_bH().getName())) {
            return;
        }
        if (!data.func_74767_n("contributorspawnedgift")) {
            ItemHandlerHelper.giveItemToPlayer(event.player, new ItemStack(ModItems.material, 1, 10));
            data.func_74757_a("contributorspawnedgift", true);
            playerData.func_74782_a("PlayerPersisted", (NBTBase)data);
        }
    }
    
    public static NBTTagCompound getTagSafe(final NBTTagCompound tag, final String key) {
        if (tag == null) {
            return new NBTTagCompound();
        }
        return tag.func_74775_l(key);
    }
}
