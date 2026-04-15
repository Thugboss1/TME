// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import net.minecraft.util.text.event.ClickEvent;
import com.feed_the_beast.ftblib.net.MessageMyTeamPlayerList;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.EnumTeamStatus;
import java.util.function.Predicate;

public class FTBLibTeamGuiActions
{
    private static final Predicate<EnumTeamStatus> NO_ENEMIES_PREDICATE;
    private static final Predicate<EnumTeamStatus> MEMBERS_PREDICATE;
    private static final Predicate<EnumTeamStatus> ALLIES_PREDICATE;
    private static final Predicate<EnumTeamStatus> ENEMIES_PREDICATE;
    public static final TeamAction CONFIG;
    public static final TeamAction INFO;
    public static final TeamAction MEMBERS;
    public static final TeamAction ALLIES;
    public static final TeamAction MODERATORS;
    public static final TeamAction ENEMIES;
    public static final TeamAction LEAVE;
    public static final TeamAction TRANSFER_OWNERSHIP;
    
    static {
        NO_ENEMIES_PREDICATE = (status -> status != EnumTeamStatus.ENEMY);
        MEMBERS_PREDICATE = (status -> status.isEqualOrGreaterThan(EnumTeamStatus.MEMBER));
        ALLIES_PREDICATE = FTBLibTeamGuiActions.MEMBERS_PREDICATE.negate().and(FTBLibTeamGuiActions.NO_ENEMIES_PREDICATE);
        ENEMIES_PREDICATE = (status -> status == EnumTeamStatus.ENEMY || status == EnumTeamStatus.NONE);
        CONFIG = new TeamAction("ftblib", "config", GuiIcons.SETTINGS, -100) {
            @Override
            public Type getType(final ForgePlayer player, final NBTTagCompound data) {
                return player.team.isModerator(player) ? Type.ENABLED : Type.DISABLED;
            }
            
            @Override
            public void onAction(final ForgePlayer player, final NBTTagCompound data) {
                FTBLibAPI.editServerConfig(player.getPlayer(), player.team.getSettings(), player.team);
            }
        }.setTitle((ITextComponent)new TextComponentTranslation("gui.settings", new Object[0]));
        INFO = new TeamAction("ftblib", "info", GuiIcons.INFO, 0) {
            @Override
            public Type getType(final ForgePlayer player, final NBTTagCompound data) {
                return Type.INVISIBLE;
            }
            
            @Override
            public void onAction(final ForgePlayer player, final NBTTagCompound data) {
            }
        }.setTitle((ITextComponent)new TextComponentTranslation("gui.info", new Object[0]));
        MEMBERS = new TeamAction("ftblib", "members", GuiIcons.FRIENDS, 30) {
            @Override
            public Type getType(final ForgePlayer player, final NBTTagCompound data) {
                return (player.team.isModerator(player) && player.team.universe.getPlayers().size() > 1) ? Type.ENABLED : Type.DISABLED;
            }
            
            @Override
            public void onAction(final ForgePlayer player, final NBTTagCompound data) {
                if (data.func_82582_d()) {
                    new MessageMyTeamPlayerList(this.getId(), player, FTBLibTeamGuiActions.NO_ENEMIES_PREDICATE).sendTo(player.getPlayer());
                    return;
                }
                final ForgePlayer p = player.team.universe.getPlayer(data.func_74779_i("player"));
                if (p == null || p == player) {
                    return;
                }
                final String func_74779_i = data.func_74779_i("action");
                switch (func_74779_i) {
                    case "kick": {
                        if (player.team.isMember(p)) {
                            player.team.removeMember(p);
                            player.team.setRequestingInvite(p, true);
                            break;
                        }
                        break;
                    }
                    case "invite": {
                        player.team.setStatus(p, EnumTeamStatus.INVITED);
                        if (player.team.isRequestingInvite(p)) {
                            if (p.hasTeam()) {
                                player.team.setRequestingInvite(p, false);
                                break;
                            }
                            player.team.addMember(p, false);
                            break;
                        }
                        else {
                            if (p.isOnline()) {
                                final ITextComponent component = (ITextComponent)new TextComponentTranslation("ftblib.lang.team.invited_you", new Object[] { player.team, player.getDisplayName() });
                                component.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/team join " + player.team.getId()));
                                p.getPlayer().func_145747_a(component);
                                break;
                            }
                            break;
                        }
                        break;
                    }
                    case "cancel_invite": {
                        if (player.team.getHighestStatus(p) == EnumTeamStatus.INVITED) {
                            player.team.setStatus(p, EnumTeamStatus.NONE);
                            break;
                        }
                        break;
                    }
                    case "deny_request": {
                        player.team.setRequestingInvite(p, false);
                        break;
                    }
                }
            }
        };
        ALLIES = new TeamAction("ftblib", "allies", GuiIcons.STAR, 40) {
            @Override
            public Type getType(final ForgePlayer player, final NBTTagCompound data) {
                return (player.team.isModerator(player) && player.team.universe.getPlayers().size() > 1) ? Type.ENABLED : Type.DISABLED;
            }
            
            @Override
            public void onAction(final ForgePlayer player, final NBTTagCompound data) {
                if (data.func_82582_d()) {
                    new MessageMyTeamPlayerList(this.getId(), player, FTBLibTeamGuiActions.ALLIES_PREDICATE).sendTo(player.getPlayer());
                }
                final ForgePlayer p = player.team.universe.getPlayer(data.func_74779_i("player"));
                if (p != null && p != player) {
                    player.team.setStatus(p, data.func_74767_n("add") ? EnumTeamStatus.ALLY : EnumTeamStatus.NONE);
                }
            }
        };
        MODERATORS = new TeamAction("ftblib", "moderators", GuiIcons.SHIELD, 50) {
            @Override
            public Type getType(final ForgePlayer player, final NBTTagCompound data) {
                return (player.team.isOwner(player) && player.team.getMembers().size() > 1) ? Type.ENABLED : Type.DISABLED;
            }
            
            @Override
            public void onAction(final ForgePlayer player, final NBTTagCompound data) {
                if (data.func_82582_d()) {
                    new MessageMyTeamPlayerList(this.getId(), player, FTBLibTeamGuiActions.MEMBERS_PREDICATE).sendTo(player.getPlayer());
                    return;
                }
                final ForgePlayer p = player.team.universe.getPlayer(data.func_74779_i("player"));
                if (p != null && p != player) {
                    player.team.setStatus(p, data.func_74767_n("add") ? EnumTeamStatus.MOD : EnumTeamStatus.NONE);
                }
            }
        };
        ENEMIES = new TeamAction("ftblib", "enemies", GuiIcons.CLOSE, 60) {
            @Override
            public Type getType(final ForgePlayer player, final NBTTagCompound data) {
                return (player.team.isModerator(player) && player.team.universe.getPlayers().size() > 1) ? Type.ENABLED : Type.DISABLED;
            }
            
            @Override
            public void onAction(final ForgePlayer player, final NBTTagCompound data) {
                if (data.func_82582_d()) {
                    new MessageMyTeamPlayerList(this.getId(), player, FTBLibTeamGuiActions.ENEMIES_PREDICATE).sendTo(player.getPlayer());
                }
                final ForgePlayer p = player.team.universe.getPlayer(data.func_74779_i("player"));
                if (p != null && p != player) {
                    player.team.setStatus(p, data.func_74767_n("add") ? EnumTeamStatus.ENEMY : EnumTeamStatus.NONE);
                }
            }
        };
        LEAVE = new TeamAction("ftblib", "leave", GuiIcons.REMOVE, 10000) {
            @Override
            public Type getType(final ForgePlayer player, final NBTTagCompound data) {
                return (!player.team.isOwner(player) || player.team.getMembers().size() <= 1) ? Type.ENABLED : Type.INVISIBLE;
            }
            
            @Override
            public void onAction(final ForgePlayer player, final NBTTagCompound data) {
                player.team.removeMember(player);
                FTBLibAPI.sendCloseGuiPacket(player.getPlayer());
            }
        }.setRequiresConfirm();
        TRANSFER_OWNERSHIP = new TeamAction("ftblib", "transfer_ownership", GuiIcons.RIGHT, 10000) {
            @Override
            public Type getType(final ForgePlayer player, final NBTTagCompound data) {
                return (!player.team.isOwner(player) || player.team.getMembers().size() <= 1) ? Type.INVISIBLE : Type.ENABLED;
            }
            
            @Override
            public void onAction(final ForgePlayer player, final NBTTagCompound data) {
                if (data.func_82582_d()) {
                    new MessageMyTeamPlayerList(this.getId(), player, FTBLibTeamGuiActions.MEMBERS_PREDICATE).sendTo(player.getPlayer());
                }
                final ForgePlayer p = player.team.universe.getPlayer(data.func_74779_i("player"));
                if (p != null && p != player) {
                    player.team.setStatus(p, EnumTeamStatus.OWNER);
                }
            }
        };
    }
}
