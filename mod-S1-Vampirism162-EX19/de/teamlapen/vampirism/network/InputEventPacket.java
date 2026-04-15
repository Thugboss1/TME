// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.network;

import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.api.entity.player.actions.IActionHandler;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import org.apache.commons.lang3.StringUtils;
import de.teamlapen.vampirism.items.VampirismVampireSword;
import de.teamlapen.vampirism.inventory.HunterBasicContainer;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import de.teamlapen.vampirism.inventory.BloodPotionTableContainer;
import net.minecraft.util.DamageSource;
import net.minecraftforge.fml.common.FMLCommonHandler;
import de.teamlapen.vampirism.inventory.HunterTrainerContainer;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraft.entity.Entity;
import de.teamlapen.lib.HelperLib;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.player.skills.SkillHandler;
import de.teamlapen.lib.lib.network.ISyncable;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.core.VampirismRegistries;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class InputEventPacket implements IMessage
{
    public static final String SUCKBLOOD = "sb";
    public static final String ENDSUCKBLOOD = "esb";
    public static final String TOGGLEACTION = "ta";
    public static final String UNLOCKSKILL = "us";
    public static final String RESETSKILL = "rs";
    public static final String TRAINERLEVELUP = "tl";
    public static final String REVERTBACK = "rb";
    public static final String WAKEUP = "wu";
    public static final String VAMPIRE_VISION_TOGGLE = "vvt";
    public static final String CRAFT_BLOOD_POTION = "cb";
    public static final String OPEN_BLOOD_POTION = "ob";
    public static final String BASICHUNTERLEVELUP = "bl";
    public static final String DRINK_BLOOD_BLOCK = "db";
    public static final String NAME_ITEM = "ni";
    private static final String TAG = "InputEventPacket";
    private final String SPLIT = "&";
    private String param;
    private String action;
    
    public InputEventPacket() {
    }
    
    public InputEventPacket(final String action, final String param) {
        this.action = action;
        this.param = param;
    }
    
    public void fromBytes(final ByteBuf buf) {
        final String[] s = ByteBufUtils.readUTF8String(buf).split("&");
        this.action = s[0];
        if (s.length > 1) {
            this.param = s[1];
        }
        else {
            this.param = "";
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.action + "&" + this.param);
    }
    
    public static class Handler extends AbstractServerMessageHandler<InputEventPacket>
    {
        @Override
        public IMessage handleServerMessage(final EntityPlayer player, final InputEventPacket message, final MessageContext ctx) {
            if (message.action == null) {
                return null;
            }
            final IFactionPlayer factionPlayer = FactionPlayerHandler.get(player).getCurrentFactionPlayer();
            if (message.action.equals("sb")) {
                int id = 0;
                try {
                    id = Integer.parseInt(message.param);
                }
                catch (final NumberFormatException e) {
                    VampirismMod.log.e("InputEventPacket", e, "Receiving invalid param for %s", message.action);
                }
                if (id != 0) {
                    VampirePlayer.get(player).biteEntity(id);
                }
            }
            else if (message.action.equals("esb")) {
                VampirePlayer.get(player).endFeeding(true);
            }
            else if (message.action.equals("ta")) {
                final ResourceLocation id2 = new ResourceLocation(message.param);
                if (factionPlayer != null) {
                    final IActionHandler actionHandler = factionPlayer.getActionHandler();
                    final IAction action = (IAction)VampirismRegistries.ACTIONS.getValue(id2);
                    if (action != null) {
                        final IAction.PERM r = actionHandler.toggleAction(action);
                        switch (r) {
                            case NOT_UNLOCKED: {
                                player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.action.not_unlocked", new Object[0]));
                                break;
                            }
                            case DISABLED: {
                                player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.action.deactivated_by_serveradmin", new Object[0]));
                                break;
                            }
                            case COOLDOWN: {
                                player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.action.cooldown_not_over", new Object[0]));
                                break;
                            }
                            case DISALLOWED: {
                                player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.action.disallowed", new Object[0]));
                                break;
                            }
                        }
                    }
                    else {
                        VampirismMod.log.e("InputEventPacket", "Failed to find action with id %d", id2);
                    }
                }
                else {
                    VampirismMod.log.e("InputEventPacket", "Player %s is in no faction, so he cannot use action %d", player, id2);
                }
            }
            else if (message.action.equals("db")) {
                final String[] coords = message.param.split(":");
                if (coords.length == 3) {
                    final BlockPos pos = new BlockPos(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]), Integer.parseInt(coords[2]));
                    VampirePlayer.get(player).biteBlock(pos);
                }
                else {
                    VampirismMod.log.w("InputEventPacket", "Received invalid %s parameter", "db");
                }
            }
            else if (message.action.equals("us")) {
                if (factionPlayer != null) {
                    final ISkill skill = (ISkill)VampirismRegistries.SKILLS.getValue(new ResourceLocation(message.param));
                    if (skill != null) {
                        final ISkillHandler skillHandler = factionPlayer.getSkillHandler();
                        final ISkillHandler.Result result = skillHandler.canSkillBeEnabled(skill);
                        if (result == ISkillHandler.Result.OK) {
                            skillHandler.enableSkill(skill);
                            if (factionPlayer instanceof ISyncable.ISyncableEntityCapabilityInst && skillHandler instanceof SkillHandler) {
                                final NBTTagCompound sync = new NBTTagCompound();
                                ((SkillHandler)skillHandler).writeUpdateForClient(sync);
                                HelperLib.sync((ISyncable.ISyncableEntityCapabilityInst)factionPlayer, sync, (Entity)factionPlayer.getRepresentingPlayer(), false);
                            }
                        }
                        else {
                            VampirismMod.log.w("InputEventPacket", "Skill %s cannot be activated for %s (%s)", skill, player, result);
                        }
                    }
                    else {
                        VampirismMod.log.w("InputEventPacket", "Skill %s was not found so %s cannot activate it", message.param, player);
                    }
                }
                else {
                    VampirismMod.log.e("InputEventPacket", "Player %s is in no faction, so he cannot unlock skills", new Object[0]);
                }
            }
            else if (message.action.equals("rs")) {
                if (factionPlayer != null) {
                    final ISkillHandler skillHandler2 = factionPlayer.getSkillHandler();
                    skillHandler2.resetSkills();
                    if (!VampirismMod.inDev && !VampirismMod.instance.getVersionInfo().getCurrentVersion().isTestVersion()) {
                        final int l = factionPlayer.getLevel();
                        if (l > 1) {
                            FactionPlayerHandler.get(player).setFactionLevel(factionPlayer.getFaction(), l - 1);
                        }
                    }
                    if (factionPlayer instanceof ISyncable.ISyncableEntityCapabilityInst && skillHandler2 instanceof SkillHandler) {
                        final NBTTagCompound sync2 = new NBTTagCompound();
                        ((SkillHandler)skillHandler2).writeUpdateForClient(sync2);
                        HelperLib.sync((ISyncable.ISyncableEntityCapabilityInst)factionPlayer, sync2, (Entity)factionPlayer.getRepresentingPlayer(), false);
                    }
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.skill.skills_reset", new Object[0]));
                }
                else {
                    VampirismMod.log.e("InputEventPacket", "Player %s is in no faction, so he cannot reset skills", new Object[0]);
                }
            }
            else if (message.action.equals("tl")) {
                if (player.field_71070_bA instanceof HunterTrainerContainer) {
                    ((HunterTrainerContainer)player.field_71070_bA).onLevelupClicked();
                }
            }
            else if (message.action.equals("rb")) {
                FactionPlayerHandler.get(player).setFactionAndLevel(null, 0);
                VampirismMod.log.d("InputEventPacket", "Player %s left faction", player);
                if (!FMLCommonHandler.instance().getMinecraftServerInstance().func_71199_h()) {
                    player.func_70097_a(DamageSource.field_76376_m, 1000.0f);
                }
            }
            else if (message.action.equals("wu")) {
                VampirePlayer.get(player).wakeUpPlayer(false, true, true);
            }
            else if (message.action.equals("vvt")) {
                VampirePlayer.get(player).switchVision();
            }
            else if (message.action.equals("cb")) {
                if (player.field_71070_bA != null && player.field_71070_bA instanceof BloodPotionTableContainer) {
                    ((BloodPotionTableContainer)player.field_71070_bA).onCraftingClicked();
                }
            }
            else if (message.action.equals("ob")) {
                final IHunterPlayer hunter = HunterPlayer.get(player);
                if (hunter.getLevel() > 0) {
                    if (hunter.getSkillHandler().isSkillEnabled(HunterSkills.blood_potion_portable_crafting)) {
                        player.openGui((Object)VampirismMod.instance, 7, player.func_130014_f_(), player.func_180425_c().func_177958_n(), player.func_180425_c().func_177956_o(), player.func_180425_c().func_177952_p());
                    }
                    else {
                        player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.can_only_be_used_with_skill", new Object[] { new TextComponentTranslation(HunterSkills.blood_potion_portable_crafting.getUnlocalizedName(), new Object[0]) }));
                    }
                }
                else {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.can_only_be_used_by", new Object[] { new TextComponentTranslation(VReference.HUNTER_FACTION.getUnlocalizedName(), new Object[0]) }));
                }
            }
            else if (message.action.equals("bl")) {
                if (player.field_71070_bA instanceof HunterBasicContainer) {
                    ((HunterBasicContainer)player.field_71070_bA).onLevelUpClicked();
                }
            }
            else if (message.action.equals("ni")) {
                final String name = message.param;
                if ("DO_NOT_NAME".equals(name)) {
                    final ItemStack stack = player.func_184614_ca();
                    if (stack.func_77973_b() instanceof VampirismVampireSword) {
                        ((VampirismVampireSword)stack.func_77973_b()).doNotName(stack);
                    }
                }
                else if (!StringUtils.isBlank((CharSequence)name)) {
                    final ItemStack stack = player.func_184614_ca();
                    stack.func_151001_c(name);
                }
            }
            return null;
        }
        
        @Override
        protected boolean handleOnMainThread() {
            return true;
        }
    }
}
