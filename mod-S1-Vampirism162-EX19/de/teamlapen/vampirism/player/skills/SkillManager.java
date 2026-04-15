// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.skills;

import de.teamlapen.vampirism.VampirismMod;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.command.ICommandSender;
import com.google.common.collect.Lists;
import de.teamlapen.vampirism.core.VampirismRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraftforge.fml.common.eventhandler.Event;
import de.teamlapen.vampirism.api.entity.player.skills.SkillEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.Arrays;
import java.util.Objects;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import java.util.HashMap;
import de.teamlapen.vampirism.api.entity.player.skills.SkillNode;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillManager;

public class SkillManager implements ISkillManager
{
    private final Map<ResourceLocation, SkillNode> rootNodes;
    private final Map<ResourceLocation, Integer[]> skillNodeSizeMap;
    
    public SkillManager() {
        this.rootNodes = new HashMap<ResourceLocation, SkillNode>();
        this.skillNodeSizeMap = new HashMap<ResourceLocation, Integer[]>();
    }
    
    public void buildSkillTrees() {
        for (final IPlayableFaction f : VampirismAPI.factionRegistry().getPlayableFactions()) {
            this.buildSkillTree(f);
        }
    }
    
    @Override
    public SkillNode createSkillNode(@Nonnull final SkillNode parent, final ISkill... skills) {
        Objects.requireNonNull(parent);
        final List<ISkill> skillList = Arrays.asList(skills);
        if (skillList.contains(null)) {
            throw new IllegalArgumentException("Can't use null skill");
        }
        assert skills.length > 0;
        final ISkill[] moddedSkills = this.fireAddSkillsEvent(parent.getFaction(), skillList);
        if (moddedSkills.length == 0) {
            throw new IllegalArgumentException("Cannot remove all skills from a skill node");
        }
        final SkillNode node = new SkillNode(parent, moddedSkills);
        MinecraftForge.EVENT_BUS.post((Event)new SkillEvent.CreatedNode(node.getFaction(), node));
        return node;
    }
    
    @SideOnly(Side.CLIENT)
    public Integer[] getDisplayInfo(final IPlayableFaction faction) {
        if (!this.skillNodeSizeMap.containsKey(faction.getKey())) {
            this.skillNodeSizeMap.put(faction.getKey(), this.createDisplayInfo(this.getRootSkillNode(faction)));
        }
        return this.skillNodeSizeMap.get(faction.getKey());
    }
    
    @Override
    public SkillNode getRootSkillNode(final IPlayableFaction faction) {
        return this.rootNodes.get(faction.getKey());
    }
    
    @Override
    public List<ISkill> getSkillsForFaction(final IPlayableFaction faction) {
        final List<ISkill> list = Lists.newArrayList((Iterable)VampirismRegistries.SKILLS.getValues());
        list.removeIf(skill -> !faction.equals(skill.getFaction()));
        return list;
    }
    
    public void printSkills(final IPlayableFaction faction, final ICommandSender sender) {
        for (final ISkill s : this.getSkillsForFaction(faction)) {
            sender.func_145747_a((ITextComponent)new TextComponentString("ID: " + VampirismRegistries.SKILLS.getKey((IForgeRegistryEntry)s) + " Skill: " + s));
        }
    }
    
    private void buildSkillTree(final IPlayableFaction faction) {
        final ISkill root = this.getRootSkill(faction);
        final SkillNode rootNode = new SkillNode(faction, root);
        this.rootNodes.put(faction.getKey(), rootNode);
        MinecraftForge.EVENT_BUS.post((Event)new SkillEvent.CreatedNode(faction, rootNode));
        this.setRenderPos(rootNode, 0);
    }
    
    private int calculateEndPoints(final SkillNode start) {
        if (start.getChildren().size() == 0) {
            return 1;
        }
        int count = 0;
        for (final SkillNode node : start.getChildren()) {
            count += this.calculateEndPoints(node);
        }
        return count;
    }
    
    private int calculateMaxSkillDepth(final SkillNode start) {
        int max = start.getDepth();
        for (final SkillNode node : start.getChildren()) {
            final int n = this.calculateMaxSkillDepth(node);
            if (n > max) {
                max = n;
            }
        }
        return max;
    }
    
    private int calculateMaxSkillsPerNode(final SkillNode start) {
        int max = start.getElements().length;
        for (final SkillNode node : start.getChildren()) {
            final int n = this.calculateMaxSkillsPerNode(node);
            if (n > max) {
                max = n;
            }
        }
        return max;
    }
    
    private Integer[] createDisplayInfo(final SkillNode root) {
        final Integer[] info = { this.calculateEndPoints(root), this.calculateMaxSkillsPerNode(root), this.calculateMaxSkillDepth(root) + 1 };
        return info;
    }
    
    private ISkill[] fireAddSkillsEvent(final IPlayableFaction faction, final List<ISkill> skills) {
        final SkillEvent.AddSkills event = new SkillEvent.AddSkills(faction, skills);
        MinecraftForge.EVENT_BUS.post((Event)event);
        event.getSkills().remove(null);
        return event.getSkills().toArray(new ISkill[event.getSkills().size()]);
    }
    
    @Nonnull
    private ISkill getRootSkill(final IPlayableFaction faction) {
        final ISkill skill = (ISkill)VampirismRegistries.SKILLS.getValue(faction.getKey());
        if (skill == null) {
            VampirismMod.log.bigWarning("SkillManager", "No root skill exists for faction %s", faction.getKey());
            throw new IllegalStateException("You need to register a root skill for your faction " + faction.getKey());
        }
        return skill;
    }
    
    private void setRenderPos(final SkillNode base, final int column) {
        int left = -(base.getElements().length * 2 - 1) / 2;
        for (final ISkill skill : base.getElements()) {
            skill.setRenderPos(base.getDepth() * 2, column + left);
            left += 2;
        }
        final int[] widths = new int[base.getChildren().size()];
        int total = 0;
        for (int i = 0; i < widths.length; ++i) {
            final SkillNode node = base.getChildren().get(i);
            widths[i] = this.calculateMaxSkillsPerNode(node) * this.calculateEndPoints(node) * 2;
            total += widths[i];
        }
        left = -total / 2;
        for (int i = 0; i < widths.length; ++i) {
            this.setRenderPos(base.getChildren().get(i), column + left + widths[i] / 2);
            left += widths[i];
        }
    }
}
