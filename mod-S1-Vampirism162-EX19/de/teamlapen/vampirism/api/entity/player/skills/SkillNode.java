// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.skills;

import java.util.Arrays;
import org.apache.commons.lang3.ArrayUtils;
import java.util.ArrayList;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import java.util.List;

public class SkillNode
{
    private final SkillNode parent;
    private final List<SkillNode> children;
    private final ISkill[] elements;
    private final int depth;
    private final IPlayableFaction faction;
    
    private SkillNode(final IPlayableFaction faction, final SkillNode parent, final int depth, final ISkill... elements) {
        this.parent = parent;
        this.faction = faction;
        this.depth = depth;
        this.children = new ArrayList<SkillNode>();
        this.elements = elements;
    }
    
    @Deprecated
    public SkillNode(final IPlayableFaction faction, final ISkill element) {
        this(faction, null, 0, new ISkill[] { element });
    }
    
    @Deprecated
    public SkillNode(final SkillNode parent, final ISkill... elements) {
        this(parent.getFaction(), parent, parent.depth + 1, elements);
        parent.children.add(this);
    }
    
    public boolean containsSkill(final ISkill skill) {
        return ArrayUtils.contains((Object[])this.elements, (Object)skill);
    }
    
    public List<SkillNode> getChildren() {
        return this.children;
    }
    
    public int getDepth() {
        return this.depth;
    }
    
    public ISkill[] getElements() {
        return this.elements;
    }
    
    public IPlayableFaction getFaction() {
        return this.faction;
    }
    
    public SkillNode getParent() {
        return this.parent;
    }
    
    public boolean isRoot() {
        return this.parent == null;
    }
    
    @Override
    public String toString() {
        return "SkillNode{faction=" + this.faction + ", depth=" + this.depth + ", elements=" + Arrays.toString(this.elements) + '}';
    }
}
