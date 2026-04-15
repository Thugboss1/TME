// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.skills;

import net.minecraft.nbt.NBTBase;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.core.VampirismRegistries;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.config.Configs;
import java.util.Iterator;
import de.teamlapen.vampirism.api.entity.player.skills.SkillNode;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import java.util.ArrayList;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;

public class SkillHandler<T extends IFactionPlayer> implements ISkillHandler<T>
{
    private static final String TAG = "SkillHandler";
    private final ArrayList<ISkill> enabledSkills;
    private final T player;
    private boolean dirty;
    
    public SkillHandler(final T player) {
        this.enabledSkills = new ArrayList<ISkill>();
        this.dirty = false;
        this.player = player;
    }
    
    @Override
    public Result canSkillBeEnabled(final ISkill skill) {
        if (this.isSkillEnabled(skill)) {
            return Result.ALREADY_ENABLED;
        }
        SkillNode node = VampirismAPI.skillManager().getRootSkillNode(this.player.getFaction());
        node = this.findSkillNode(node, skill);
        if (node == null) {
            VampirismMod.log.w("SkillHandler", "Node for skill %s could not be found", skill);
            return Result.NOT_FOUND;
        }
        if (!node.isRoot() && !this.isNodeEnabled(node.getParent())) {
            return Result.PARENT_NOT_ENABLED;
        }
        if (this.getLeftSkillPoints() > 0) {
            return this.isNodeEnabled(node) ? Result.OTHER_NODE_SKILL : Result.OK;
        }
        return Result.NO_POINTS;
    }
    
    public void disableAllSkills() {
        for (final ISkill skill : this.enabledSkills) {
            skill.onDisable(this.player);
        }
        this.enabledSkills.clear();
        this.dirty = true;
    }
    
    @Override
    public void disableSkill(final ISkill skill) {
        if (this.enabledSkills.remove(skill)) {
            skill.onDisable(this.player);
            this.dirty = true;
        }
    }
    
    public void enableRootSkill() {
        this.enableSkill(VampirismAPI.skillManager().getRootSkillNode(this.player.getFaction()).getElements()[0]);
    }
    
    @Override
    public void enableSkill(final ISkill skill) {
        if (!this.enabledSkills.contains(skill)) {
            skill.onEnable(this.player);
            this.enabledSkills.add(skill);
            this.dirty = true;
        }
    }
    
    public SkillNode findSkillNode(final SkillNode base, final ISkill skill) {
        for (final ISkill s : base.getElements()) {
            if (s.equals(skill)) {
                return base;
            }
        }
        for (final SkillNode child : base.getChildren()) {
            final SkillNode node;
            if ((node = this.findSkillNode(child, skill)) != null) {
                return node;
            }
        }
        return null;
    }
    
    @Override
    public int getLeftSkillPoints() {
        final int level = this.player.getLevel();
        if (Configs.unlock_all_skills && level >= 14) {
            return 1;
        }
        return this.player.getLevel() - this.enabledSkills.size();
    }
    
    public IFactionPlayer<T> getPlayer() {
        return this.player;
    }
    
    public SkillNode getRootNode() {
        return VampirismAPI.skillManager().getRootSkillNode(this.player.getFaction());
    }
    
    public boolean isDirty() {
        return this.dirty;
    }
    
    @Override
    public boolean isNodeEnabled(final SkillNode node) {
        for (final ISkill s : this.enabledSkills) {
            if (node.containsSkill(s)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isSkillEnabled(final ISkill skill) {
        return this.enabledSkills.contains(skill);
    }
    
    public void loadFromNbt(final NBTTagCompound nbt) {
        if (!nbt.func_74764_b("skills")) {
            return;
        }
        for (final String id : nbt.func_74775_l("skills").func_150296_c()) {
            final ISkill skill = (ISkill)VampirismRegistries.SKILLS.getValue(new ResourceLocation(id));
            if (skill == null) {
                VampirismMod.log.w("SkillHandler", "Skill %s does not exist anymore", id);
            }
            else {
                this.enableSkill(skill);
            }
        }
    }
    
    public void readUpdateFromServer(final NBTTagCompound nbt) {
        if (!nbt.func_74764_b("skills")) {
            return;
        }
        final List<ISkill> old = (List<ISkill>)this.enabledSkills.clone();
        for (final String id : nbt.func_74775_l("skills").func_150296_c()) {
            final ISkill skill = (ISkill)VampirismRegistries.SKILLS.getValue(new ResourceLocation(id));
            if (skill == null) {
                VampirismMod.log.e("SkillHandler", "Skill %s does not exist on client!!!", id);
            }
            else if (old.contains(skill)) {
                old.remove(skill);
            }
            else {
                this.enableSkill(skill);
            }
        }
        for (final ISkill skill2 : old) {
            this.disableSkill(skill2);
        }
    }
    
    @Override
    public void resetSkills() {
        this.disableAllSkills();
        this.enableRootSkill();
    }
    
    public void saveToNbt(final NBTTagCompound nbt) {
        final NBTTagCompound skills = new NBTTagCompound();
        for (final ISkill skill : this.enabledSkills) {
            skills.func_74757_a(skill.getRegistryName().toString(), true);
        }
        nbt.func_74782_a("skills", (NBTBase)skills);
    }
    
    public void writeUpdateForClient(final NBTTagCompound nbt) {
        final NBTTagCompound skills = new NBTTagCompound();
        for (final ISkill skill : this.enabledSkills) {
            skills.func_74757_a(skill.getRegistryName().toString(), true);
        }
        nbt.func_74782_a("skills", (NBTBase)skills);
        this.dirty = false;
    }
}
