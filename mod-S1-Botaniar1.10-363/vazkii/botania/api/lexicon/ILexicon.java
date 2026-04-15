// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon;

import net.minecraft.item.ItemStack;

public interface ILexicon
{
    boolean isKnowledgeUnlocked(final ItemStack p0, final KnowledgeType p1);
    
    void unlockKnowledge(final ItemStack p0, final KnowledgeType p1);
}
