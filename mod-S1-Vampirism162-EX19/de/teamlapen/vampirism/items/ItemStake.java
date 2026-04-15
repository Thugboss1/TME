// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.advancements.HunterActionTrigger;
import de.teamlapen.vampirism.core.ModAdvancements;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.DamageSource;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.api.entity.hunter.IAdvancedHunter;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.vampire.IVampireMob;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.api.items.IVampireFinisher;

public class ItemStake extends VampirismItemWeapon implements IVampireFinisher
{
    private static final String regName = "stake";
    
    public ItemStake() {
        super("stake", Item.ToolMaterial.WOOD, 0.12f, 0.5f);
    }
    
    @Override
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        if (!attacker.func_130014_f_().field_72995_K && target instanceof IVampireMob) {
            boolean instaKillFromBehind = false;
            boolean instaKillLowHealth = false;
            if (attacker instanceof EntityPlayer) {
                final IFactionPlayer factionPlayer = FactionPlayerHandler.get((EntityPlayer)attacker).getCurrentFactionPlayer();
                if (factionPlayer != null && factionPlayer.getFaction().equals(VReference.HUNTER_FACTION)) {
                    final ISkillHandler skillHandler = factionPlayer.getSkillHandler();
                    if (skillHandler.isSkillEnabled(HunterSkills.stake2)) {
                        instaKillFromBehind = true;
                    }
                    if (skillHandler.isSkillEnabled(HunterSkills.stake1)) {
                        instaKillLowHealth = true;
                    }
                }
            }
            else if (attacker instanceof IAdvancedHunter) {
                instaKillLowHealth = true;
            }
            boolean instaKill = false;
            if (instaKillFromBehind && !UtilLib.canReallySee(target, attacker, true)) {
                if ((!Balance.hps.INSTANT_KILL_SKILL_2_ONLY_NPC || !(target instanceof EntityPlayer)) && target.func_110138_aP() < Balance.hps.INSTANT_KILL_SKILL_2_MAX_HEALTH) {
                    instaKill = true;
                }
            }
            else if (instaKillLowHealth && target.func_110143_aJ() <= Balance.hps.INSTANT_KILL_SKILL_1_MAX_HEALTH_PERC * target.func_110138_aP() && (!Balance.hps.INSTANT_KILL_SKILL_1_FROM_BEHIND || !UtilLib.canReallySee(target, attacker, true))) {
                instaKill = true;
            }
            if (instaKill) {
                final DamageSource dmg = (attacker instanceof EntityPlayer) ? DamageSource.func_76365_a((EntityPlayer)attacker) : DamageSource.func_76358_a(attacker);
                dmg.func_76348_h();
                target.func_70097_a(dmg, 10000.0f);
                if (attacker instanceof EntityPlayerMP) {
                    ModAdvancements.TRIGGER_HUNTER_ACTION.trigger((EntityPlayerMP)attacker, HunterActionTrigger.Action.STAKE);
                }
            }
        }
        return super.func_77644_a(stack, target, attacker);
    }
}
