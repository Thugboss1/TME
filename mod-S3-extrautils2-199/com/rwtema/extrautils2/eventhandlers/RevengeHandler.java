// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.server.MinecraftServer;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.common.MinecraftForge;

public class RevengeHandler
{
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new RevengeHandler());
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onLivingDeath(final LivingDeathEvent event) {
        if (event.isCanceled()) {
            return;
        }
        final Entity victim = event.getEntity();
        final World worldObj = victim.field_70170_p;
        if (worldObj == null || worldObj.field_72995_K) {
            return;
        }
        if (!worldObj.func_82736_K().func_82766_b("showDeathMessages")) {
            return;
        }
        final Entity attacker = event.getSource().func_76346_g();
        if (!(attacker instanceof EntityLivingBase)) {
            return;
        }
        final boolean attackerIsPlayer = attacker instanceof EntityPlayerMP;
        final boolean victimIsPlayer = victim instanceof EntityPlayerMP;
        if (victimIsPlayer || attackerIsPlayer) {
            if (!attackerIsPlayer) {
                final NBTTagCompound killList = NBTHelper.getOrInitTagCompound(attacker.getEntityData(), "entityKillList");
                final EntityPlayerMP victimPlayer = (EntityPlayerMP)victim;
                final String tagKey = this.getTagKey(victimPlayer);
                int kills = killList.func_74762_e(tagKey);
                if (++kills == 4) {
                    this.sendToPlayersFriends(victimPlayer, this.getDominationMessage(attacker, victim));
                }
                killList.func_74768_a(tagKey, kills);
            }
            else if (!victimIsPlayer) {
                final NBTTagCompound entityData = victim.getEntityData();
                if (!entityData.func_150297_b("entityKillList", 10)) {
                    return;
                }
                final NBTTagCompound killList2 = entityData.func_74775_l("entityKillList");
                final EntityPlayerMP attackerPlayer = (EntityPlayerMP)attacker;
                final String tagKey2 = this.getTagKey(attackerPlayer);
                final int kills2 = killList2.func_74762_e(tagKey2);
                if (kills2 > 0) {
                    this.sendToPlayersFriends(attackerPlayer, this.getRevengeMessage(attacker, victim, kills2 >= 4));
                }
                killList2.func_74768_a(tagKey2, 0);
            }
            else {
                final EntityPlayerMP victimPlayer2 = (EntityPlayerMP)victim;
                final NBTTagCompound victimPersistentTag = NBTHelper.getPersistentTag((EntityPlayer)victimPlayer2);
                if (victimPersistentTag.func_150297_b("playerKillList", 10)) {
                    final NBTTagCompound killList3 = victimPersistentTag.func_74775_l("playerKillList");
                    final String tagKey2 = this.getTagKey((EntityPlayerMP)attacker);
                    final int kills2 = killList3.func_74762_e(tagKey2);
                    if (kills2 >= 4) {
                        this.sendToPlayersFriends(victimPlayer2, this.getRevengeMessage(attacker, victim, true));
                    }
                    killList3.func_74768_a(tagKey2, 0);
                }
                final NBTTagCompound killList3 = NBTHelper.getOrInitTagCompound(NBTHelper.getPersistentTag((EntityPlayer)attacker), "playerKillList");
                final String tagKey2 = this.getTagKey((EntityPlayerMP)victim);
                int kills2 = killList3.func_74762_e(tagKey2);
                if (++kills2 == 4) {
                    this.sendToPlayersFriends(victimPlayer2, this.getDominationMessage(attacker, victim));
                }
                killList3.func_74768_a(tagKey2, kills2);
            }
        }
    }
    
    private void sendToPlayersFriends(final EntityPlayerMP playerMP, final ITextComponent chatComponent) {
        final Team team = playerMP.func_96124_cp();
        if (team != null && team.func_178771_j() != Team.EnumVisible.ALWAYS) {
            if (team.func_178771_j() == Team.EnumVisible.HIDE_FOR_OTHER_TEAMS) {
                playerMP.field_71133_b.func_184103_al().func_177453_a((EntityPlayer)playerMP, chatComponent);
            }
            else if (team.func_178771_j() == Team.EnumVisible.HIDE_FOR_OWN_TEAM) {
                playerMP.field_71133_b.func_184103_al().func_177452_b((EntityPlayer)playerMP, chatComponent);
            }
        }
        else {
            this.sendToAllPlayers(playerMP.field_71133_b, chatComponent);
        }
    }
    
    private void sendToAllPlayers(final MinecraftServer mcServer, final ITextComponent chatComponent) {
        mcServer.func_184103_al().func_148539_a(chatComponent);
    }
    
    private ITextComponent getRevengeMessage(final Entity attacker, final Entity victim, final boolean endDomination) {
        if (endDomination) {
            return (ITextComponent)Lang.chat("%s got revenge on nemesis %s", attacker.func_145748_c_(), victim.func_145748_c_());
        }
        return (ITextComponent)Lang.chat("%s got revenge on %s", attacker.func_145748_c_(), victim.func_145748_c_());
    }
    
    private ITextComponent getDominationMessage(final Entity attacker, final Entity victim) {
        return (ITextComponent)Lang.chat("%s is dominating %s", attacker.func_145748_c_(), victim.func_145748_c_());
    }
    
    public String getTagKey(final EntityPlayerMP player) {
        return player.func_70005_c_();
    }
}
